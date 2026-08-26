import torch
import random
import tree_sitter
import torch.nn as nn
import torch.optim as optim
import os
import glob
import inspect

from torch.utils.data import DataLoader
from argparse import ArgumentParser
from torch.optim.lr_scheduler import ExponentialLR

from logger_setup import setup_logger
from models import (
    ConcatApproximator,
    TransformationApproximator,
    VarApproximator,
    TransformSelector,
    TransformerEncoderExtractor,
    GRUEncoder,
    ExtractGRUEncoder,
    WMLinearEncoder,
    MLP2,
    MultiTaskWMDecoder,
    FeatureDiscriminator,
)

from code_transform_provider import CodeTransformProvider
from runtime_data_manager import InMemoryJitRuntimeDataManager
from trainers import UltimateWMTrainer, UltimateVarWMTrainer, UltimateTransformTrainer
from data_processing import JsonlWMDatasetProcessor, DynamicWMCollator
import mutable_tree.transformers as ast_transformers


EXPECTED_DATASET_SIZES = {
    "csn_java": {"train": 42984, "valid": 1442, "test": 2586},
    "csn_js": {"train": 69624, "valid": 8717, "test": 8718},
}


def parse_args():
    parser = ArgumentParser()
    parser.add_argument("--epochs", type=int, default=10)
    parser.add_argument("--seed", type=int, default=42)

    parser.add_argument(
        "--dataset",
        choices=["github_c_funcs", "github_java_funcs", "csn_java", "csn_js"],
        default="github_c_funcs",
    )
    parser.add_argument("--lang", choices=["cpp", "java", "javascript"], default="c")
    parser.add_argument("--dataset_dir", type=str, default="./datasets/github_c_funcs")

    parser.add_argument("--log_prefix", type=str, default="")
    parser.add_argument("--n_bits", type=int, default=4)
    parser.add_argument("--style_only", action="store_true")
    parser.add_argument("--var_only", action="store_true")
    parser.add_argument("--var_nomask", action="store_true")
    parser.add_argument("--varmask_prob", type=float, default=0.5)
    parser.add_argument("--batch_size", type=int, default=32)
    parser.add_argument(
    "--other_lr",
    type=float,
    default=1e-3,
    help="Learning rate for selector, approximator, watermark encoder and decoder.",
)
    parser.add_argument("--wv", type=float, default=0.5)
    parser.add_argument("--wt", type=float, default=0.5)
    parser.add_argument("--model_arch", choices=["gru", "transformer"], default="gru")
    parser.add_argument("--scheduler", action="store_true")
    parser.add_argument("--shared_encoder", action="store_true")
    parser.add_argument(
        "--var_transform_mode", choices=["replace", "append"], default="replace"
    )
    parser.add_argument("--adv_lambda", type=float, default=0.5)
    parser.add_argument("--adv_steps", type=int, default=2)
    parser.add_argument("--adv_lr", type=float, default=1e-4)
    parser.add_argument("--adv_hidden_dim", type=int, default=256)
    parser.add_argument(
        "--adv_objective",
        choices=["flip", "fixed"],
        default="flip",
        help="Generator adversarial objective: 'flip' pushes wm features to clean label; 'fixed' uses adv_target_label.",
    )
    parser.add_argument(
        "--adv_target_label",
        type=float,
        default=0.0,
        help="Generator-side adversarial target in [0,1]. Use 0.0 for label-flip against transformed/watermarked samples.",
    )
    parser.add_argument(
        "--undetect_lambda",
        type=float,
        default=0.5,
        help="Weight for aligning transformed features with original code features.",
    )
    parser.add_argument(
        "--selector_entropy_lambda",
        type=float,
        default=0.0,
        help="Entropy regularization weight for variable/style selectors. Set 0.0 to disable.",
    )
    parser.add_argument(
        "--selector_entropy_ramp_values",
        type=str,
        default="",
        help=(
            "Optional comma-separated selector entropy weights per stage, e.g. "
            "'0,0.0001,0.0005,0.001'."
        ),
    )
    parser.add_argument(
        "--selector_entropy_ramp_starts",
        type=str,
        default="",
        help=(
            "Optional comma-separated start epochs for selector entropy stages, e.g. "
            "'0,5,10,15'. Must match ramp_values length."
        ),
    )
    parser.add_argument(
        "--resume_ckpt",
        type=str,
        default="",
        help="Path to a saved checkpoint (models_*.pt/models_best.pt/models_backup.pt) for stage-2 fine-tuning.",
    )
    parser.add_argument(
        "--resume_epoch",
        type=int,
        default=0,
        help="Epoch index to start from when resuming training (e.g. 18 for last 30%% of a 25-epoch run).",
    )
    parser.add_argument(
        "--use_message_head",
        action="store_true",
        help="Enable a 2^n message classification head to optimize full-message accuracy.",
    )
    parser.add_argument(
        "--message_loss_weight",
        type=float,
        default=1.0,
        help="Weight for message-level CE/focal loss.",
    )
    parser.add_argument(
        "--message_focal_gamma",
        type=float,
        default=0.0,
        help="If >0, apply focal reweighting on message-level CE.",
    )
    parser.add_argument(
        "--cw_n_bits",
        type=int,
        default=4,
        help="Internal redundant codeword length for message coding (>= n_bits).",
    )
    parser.add_argument(
        "--cw_lambda",
        type=float,
        default=0.0,
        help="Weight for codeword-bit BCE loss.",
    )
    parser.add_argument(
        "--cw_align_lambda",
        type=float,
        default=0.0,
        help="Weight for codeword-to-message alignment loss.",
    )
    parser.add_argument(
        "--coral_lambda",
        type=float,
        default=0.0,
        help="Weight for CORAL distribution alignment between clean and transformed features.",
    )
    parser.add_argument("--mean_align_lambda", type=float, default=0.20)
    parser.add_argument("--norm_align_lambda", type=float, default=0.10)
    parser.add_argument("--residual_center_lambda", type=float, default=0.20)
    parser.add_argument("--mmd_lambda", type=float, default=0.02)
    parser.add_argument("--benign_inv_lambda", type=float, default=0.10)
    parser.add_argument(
        "--sim_lambda",
        type=float,
        default=0.1,
        help="Weight for cosine similarity alignment between transformed and clean features.",
    )
    parser.add_argument(
        "--sparse_lambda",
        type=float,
        default=0.05,
        help="Weight for selector sparsity regularization.",
    )
    parser.add_argument(
        "--rob_lambda",
        type=float,
        default=0.2,
        help="Weight for perturbation consistency loss.",
    )
    parser.add_argument(
        "--style_balance_lambda",
        type=float,
        default=0.0,
        help="Weight for style choice-space balance regularization (KL to uniform).",
    )
    parser.add_argument(
        "--var_balance_lambda",
        type=float,
        default=0.0,
        help="Weight for variable choice-space balance regularization (KL to uniform).",
    )
    parser.add_argument(
        "--choice_balance_all_langs",
        action="store_true",
        help="Apply choice-space balance losses to all languages (default: Java-only).",
    )
    parser.add_argument(
        "--wm_strength_java",
        type=float,
        default=0.7,
        help="Watermark feature scaling applied on Java samples.",
    )
    parser.add_argument(
        "--wm_strength_js",
        type=float,
        default=1.0,
        help="Watermark feature scaling applied on JavaScript samples.",
    )
    parser.add_argument(
        "--wm_strength_default",
        type=float,
        default=1.0,
        help="Watermark feature scaling for other languages.",
    )
    parser.add_argument(
        "--stage1_message_first",
        action="store_true",
        help=(
            "Force message-first stage-1 setup by zeroing stealth/adversarial "
            "regularizers (adv/undetect/coral/sim/strict-align/sparse/rob), while keeping "
            "message robustness terms (cw/cw_align)."
        ),
    )
    parser.add_argument("--freeze_backbone_stage2", action="store_true")
    parser.add_argument("--freeze_decoder_stage2", action="store_true")
    parser.add_argument(
        "--stealth_gate_msg_loss",
        type=float,
        default=0.22,
        help="Message-loss threshold used by stealth gate sigmoid.",
    )
    parser.add_argument(
        "--stealth_gate_sharpness",
        type=float,
        default=18.0,
        help="Stealth gate sigmoid sharpness; larger values make harder gating.",
    )

    return parser.parse_args()


