import torch
import random
import tree_sitter
import torch.nn as nn
import torch.optim as optim
import os
import glob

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
    FeatureDiscriminator,
)

from code_transform_provider import CodeTransformProvider
from runtime_data_manager import InMemoryJitRuntimeDataManager
from trainers import UltimateWMTrainer, UltimateVarWMTrainer, UltimateTransformTrainer
from data_processing import JsonlWMDatasetProcessor, DynamicWMCollator
import mutable_tree.transformers as ast_transformers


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
        "--msg_acc_floor",
        type=float,
        default=0.9,
        help=(
            "Minimum batch-level bit accuracy target for watermark decoding. "
            "When decoding falls below this value, regularization terms are "
            "down-weighted and decode losses are up-weighted."
        ),
    )
    parser.add_argument(
        "--msg_acc_tolerance",
        type=float,
        default=0.05,
        help=(
            "Tolerance band around --msg_acc_floor for adaptive loss scaling. "
            "Smaller values make the protection more aggressive."
        ),
    )
    parser.add_argument(
        "--reg_min_scale",
        type=float,
        default=0.1,
        help=(
            "Lower bound for scaling regularization losses "
            "(warp/adv/undetect) when message accuracy drops."
        ),
    )
    parser.add_argument(
        "--decode_boost_factor",
        type=float,
        default=10.0,
        help=(
            "Maximum extra multiplier for decode losses when message accuracy "
            "falls below --msg_acc_floor."
        ),
    )
    parser.add_argument(
        "--trans_decode_weight",
        type=float,
        default=2.0,
        help="Extra weight for transformed-path decode loss (t_loss).",
    )
    parser.add_argument(
        "--decode_noise_std",
        type=float,
        default=0.0,
        help=(
            "Std of Gaussian noise injected into warped features before decoding. "
            "Set to 0.0 to avoid harming message accuracy."
        ),
    )
    parser.add_argument(
        "--msg_acc_ema_beta",
        type=float,
        default=0.9,
        help="EMA momentum for strict message accuracy used by hard guard.",
    )
    parser.add_argument(
        "--hard_msg_guard",
        action="store_true",
        help=(
            "If enabled, when EMA message accuracy is below floor, disable "
            "regularization/adversarial objectives and train decode path only."
        ),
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

    return parser.parse_args()


def main():
    args = parse_args()
    N_EPOCHS = args.epochs
    LANG = args.lang
    DATASET = args.dataset
    DATASET_DIR = args.dataset_dir
    N_BITS = args.n_bits
    SEED = args.seed
    BATCH_SIZE = args.batch_size
    MODEL_ARCH = args.model_arch
    SHARED_ENCODER = args.shared_encoder
    VARMASK_PROB = args.varmask_prob
    VAR_TRANSFORM_MODE = args.var_transform_mode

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
    logger.info(f"Test size: {len(test_dataset)}")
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
        ]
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
            msg_acc_floor=args.msg_acc_floor,
            msg_acc_tolerance=args.msg_acc_tolerance,
            reg_min_scale=args.reg_min_scale,
            decode_boost_factor=args.decode_boost_factor,
            trans_decode_weight=args.trans_decode_weight,
            decode_noise_std=args.decode_noise_std,
            msg_acc_ema_beta=args.msg_acc_ema_beta,
            hard_msg_guard=args.hard_msg_guard,
            selector_entropy_weight=args.selector_entropy_lambda,
            selector_entropy_ramp_values=entropy_ramp_values,
            selector_entropy_ramp_starts=entropy_ramp_starts,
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
            f"msg_acc_floor={args.msg_acc_floor}, "
            f"msg_acc_tolerance={args.msg_acc_tolerance}, "
            f"reg_min_scale={args.reg_min_scale}, "
            f"decode_boost_factor={args.decode_boost_factor}, "
            f"trans_decode_weight={args.trans_decode_weight}, "
            f"decode_noise_std={args.decode_noise_std}, "
            f"msg_acc_ema_beta={args.msg_acc_ema_beta}, "
            f"hard_msg_guard={args.hard_msg_guard}, "
            f"selector_entropy_lambda={args.selector_entropy_lambda}, "
            f"selector_entropy_ramp_values={entropy_ramp_values}, "
            f"selector_entropy_ramp_starts={entropy_ramp_starts}, "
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

    if hasattr(trainer, "do_train"):
        try:
            trainer.do_train(N_EPOCHS, start_epoch=args.resume_epoch)
        except TypeError:
            trainer.do_train(N_EPOCHS)


if __name__ == "__main__":
    main()