def main():
    args = parse_args()
    if args.stage1_message_first:
        args.adv_lambda = 0.0
        args.undetect_lambda = 0.0
        args.coral_lambda = 0.0
        args.sim_lambda = 0.0
        args.mean_align_lambda = 0.0
        args.norm_align_lambda = 0.0
        args.residual_center_lambda = 0.0
        args.mmd_lambda = 0.0
        args.benign_inv_lambda = 0.0
        args.sparse_lambda = 0.0
        args.rob_lambda = 0.0
        args.style_balance_lambda = 0.0
        args.var_balance_lambda = 0.0

    N_EPOCHS = args.epochs
    LANG = args.lang
    DATASET = args.dataset
    DATASET_DIR = args.dataset_dir
    N_BITS = args.n_bits
    if args.cw_n_bits < N_BITS:
        raise ValueError("--cw_n_bits must be >= --n_bits")
    SEED = args.seed
    BATCH_SIZE = args.batch_size
    MODEL_ARCH = args.model_arch
    SHARED_ENCODER = args.shared_encoder
    VARMASK_PROB = args.varmask_prob
    VAR_TRANSFORM_MODE = args.var_transform_mode
    if LANG == "java":
        wm_feature_scale = args.wm_strength_java
    elif LANG in {"javascript", "js"}:
        wm_feature_scale = args.wm_strength_js
    else:
        wm_feature_scale = args.wm_strength_default

    entropy_ramp_values = None
    entropy_ramp_starts = None
    if args.selector_entropy_ramp_values or args.selector_entropy_ramp_starts:
        if not (args.selector_entropy_ramp_values and args.selector_entropy_ramp_starts):
            raise ValueError(
                "selector entropy ramp requires both --selector_entropy_ramp_values "
                "and --selector_entropy_ramp_starts"
            )
        entropy_ramp_values = [
            float(x.strip())
            for x in args.selector_entropy_ramp_values.split(",")
            if x.strip()
        ]
        entropy_ramp_starts = [
            int(x.strip())
            for x in args.selector_entropy_ramp_starts.split(",")
            if x.strip()
        ]
        if len(entropy_ramp_values) != len(entropy_ramp_starts):
            raise ValueError("selector entropy ramp values and starts length mismatch")
        if len(entropy_ramp_values) == 0:
            raise ValueError("selector entropy ramp cannot be empty")
        if entropy_ramp_starts != sorted(entropy_ramp_starts):
            raise ValueError("selector entropy ramp starts must be non-decreasing")
        
    logger = setup_logger(args)
    if (
        not args.resume_ckpt
        and args.use_message_head
        and (
            args.adv_lambda > 0
            or args.undetect_lambda > 0
            or args.coral_lambda > 0
            or args.sim_lambda > 0
            or args.sparse_lambda > 0
            or args.rob_lambda > 0
            or args.style_balance_lambda > 0
            or args.var_balance_lambda > 0
            or args.cw_lambda > 0
            or args.cw_align_lambda > 0
        )
    ):
        logger.warning(
            "Detected non-zero stealth/adversarial regularizers in stage-1 style run. "
            "If message accuracy rises too slowly, consider --stage1_message_first "
            "or set adv/undetect/coral/sim/sparse/rob/style_balance/var_balance lambdas to 0."
        )
    logger.info(args)
    device = torch.device("cuda")

    # Auto-configure local CodeBERT path for offline/local-only loading.
    # This keeps the user's training command unchanged when running from repo root.
    cwd_codebert = os.path.abspath("./codebert")
    if "BIST_CODEBERT_PATH" not in os.environ and os.path.isdir(cwd_codebert):
        os.environ["BIST_CODEBERT_PATH"] = cwd_codebert
    if os.path.isdir(os.environ.get("BIST_CODEBERT_PATH", "")):
        os.environ.setdefault("HF_HUB_OFFLINE", "1")
        os.environ.setdefault("TRANSFORMERS_OFFLINE", "1")
    # Speed-first default: keep RNNS disabled unless explicitly enabled.
    os.environ.setdefault("BIST_ENABLE_RNNS", "0")

    # seed everything
    torch.manual_seed(SEED)
    random.seed(SEED)

    # load datasets
    dataset_processor = JsonlWMDatasetProcessor(lang=LANG)
    logger.info("Processing original dataset")
    instance_dict = dataset_processor.load_jsonls(DATASET_DIR)
    train_instances = instance_dict["train"]
    valid_instances = instance_dict["valid"]
    test_instances = instance_dict["test"]

    vocab = dataset_processor.build_vocab(train_instances)

    train_dataset = dataset_processor.build_dataset(train_instances, vocab)
    valid_dataset = dataset_processor.build_dataset(valid_instances, vocab)
    test_dataset = dataset_processor.build_dataset(test_instances, vocab)
    logger.info(f"Vocab size: {len(vocab)}")
    logger.info(f"Train size: {len(train_dataset)}")
    logger.info(f"Valid size: {len(valid_dataset)}")
    logger.info(f"Test size: {len(test_dataset)}")
    expected_split_sizes = EXPECTED_DATASET_SIZES.get(DATASET)
    if expected_split_sizes is not None:
        train_ratio = len(train_dataset) / max(expected_split_sizes["train"], 1)
        valid_ratio = len(valid_dataset) / max(expected_split_sizes["valid"], 1)
        test_ratio = len(test_dataset) / max(expected_split_sizes["test"], 1)
        logger.info(
            "Dataset coverage vs canonical split: "
            f"train={train_ratio:.3f}, valid={valid_ratio:.3f}, test={test_ratio:.3f}"
        )
        if train_ratio < 0.30 or valid_ratio < 0.30 or test_ratio < 0.30:
            logger.warning(
                "Using a small subset (<30% of canonical split). "
                "Expect higher variance in msg_acc/F1/AUC and weaker generalization."
            )
    all_instances = train_instances + valid_instances + test_instances

    # initialize transform computers
    parser = tree_sitter.Parser()
    parser_lang = tree_sitter.Language("./parser/languages.so", LANG)
    parser.set_language(parser_lang)
    code_transformers = [
        ast_transformers.IfBlockSwapTransformer(),
        ast_transformers.CompoundIfTransformer(),
        ast_transformers.ConditionTransformer(),
        ast_transformers.LoopTransformer(),
        ast_transformers.InfiniteLoopTransformer(),
        ast_transformers.UpdateTransformer(),
        ast_transformers.SameTypeDeclarationTransformer(),
        ast_transformers.VarDeclLocationTransformer(),
        ast_transformers.VarInitTransformer(),
        ast_transformers.VarNameStyleTransformer(),
    ]
    transform_computer = CodeTransformProvider(LANG, parser, code_transformers)
    transform_manager = InMemoryJitRuntimeDataManager(
        transform_computer, all_instances, lang=LANG
    )
    transform_manager.register_vocab(vocab)
    transform_manager.load_transform_mask(f"datasets/feasible_transform_{DATASET}.json")
    transform_manager.load_varname_dict(f"datasets/variable_names_{DATASET}.json")
    transform_capacity = transform_manager.get_transform_capacity()

    logger.info("Constructing dataloaders and models")
    train_loader = DataLoader(
        train_dataset,
        batch_size=BATCH_SIZE,
        shuffle=True,
        # BatchNorm layers in encoders/selectors require batch_size > 1 in training.
        drop_last=True,
        collate_fn=DynamicWMCollator(N_BITS),
    )
    valid_loader = DataLoader(
        valid_dataset,
        batch_size=BATCH_SIZE,
        shuffle=False,
        collate_fn=DynamicWMCollator(N_BITS),
    )
    test_loader = DataLoader(
        test_dataset,
        batch_size=BATCH_SIZE,
        shuffle=False,
        collate_fn=DynamicWMCollator(N_BITS),
    )

    logger.info(f"Using {MODEL_ARCH}")
    EMBEDDING_DIM = 768
    FEATURE_DIM = 768
    if MODEL_ARCH == "gru":
        encoder = GRUEncoder(
            vocab_size=len(vocab), hidden_size=FEATURE_DIM, embedding_size=EMBEDDING_DIM
        )
        if SHARED_ENCODER:
            extract_encoder = None
        else:
            extract_encoder = ExtractGRUEncoder(
                vocab_size=len(vocab),
                hidden_size=FEATURE_DIM,
                embedding_size=EMBEDDING_DIM,
            )
        encoder_lr = 1e-3
    elif MODEL_ARCH == "transformer":
        encoder = TransformerEncoderExtractor(
            vocab_size=len(vocab), embedding_size=EMBEDDING_DIM, hidden_size=FEATURE_DIM
        )
        if SHARED_ENCODER:
            extract_encoder = None
        else:
            extract_encoder = TransformerEncoderExtractor(
                vocab_size=len(vocab),
                embedding_size=EMBEDDING_DIM,
                hidden_size=FEATURE_DIM,
            )
        encoder_lr = 3e-4
        if not args.scheduler:
            encoder_lr = 5e-5
    logger.info(f"learning rate: {encoder_lr}")

    if VAR_TRANSFORM_MODE == "replace":
        vmask = vocab.get_valid_identifier_mask()
    else:
        vmask = vocab.get_valid_highfreq_mask(32 * 2**N_BITS)

    selector = TransformSelector(
        vocab_size=len(vocab),
        transform_capacity=transform_capacity,
        input_dim=FEATURE_DIM,
        vocab_mask=vmask,
        random_mask_prob=VARMASK_PROB,
    )

    if args.var_only:
        approximator = VarApproximator(
            vocab_size=len(vocab), input_dim=FEATURE_DIM, output_dim=FEATURE_DIM
        )
    elif args.style_only:
        approximator = TransformationApproximator(
            transform_capacity=transform_capacity,
            input_dim=FEATURE_DIM,
            output_dim=FEATURE_DIM,
        )
    else:
        approximator = ConcatApproximator(
            vocab_size=len(vocab),
            transform_capacity=transform_capacity,
            input_dim=FEATURE_DIM,
            output_dim=FEATURE_DIM,
        )
    logger.info(f"approximator arch: {approximator.__class__.__name__}")

    wm_encoder = WMLinearEncoder(N_BITS, embedding_dim=FEATURE_DIM)
    if args.use_message_head:
        wm_decoder = MultiTaskWMDecoder(
            input_dim=FEATURE_DIM,
            hidden_dim=FEATURE_DIM,
            n_bits=N_BITS,
            cw_bits=args.cw_n_bits,
        )
    else:
        wm_decoder = MLP2(output_dim=N_BITS, bn=False, input_dim=FEATURE_DIM)
    discriminator = None
    discriminator_optimizer = None
    if args.adv_lambda > 0:
        discriminator = FeatureDiscriminator(
            input_dim=FEATURE_DIM, hidden_dim=args.adv_hidden_dim
        )
        discriminator.to(device)
        discriminator_optimizer = optim.Adam(
            discriminator.parameters(), lr=args.adv_lr
        )


    encoder.to(device)
    if extract_encoder is not None:
        extract_encoder.to(device)
    selector.to(device)
    approximator.to(device)
    wm_encoder.to(device)
    wm_decoder.to(device)

    if SHARED_ENCODER:
        scheduled_optim = optim.AdamW(
            [
                {
                    "params": encoder.parameters(),
                    "lr": encoder_lr,
                    "weight_decay": 0.01,
                },
            ]
        )
    else:
        scheduled_optim = optim.AdamW(
            [
                {
                    "params": encoder.parameters(),
                    "lr": encoder_lr,
                    "weight_decay": 0.01,
                },
                {
                    "params": extract_encoder.parameters(),
                    "lr": encoder_lr,
                    "weight_decay": 0.01,
                },
            ]
        )
    other_optim = optim.Adam(
        [
            {"params": selector.parameters()},
            {"params": approximator.parameters()},
            {"params": wm_encoder.parameters()},
            {"params": wm_decoder.parameters()},
        ],
    lr=args.other_lr,
    )

    if args.scheduler:
        logger.info("Using exponential scheduler")
        scheduler = ExponentialLR(scheduled_optim, gamma=0.85)
    else:
        scheduler = None

    loss_fn = nn.BCELoss()

    logger.info("Starting training loop")
    save_dir_name = f"{args.log_prefix}_{args.seed}_{args.dataset}"

    if args.style_only:
        logger.info("[ABLATION] Style only")
        trainer = UltimateTransformTrainer(
            code_encoder=encoder,
            extract_encoder=extract_encoder,
            wm_encoder=wm_encoder,
            selector=selector,
            approximator=approximator,
            wm_decoder=wm_decoder,
            scheduled_optimizer=scheduled_optim,
            other_optimizer=other_optim,
            device=device,
            train_loader=train_loader,
            valid_loader=valid_loader,
            test_loader=test_loader,
            loss_fn=loss_fn,
            transform_manager=transform_manager,
            scheduler=scheduler,
            logger=logger,
            ckpt_dir=save_dir_name,
        )
    elif args.var_only:
        logger.info("[ABLATION] Var only")
        trainer = UltimateVarWMTrainer(
            code_encoder=encoder,
            extract_encoder=extract_encoder,
            wm_encoder=wm_encoder,
            selector=selector,
            approximator=approximator,
            wm_decoder=wm_decoder,
            scheduled_optimizer=scheduled_optim,
            other_optimizer=other_optim,
            device=device,
            train_loader=train_loader,
            valid_loader=valid_loader,
            test_loader=test_loader,
            loss_fn=loss_fn,
            transform_manager=transform_manager,
            scheduler=scheduler,
            logger=logger,
            ckpt_dir=save_dir_name,
            var_transform_mode=VAR_TRANSFORM_MODE,
        )
    else:
        trainer = UltimateWMTrainer(
            encoder,
            extract_encoder,
            wm_encoder,
            selector,
            approximator,
            wm_decoder,
            scheduled_optim,
            other_optim,
            discriminator,
            discriminator_optimizer,
            device,
            train_loader,
            valid_loader,
            test_loader,
            loss_fn,
            transform_manager,
            w_var=args.wv,
            w_style=args.wt,
            adv_weight=args.adv_lambda,
            adv_steps=args.adv_steps,
            adv_target_label=args.adv_target_label,
            adv_objective=args.adv_objective,
            undetect_weight=args.undetect_lambda,
            selector_entropy_weight=args.selector_entropy_lambda,
            selector_entropy_ramp_values=entropy_ramp_values,
            selector_entropy_ramp_starts=entropy_ramp_starts,
            message_loss_weight=args.message_loss_weight,
            message_focal_gamma=args.message_focal_gamma,
            cw_n_bits=args.cw_n_bits,
            cw_loss_weight=args.cw_lambda,
            cw_align_weight=args.cw_align_lambda,
            coral_weight=args.coral_lambda,
            sim_weight=args.sim_lambda,
            mean_align_weight=args.mean_align_lambda,
            norm_align_weight=args.norm_align_lambda,
            residual_center_weight=args.residual_center_lambda,
            mmd_weight=args.mmd_lambda,
            benign_inv_weight=args.benign_inv_lambda,
            sparse_weight=args.sparse_lambda,
            rob_weight=args.rob_lambda,
            style_balance_weight=args.style_balance_lambda,
            var_balance_weight=args.var_balance_lambda,
            choice_balance_java_only=not args.choice_balance_all_langs,
            wm_feature_scale=wm_feature_scale,
            freeze_backbone_stage2=args.freeze_backbone_stage2,
            freeze_decoder_stage2=args.freeze_decoder_stage2,
            stealth_gate_msg_loss=args.stealth_gate_msg_loss,
            stealth_gate_sharpness=args.stealth_gate_sharpness,
            scheduler=scheduler,
            logger=logger,
            ckpt_dir=save_dir_name,
            var_transform_mode=VAR_TRANSFORM_MODE,
        )
        trainer.set_var_random_mask_enabled(not args.var_nomask)
        logger.info(f"w_var: {args.wv}, w_style: {args.wt}")
        logger.info(f"var mask enabled: {not args.var_nomask}")
        logger.info(
            "adversarial config: "
            f"lambda={args.adv_lambda}, target={args.adv_target_label}, "
            f"undetect_lambda={args.undetect_lambda}, "
            f"selector_entropy_lambda={args.selector_entropy_lambda}, "
            f"selector_entropy_ramp_values={entropy_ramp_values}, "
            f"selector_entropy_ramp_starts={entropy_ramp_starts}, "
                f"message_head={args.use_message_head}, message_loss_weight={args.message_loss_weight}, "
                f"message_focal_gamma={args.message_focal_gamma}, "
                f"cw_n_bits={args.cw_n_bits}, cw_lambda={args.cw_lambda}, "
                f"cw_align_lambda={args.cw_align_lambda}, "
                f"coral_lambda={args.coral_lambda}, "
                f"sim_lambda={args.sim_lambda}, sparse_lambda={args.sparse_lambda}, "
                f"sim_lambda={args.sim_lambda}, mean_align_lambda={args.mean_align_lambda}, "
                f"norm_align_lambda={args.norm_align_lambda}, residual_center_lambda={args.residual_center_lambda}, "
                f"mmd_lambda={args.mmd_lambda}, benign_inv_lambda={args.benign_inv_lambda}, "
                f"sparse_lambda={args.sparse_lambda}, "
                f"rob_lambda={args.rob_lambda}, style_balance_lambda={args.style_balance_lambda}, "
                f"var_balance_lambda={args.var_balance_lambda}, "
                f"choice_balance_java_only={not args.choice_balance_all_langs}, "
                f"wm_feature_scale={wm_feature_scale}, "
                f"freeze_backbone_stage2={args.freeze_backbone_stage2}, "
                f"freeze_decoder_stage2={args.freeze_decoder_stage2}, "
                f"stealth_gate_msg_loss={args.stealth_gate_msg_loss}, "
                f"stealth_gate_sharpness={args.stealth_gate_sharpness}, "
                f"objective={args.adv_objective}"
            )
    if args.resume_ckpt:
        if hasattr(trainer, "load_models"):
            resume_candidates = [args.resume_ckpt]
            resume_dir = os.path.dirname(args.resume_ckpt) or "."
            resume_candidates.extend(
                [
                    os.path.join(resume_dir, "models_best.pt"),
                    os.path.join(resume_dir, "models_24.pt"),
                    os.path.join(resume_dir, "models_19.pt"),
                    os.path.join(resume_dir, "models_backup.pt"),
                ]
            )
            # add any epoch checkpoints as additional fallback candidates
            epoch_ckpts = sorted(
                glob.glob(os.path.join(resume_dir, "models_*.pt")),
                reverse=True,
            )
            resume_candidates.extend(epoch_ckpts)

            loaded = False
            tried = set()
            for ckpt_path in resume_candidates:
                if ckpt_path in tried or not os.path.isfile(ckpt_path):
                    continue
                tried.add(ckpt_path)
                try:
                    logger.info(f"Resuming from checkpoint: {ckpt_path}")
                    trainer.load_models(ckpt_path)
                    loaded = True
                    break
                except Exception as exc:
                    logger.warning(f"Failed to load checkpoint {ckpt_path}: {exc}")
            if not loaded:
                raise RuntimeError(
                    "No valid checkpoint could be loaded. "
                    "The specified checkpoint may be corrupted (common after forced interrupt during save)."
                )
        else:
            logger.warning("Trainer does not support resume loading; ignoring --resume_ckpt")

    if args.freeze_backbone_stage2:
        logger.info("Freezing backbone encoders for stage-2 fine-tuning")
        for p in trainer.code_encoder.parameters():
            p.requires_grad = False
        if trainer.extract_encoder is not None:
            for p in trainer.extract_encoder.parameters():
                p.requires_grad = False
    if args.freeze_decoder_stage2:
        logger.info("Freezing watermark decoder for stage-2 fine-tuning")
        for p in trainer.wm_decoder.parameters():
            p.requires_grad = False
            
    if hasattr(trainer, "do_train"):
        do_train_params = inspect.signature(trainer.do_train).parameters
        if "start_epoch" in do_train_params:
            trainer.do_train(N_EPOCHS, start_epoch=args.resume_epoch)
        else:
            trainer.do_train(N_EPOCHS)


if __name__ == "__main__":
    main()