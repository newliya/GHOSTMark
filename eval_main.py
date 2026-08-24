import os
import copy
import json
import time
import torch
import torch.nn.functional as F
import pickle
import random
import tree_sitter
from tqdm import tqdm
from collections import defaultdict
from argparse import ArgumentParser
from torch.utils.data import DataLoader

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
)

from data_processing import CodeVocab
from metrics import calc_code_bleu
from metrics.syntax_match import check_tree_validity
from code_tokenizer import tokens_to_strings
from eval_utils import (
    JitAdversarialTransformProvider,
    compute_msg_acc,
    bits_to_message_class,
    codeword_probs_to_message_class,
    decode_wm_predictions,
)
from code_transform_provider import CodeTransformProvider
from runtime_data_manager import InMemoryJitRuntimeDataManager
from data_processing import JsonlWMDatasetProcessor, DynamicWMCollator
from logger_setup import setup_evaluation_logger
import mutable_tree.transformers as ast_transformers


def parse_args_for_evaluation():
    parser = ArgumentParser()
    parser.add_argument(
        "--dataset",
        choices=["github_c_funcs", "github_java_funcs", "csn_java", "csn_js"],
        default="github_c_funcs",
    )
    parser.add_argument("--lang", choices=["cpp", "java", "javascript"], default="c")
    parser.add_argument("--dataset_dir", type=str, default="./datasets/github_c_funcs")
    parser.add_argument("--n_bits", type=int, default=4)
    parser.add_argument("--checkpoint_path", type=str, default="./ckpts/something.pt")
    parser.add_argument("--seed", type=int, default=42)

    parser.add_argument("--trans_adv", action="store_true")
    parser.add_argument("--n_trans_adv", type=int, default=1)

    parser.add_argument("--var_adv", action="store_true")
    parser.add_argument("--var_nomask", action="store_true")
    parser.add_argument("--varmask_prob", type=float, default=0.5)
    parser.add_argument("--var_adv_proportion", type=float, default=None)
    parser.add_argument("--var_adv_budget", type=int, default=None)

    parser.add_argument("--all_adv", action="store_true")

    parser.add_argument("--model_arch", choices=["gru", "transformer"], default="gru")
    parser.add_argument("--shared_encoder", action="store_true")

    parser.add_argument(
        "--var_transform_mode", choices=["replace", "append"], default="replace"
    )

    parser.add_argument("--write_output", action="store_true")
    parser.add_argument(
        "--select_policy", choices=["argmax", "pareto_safe"], default="pareto_safe"
    )
    parser.add_argument("--select_topk_var", type=int, default=8)
    parser.add_argument("--select_topk_style", type=int, default=4)
    parser.add_argument("--select_cw_margin", type=float, default=0.10)
    parser.add_argument("--select_stealth_lambda", type=float, default=1.0)
    parser.add_argument("--select_robust_probe", action="store_true")

    return parser.parse_args()


def _topk_ids(logits: torch.Tensor, k: int):
    k = max(1, min(k, logits.numel()))
    vals, idxs = torch.topk(logits, k=k, dim=0)
    _ = vals
    return idxs.tolist()


def _cw_margin_from_outputs(outputs, wms: torch.Tensor, n_bits: int) -> float:
    if not isinstance(outputs, dict):
        return 1e6
    cw_logits = outputs.get("cw_logits")
    if cw_logits is None:
        return 1e6
    cw_bits = cw_logits.size(1)
    if cw_bits <= n_bits:
        return 1e6

    cw_probs = torch.sigmoid(cw_logits)
    msg_targets = bits_to_message_class(wms.long(), n_bits)
    _, cls_logits = codeword_probs_to_message_class(cw_probs, n_bits, cw_bits)
    tgt_logit = cls_logits[0, msg_targets[0]].item()
    cls_logits = cls_logits.clone()
    cls_logits[0, msg_targets[0]] = -1e9
    best_wrong = torch.max(cls_logits[0]).item()
    return float(tgt_logit - best_wrong)


def main(args):
    logger = setup_evaluation_logger(args)
    logger.info(args)

    LANG = args.lang
    DATASET = args.dataset
    DATASET_DIR = args.dataset_dir
    N_BITS = args.n_bits
    CKPT_PATH = args.checkpoint_path
    DEVICE = torch.device("cuda")
    MODEL_ARCH = args.model_arch
    SHARED_ENCODER = args.shared_encoder
    RANDOM_MASK = not args.var_nomask
    VAR_MASK_PROB = args.varmask_prob
    VAR_TRANSFORM_MODE = args.var_transform_mode

    # seed
    SEED = args.seed
    random.seed(SEED)
    torch.manual_seed(SEED)

    PARSER_LANG = tree_sitter.Language("parser/languages.so", args.lang)
    ts_parser = tree_sitter.Parser()
    ts_parser.set_language(PARSER_LANG)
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

    transform_computer = CodeTransformProvider(LANG, ts_parser, code_transformers)
    adv = JitAdversarialTransformProvider(
        transform_computer,
        transforms_per_file=f"./datasets/transforms_per_file_{DATASET}.json",
        varname_path=f"./datasets/variable_names_{DATASET}.json",
        lang=LANG,
    )

    dataset_processor = JsonlWMDatasetProcessor(LANG)

    checkpoint_dict = torch.load(CKPT_PATH, map_location="cpu", weights_only=False)
    VAR_TRANSFORM_MODE = checkpoint_dict.get("var_transform_mode", VAR_TRANSFORM_MODE)
    wm_feature_scale = checkpoint_dict.get(
        "wm_feature_scale", 0.7 if LANG == "java" else 1.0
    )
    if "vocab" in checkpoint_dict:
        vocab: CodeVocab = checkpoint_dict["vocab"]
    else:
        logger.warning(
            "Checkpoint does not contain vocab; rebuilding vocab from the training split. "
            "For exact reproducibility, prefer checkpoints saved after vocab persistence was added."
        )
        train_instances_for_vocab = dataset_processor.load_jsonl(
            DATASET_DIR, split="train"
        )
        vocab = dataset_processor.build_vocab(train_instances_for_vocab)
        expected_vocab_size = checkpoint_dict["model"]["embedding.weight"].shape[0]
        if len(vocab) != expected_vocab_size:
            raise ValueError(
                "Rebuilt vocab size does not match checkpoint embedding size: "
                f"rebuilt={len(vocab)}, checkpoint={expected_vocab_size}. "
                "Please re-run training so the checkpoint saves its vocab."
            )
    test_instances = dataset_processor.load_jsonl(DATASET_DIR, split="test")
    raw_test_objs = dataset_processor.load_raw_jsonl(DATASET_DIR, split="test")
    test_dataset = dataset_processor.build_dataset(test_instances, vocab)
    new_test_objs = []
    adv_test_objs = []

    print(f"Vocab size: {len(vocab)}")
    print(f"Test size: {len(test_dataset)}")
    print(f"  Original test size: {len(test_instances)}")

    if VAR_TRANSFORM_MODE == "replace":
        vmask = vocab.get_valid_identifier_mask()
    else:
        vmask = vocab.get_valid_highfreq_mask(2**N_BITS * 32)

    print(f"  invalid mask size: {sum(vmask)}")
    print(f"  valid size: {len(vmask) - sum(vmask)}")

    transform_manager = InMemoryJitRuntimeDataManager(
        transform_computer, test_instances, LANG
    )
    transform_manager.register_vocab(vocab)
    transform_manager.load_transform_mask(
        f"./datasets/feasible_transform_{DATASET}.json"
    )
    transform_manager.load_varname_dict(f"./datasets/variable_names_{DATASET}.json")
    transform_capacity = transform_manager.get_transform_capacity()
    print(f"Transform capacity: {transform_capacity}")

    # build models
    print("building models")
    test_loader = DataLoader(
        test_dataset, batch_size=1, shuffle=False, collate_fn=DynamicWMCollator(N_BITS)
    )

    logger.info(f"Using {MODEL_ARCH}")
    if MODEL_ARCH == "gru":
        FEATURE_DIM = 768
        encoder = GRUEncoder(
            vocab_size=len(vocab), hidden_size=FEATURE_DIM, embedding_size=FEATURE_DIM
        )
    elif MODEL_ARCH == "transformer":
        FEATURE_DIM = 768
        encoder = TransformerEncoderExtractor(
            vocab_size=len(vocab), embedding_size=FEATURE_DIM, hidden_size=FEATURE_DIM
        )

    selector = TransformSelector(
        vocab_size=len(vocab),
        transform_capacity=transform_capacity,
        input_dim=FEATURE_DIM,
        vocab_mask=vmask,
        random_mask_prob=VAR_MASK_PROB,
    )
    approximator_state = checkpoint_dict.get("approximator", {})
    if checkpoint_dict.get("channel_ablation") == "var_only" or (
        approximator_state and "t_embeddings.weight" not in approximator_state
    ):
        approximator = VarApproximator(
            vocab_size=len(vocab), input_dim=FEATURE_DIM, output_dim=FEATURE_DIM
        )
    elif checkpoint_dict.get("channel_ablation") == "style_only" or (
        approximator_state
        and "t_embeddings.weight" in approximator_state
        and approximator_state.get("fc1.weight").shape[1] == FEATURE_DIM * 2
    ):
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
    wm_encoder = WMLinearEncoder(N_BITS, embedding_dim=FEATURE_DIM)
    decoder_state = checkpoint_dict.get("wm_decoder", {})
    use_message_head = checkpoint_dict.get(
        "wm_decoder_use_message_head",
        any(k.startswith("msg_head.") for k in decoder_state),
    )
    cw_bits = checkpoint_dict.get(
        "wm_decoder_cw_bits",
        (
            decoder_state["cw_head.weight"].shape[0]
            if "cw_head.weight" in decoder_state
            else N_BITS
        ),
    )
    if use_message_head:
        wm_decoder = MultiTaskWMDecoder(
            input_dim=FEATURE_DIM, hidden_dim=FEATURE_DIM, n_bits=N_BITS, cw_bits=cw_bits
        )
    else:
        wm_decoder = MLP2(output_dim=N_BITS, bn=False, input_dim=FEATURE_DIM)
    extract_encoder = None

    print(f"loading checkpoint from {CKPT_PATH}")
    ckpt_save = checkpoint_dict
    encoder.load_state_dict(ckpt_save["model"])
    if extract_encoder is not None:
        extract_encoder.load_state_dict(ckpt_save["extract_encoder"])
    wm_encoder.load_state_dict(ckpt_save["wm_encoder"])
    wm_decoder.load_state_dict(ckpt_save["wm_decoder"], strict=not use_message_head)
    selector.load_state_dict(ckpt_save["selector"])
    approximator.load_state_dict(ckpt_save["approximator"])

    tot_params = sum([p.numel() for p in encoder.parameters()])
    print(f"Total parameters: {tot_params:,}")

    encoder.to(DEVICE)
    if extract_encoder is not None:
        extract_encoder.to(DEVICE)
    selector.to(DEVICE)
    approximator.to(DEVICE)
    wm_encoder.to(DEVICE)
    wm_decoder.to(DEVICE)

    encoder.eval()
    if extract_encoder is not None:
        extract_encoder.eval()
    selector.eval()
    approximator.eval()
    wm_encoder.eval()
    wm_decoder.eval()

    n_samples = 0
    tot_acc = 0
    sadv_acc = 0
    vadv_acc = 0
    dcadv_acc = 0

    tot_msg_acc = 0
    sadv_msg_acc = 0
    vadv_msg_acc = 0
    dcadv_msg_acc = 0

    tot_embed_time = 0
    tot_extract_time = 0

    codebleu_res = defaultdict(int)
    adv_codebleu_res = defaultdict(int)
    repo_wise = DATASET in {"csn_java", "csn_js"}  # only for csn datasets
    repowise_long_msg = defaultdict(list)
    repowise_long_gt = defaultdict(list)
    repowise_long_msg_adv = defaultdict(list)

    valid_t = 0
    valid_all = len(test_dataset)

    print("beginning evaluation")
    # eval starts from here
    with torch.no_grad():
        prog = tqdm(test_loader)
        for bid, batch in enumerate(prog):
            test_obj = copy.deepcopy(raw_test_objs[bid])
            repo = test_obj["repo"] if "repo" in test_obj else None

            adv_obj = copy.deepcopy(raw_test_objs[bid])

            (x, lengths, src_mask, instance_ids, wms, wmids) = batch
            wms = wms.float()
            B = x.shape[0]

            x = x.to(DEVICE)
            wms = wms.to(DEVICE)
            wmids = wmids.to(DEVICE)
            src_mask = src_mask.to(DEVICE)

            # get style masks
            embed_start = time.time()
            s_feasible = transform_manager.get_feasible_transform_ids(instance_ids)
            s_feasible_01 = []
            for s_f in s_feasible:
                val = torch.ones(transform_capacity, device=DEVICE).bool()
                val[s_f] = False
                s_feasible_01.append(val)
            s_masks = torch.stack(s_feasible_01, dim=0)

            # simulated watermark encoding
            # get transform and variable substitution predictions
            code_feature = encoder(x, lengths, src_mask)
            wm_feature = wm_encoder(wms) * wm_feature_scale
            ori_instances = transform_manager.get_original_instances(instance_ids)
            v_masks, v_bias, candidate_maps = (
                transform_manager.get_alert_candidate_constraints(
                    ori_instances, vocab_size=len(vocab)
                )
            )
            v_masks = v_masks.to(DEVICE)
            v_bias = v_bias.to(DEVICE)

            vs_output = selector.var_selector_forward(
                code_feature,
                wm_feature,
                variable_mask=v_masks,
                random_mask=RANDOM_MASK,
                adaptive_random_mask=True,
                logit_bias=v_bias,
            )
            ss_output = selector.transform_selector_forward(
                code_feature, wm_feature, transform_mask=s_masks
            )
            vs_ids = torch.argmax(vs_output, dim=1).tolist()
            ss_ids = torch.argmax(ss_output, dim=1).tolist()

            if args.select_policy == "pareto_safe":
                base_vs = vs_ids[0]
                base_ss = ss_ids[0]
                vs_candidates = _topk_ids(vs_output[0], args.select_topk_var)
                ss_candidates = _topk_ids(ss_output[0], args.select_topk_style)
                candidate_pairs = [(v, s) for v in vs_candidates for s in ss_candidates]
                if (base_vs, base_ss) not in candidate_pairs:
                    candidate_pairs.append((base_vs, base_ss))

                eligible = []
                msg_only = []
                fallback_best = None
                fallback_best_margin = -1e9
                for cand_vs, cand_ss in candidate_pairs:
                    cand_instances, cand_updates = (
                        transform_manager.varname_transform_on_instances(
                            ori_instances,
                            [cand_vs],
                            mode=VAR_TRANSFORM_MODE,
                            candidate_maps=candidate_maps,
                        )
                    )
                    cand_instances = transform_manager.transform_on_instances(
                        cand_instances, [cand_ss]
                    )
                    c_x, c_l, c_m = transform_manager.load_to_tensor(cand_instances)
                    c_x = c_x.to(DEVICE)
                    c_m = c_m.to(DEVICE)
                    cand_features = (
                        extract_encoder(c_x, c_l, c_m)
                        if extract_encoder is not None
                        else encoder(c_x, c_l, c_m)
                    )
                    cand_outputs = wm_decoder(cand_features)
                    _, cand_preds, _ = decode_wm_predictions(cand_outputs, args.n_bits)
                    msg_ok = bool(torch.all(cand_preds[0] == wms[0]).item())
                    cw_margin = _cw_margin_from_outputs(cand_outputs, wms, args.n_bits)
                    if cw_margin > fallback_best_margin:
                        fallback_best_margin = cw_margin
                        fallback_best = (cand_vs, cand_ss, cand_instances, cand_updates)
                    if not msg_ok:
                        continue

                    robust_ok = True
                    if args.select_robust_probe:
                        probe_style_ids = adv.get_adv_style_transforms(cand_instances, 1)
                        probe_style_instances = transform_manager.transform_on_instances(
                            cand_instances, probe_style_ids
                        )
                        p_x, p_l, p_m = transform_manager.load_to_tensor(
                            probe_style_instances
                        )
                        p_x = p_x.to(DEVICE)
                        p_m = p_m.to(DEVICE)
                        probe_style_features = (
                            extract_encoder(p_x, p_l, p_m)
                            if extract_encoder is not None
                            else encoder(p_x, p_l, p_m)
                        )
                        probe_style_outputs = wm_decoder(probe_style_features)
                        _, probe_style_preds, _ = decode_wm_predictions(
                            probe_style_outputs, args.n_bits
                        )
                        style_ok = bool(
                            torch.all(probe_style_preds[0] == wms[0]).item()
                        )

                        probe_var_instances, _ = adv.adv_varname_transform(
                            cand_instances,
                            proportion=0.25,
                            var_updates=cand_updates,
                        )
                        probe_var_instances = transform_manager.transform_on_instances(
                            probe_var_instances, [cand_ss], allow_cache=False
                        )
                        pv_x, pv_l, pv_m = transform_manager.load_to_tensor(
                            probe_var_instances
                        )
                        pv_x = pv_x.to(DEVICE)
                        pv_m = pv_m.to(DEVICE)
                        probe_var_features = (
                            extract_encoder(pv_x, pv_l, pv_m)
                            if extract_encoder is not None
                            else encoder(pv_x, pv_l, pv_m)
                        )
                        probe_var_outputs = wm_decoder(probe_var_features)
                        _, probe_var_preds, _ = decode_wm_predictions(
                            probe_var_outputs, args.n_bits
                        )
                        var_ok = bool(torch.all(probe_var_preds[0] == wms[0]).item())
                        robust_ok = style_ok and var_ok

                    feat_delta = F.mse_loss(cand_features, code_feature)
                    cos_delta = 1 - F.cosine_similarity(cand_features, code_feature).mean()
                    norm_delta = torch.abs(
                        cand_features.norm(dim=1) - code_feature.norm(dim=1)
                    ).mean()
                    stealth_score = (
                        args.select_stealth_lambda * feat_delta.item()
                        + 0.2 * cos_delta.item()
                        + 0.05 * norm_delta.item()
                    )
                    candidate_item = (
                        stealth_score,
                        cand_vs,
                        cand_ss,
                        cand_instances,
                        cand_updates,
                    )
                    if cw_margin >= args.select_cw_margin and robust_ok:
                        eligible.append(candidate_item)
                    else:
                        msg_only.append((cw_margin, candidate_item))

                if eligible:
                    eligible.sort(key=lambda x: x[0])
                    _, best_vs, best_ss, t_instances, updates = eligible[0]
                    vs_ids = [best_vs]
                    ss_ids = [best_ss]
                elif msg_only:
                    msg_only.sort(key=lambda x: x[0], reverse=True)
                    _, picked = msg_only[0]
                    _, best_vs, best_ss, t_instances, updates = picked
                    vs_ids = [best_vs]
                    ss_ids = [best_ss]
                elif fallback_best is not None:
                    best_vs, best_ss, t_instances, updates = fallback_best
                    vs_ids = [best_vs]
                    ss_ids = [best_ss]
                else:
                    t_instances, updates = transform_manager.varname_transform_on_instances(
                        ori_instances,
                        vs_ids,
                        mode=VAR_TRANSFORM_MODE,
                        candidate_maps=candidate_maps,
                    )
                    t_instances = transform_manager.transform_on_instances(
                        t_instances, ss_ids
                    )
            else:
                # transform code
                t_instances, updates = transform_manager.varname_transform_on_instances(
                    ori_instances,
                    vs_ids,
                    mode=VAR_TRANSFORM_MODE,
                    candidate_maps=candidate_maps,
                )
                t_instances = transform_manager.transform_on_instances(t_instances, ss_ids)

            embed_time = time.time() - embed_start

            # simulated decoding process
            dec_x, dec_l, dec_m = transform_manager.load_to_tensor(t_instances)
            dec_x = dec_x.to(DEVICE)
            dec_m = dec_m.to(DEVICE)

            extract_start = time.time()
            if extract_encoder is not None:
                t_features = extract_encoder(dec_x, dec_l, dec_m)
            else:
                t_features = encoder(dec_x, dec_l, dec_m)
            outputs = wm_decoder(t_features)
            _, preds, _ = decode_wm_predictions(outputs, args.n_bits)
            extract_time = time.time() - extract_start

            tot_embed_time += embed_time
            tot_extract_time += extract_time

            tot_acc += torch.sum(torch.mean((preds == wms).float(), dim=1)).item()
            tot_msg_acc += compute_msg_acc(preds, wms, n_bits=args.n_bits)

            if repo_wise:
                repowise_long_msg[repo].extend(preds[0].tolist())
                repowise_long_gt[repo].extend(wms[0].long().tolist())

            # update instance
            test_obj["watermark"] = wms[0].long().tolist()
            test_obj["extract"] = preds[0].tolist()
            test_obj["output_original_func"] = False
            test_obj["after_watermark"] = tokens_to_strings(
                t_instances[0].source_tokens
            )
            new_test_objs.append(test_obj)

            # code style adversarial attack
            if args.trans_adv:
                # sadv_ids = torch.randint(0, transform_capacity, (B, ), device=DEVICE)
                sadv_ids = adv.get_adv_style_transforms(t_instances, args.n_trans_adv)
                sadv_instances = transform_manager.transform_on_instances(
                    t_instances, sadv_ids
                )
                sadv_x, sadv_l, sadv_m = transform_manager.load_to_tensor(
                    sadv_instances
                )
                sadv_x = sadv_x.to(DEVICE)
                sadv_m = sadv_m.to(DEVICE)

                if extract_encoder is not None:
                    sadv_features = extract_encoder(sadv_x, sadv_l, sadv_m)
                else:
                    sadv_features = encoder(sadv_x, sadv_l, sadv_m)

                sadv_outputs = wm_decoder(sadv_features)
                _, sadv_preds, _ = decode_wm_predictions(sadv_outputs, args.n_bits)
                sadv_acc += torch.sum(
                    torch.mean((sadv_preds == wms).float(), dim=1)
                ).item()
                sadv_msg_acc += compute_msg_acc(sadv_preds, wms, n_bits=args.n_bits)

                adv_obj["watermark"] = wms[0].long().tolist()
                adv_obj["extract"] = sadv_preds[0].tolist()
                adv_obj["output_original_func"] = False
                adv_obj["after_watermark"] = tokens_to_strings(
                    sadv_instances[0].source_tokens
                )
                adv_test_objs.append(adv_obj)
                if repo_wise:
                    repowise_long_msg_adv[repo].extend(sadv_preds[0].tolist())

            # variable substitution attack
            if args.var_adv:
                vadv_instances, vadv_updates = adv.adv_varname_transform(
                    t_instances, proportion=args.var_adv_proportion, var_updates=updates
                )
                vadv_instances = transform_manager.transform_on_instances(
                    vadv_instances, ss_ids, allow_cache=False
                )  # recover style
                vadv_x, vadv_l, vadv_m = transform_manager.load_to_tensor(
                    vadv_instances
                )
                vadv_x = vadv_x.to(DEVICE)
                vadv_m = vadv_m.to(DEVICE)

                if extract_encoder is not None:
                    vadv_features = extract_encoder(vadv_x, vadv_l, vadv_m)
                else:
                    vadv_features = encoder(vadv_x, vadv_l, vadv_m)

                vadv_outputs = wm_decoder(vadv_features)
                _, vadv_preds, _ = decode_wm_predictions(vadv_outputs, args.n_bits)
                vadv_acc += torch.sum(
                    torch.mean((vadv_preds == wms).float(), dim=1)
                ).item()
                vadv_msg_acc += compute_msg_acc(vadv_preds, wms, n_bits=args.n_bits)

                adv_obj["watermark"] = wms[0].long().tolist()
                adv_obj["extract"] = vadv_preds[0].tolist()
                adv_obj["output_original_func"] = False
                adv_obj["after_watermark"] = tokens_to_strings(
                    vadv_instances[0].source_tokens
                )
                adv_test_objs.append(adv_obj)
                if repo_wise:
                    repowise_long_msg_adv[repo].extend(vadv_preds[0].tolist())

            if args.all_adv:
                # dual-channel adversary
                # fixed 50% random substitution & 2 random transformations
                dcadv_tids = adv.get_adv_style_transforms(t_instances, n_transforms=2)
                dcadv_instances = transform_manager.get_transformed_codes_by_pred(
                    instance_ids, dcadv_tids
                )
                # recover substituted variable names
                dcadv_instances = adv.redo_varname_transform(dcadv_instances, updates)
                dcadv_instances, dcadv_updates = adv.adv_varname_transform(
                    dcadv_instances, proportion=0.5, var_updates=updates
                )

                dcadv_x, dcadv_l, dcadv_m = transform_manager.load_to_tensor(
                    dcadv_instances
                )
                dcadv_x = dcadv_x.to(DEVICE)
                dcadv_m = dcadv_m.to(DEVICE)

                if extract_encoder is not None:
                    dcadv_features = extract_encoder(dcadv_x, dcadv_l, dcadv_m)
                else:
                    dcadv_features = encoder(dcadv_x, dcadv_l, dcadv_m)

                dcadv_outputs = wm_decoder(dcadv_features)
                _, dcadv_preds, _ = decode_wm_predictions(dcadv_outputs, args.n_bits)
                dcadv_acc += torch.sum(
                    torch.mean((dcadv_preds == wms).float(), dim=1)
                ).item()
                dcadv_msg_acc += compute_msg_acc(dcadv_preds, wms, n_bits=args.n_bits)

                adv_obj["watermark"] = wms[0].long().tolist()
                adv_obj["extract"] = dcadv_preds[0].tolist()
                adv_obj["output_original_func"] = False
                adv_obj["after_watermark"] = tokens_to_strings(
                    dcadv_instances[0].source_tokens
                )
                adv_test_objs.append(adv_obj)
                if repo_wise:
                    repowise_long_msg_adv[repo].extend(dcadv_preds[0].tolist())

            # log results
            ori_instances = transform_manager.get_original_instances(instance_ids)
            for i in range(B):
                logger.info(f"Sample No.{n_samples + 1}")
                logger.info(f"Watermark: {wms[i].long().tolist()}")
                logger.info(f"Predicted: {preds[i].tolist()}")
                if args.trans_adv:
                    logger.info(f"Style Adv Pred: {sadv_preds[i].tolist()}")
                if args.var_adv:
                    logger.info(f"Var Adv Pred: {vadv_preds[i].tolist()}")

                ori_str = tokens_to_strings(ori_instances[i].source_tokens)
                t_str = tokens_to_strings(t_instances[i].source_tokens)
                logger.info(f"Original Code: {ori_str}")
                logger.info(f"Transformed Code: {t_str}")
                logger.info(f"Variable Updates: {updates[i]}")
                transform_keys = transform_computer.get_transform_keys()[ss_ids[i]]
                logger.info(f"Style Changes: {transform_keys}")

                ori_vs_trans = calc_code_bleu.evaluate_per_example(
                    ori_str, t_str, lang=LANG
                )
                for key in ori_vs_trans.keys():
                    codebleu_res[key] += ori_vs_trans[key]

                # NOTE: we are using the orinal source code to check the validity
                # because the string reconstructed from tokens is not lossless
                if LANG == "java":
                    t_source = f"public class Wrapper {{ {t_instances[i].source} }}"
                else:
                    t_source = t_instances[i].source
                if check_tree_validity(
                    ts_parser.parse(t_source.encode("utf-8")).root_node
                ):
                    valid_t += 1
                else:
                    print(f"{n_samples + 1} invalid (transformed);")
                    logger.info("!!! Invalid Transformed Code !!!")
                    logger.info(t_instances[i].id)
                    logger.info(t_instances[i].transform_keys)
                    logger.info(t_instances[i].source)
                    logger.info("!!! End of Sample !!!")

                if args.var_adv:
                    vadv_str = tokens_to_strings(vadv_instances[i].source_tokens)
                    logger.info(f"Var Adv Code: {vadv_str}")
                    logger.info(f"Var Adv Updates: {vadv_updates[i]}")

                    trans_vs_adv = calc_code_bleu.evaluate_per_example(
                        reference=t_str, hypothesis=vadv_str, lang=args.lang
                    )
                    for key in trans_vs_adv.keys():
                        adv_codebleu_res[key] += trans_vs_adv[key]

                if args.trans_adv:
                    sadv_str = tokens_to_strings(sadv_instances[i].source_tokens)
                    logger.info(f"Style Adv Code: {sadv_str}")
                    sadv_keys = transform_manager.get_transform_keys()[sadv_ids[i]]
                    logger.info(f"Style Adv Changes: {sadv_keys}")

                    trans_vs_adv = calc_code_bleu.evaluate_per_example(
                        reference=t_str, hypothesis=sadv_str, lang=args.lang
                    )
                    for key in trans_vs_adv.keys():
                        adv_codebleu_res[key] += trans_vs_adv[key]

                if args.all_adv:
                    dcadv_str = tokens_to_strings(dcadv_instances[i].source_tokens)
                    logger.info(f"Dual Adv Code: {dcadv_str}")
                    dcadv_keys = transform_manager.get_transform_keys()[dcadv_tids[i]]
                    logger.info(f"Dual Adv Changes: {dcadv_keys}")
                    logger.info(f"Dual Adv Updates: {dcadv_updates[i]}")

                    trans_vs_adv = calc_code_bleu.evaluate_per_example(
                        reference=t_str, hypothesis=dcadv_str, lang=args.lang
                    )
                    for key in trans_vs_adv.keys():
                        adv_codebleu_res[key] += trans_vs_adv[key]

                logger.info("=" * 80)

                n_samples += 1

        print(f"Number of samples: {n_samples:5d}")
        print(f"Accuracy: {tot_acc / n_samples:.4f}")
        print(f"Msg Accuracy: {tot_msg_acc / n_samples:.4f}")
        if args.trans_adv:
            print(f"Style Adv Accuracy: {sadv_acc / n_samples:.4f}")
            print(f"Style Adv Msg Accuracy: {sadv_msg_acc / n_samples:.4f}")
        if args.var_adv:
            print(f"Var Adv Accuracy: {vadv_acc / n_samples:.4f}")
            print(f"Var Adv Msg Accuracy: {vadv_msg_acc / n_samples:.4f}")
        if args.all_adv:
            print(f"Dual Adv Accuracy: {dcadv_acc / n_samples:.4f}")
            print(f"Dual Adv Msg Accuracy: {dcadv_msg_acc / n_samples:.4f}")

        logger.info(args)
        logger.info(f"Number of samples: {n_samples:5d}")
        logger.info(f"Accuracy: {tot_acc / n_samples:.4f}")
        logger.info(f"Msg Accuracy: {tot_msg_acc / n_samples:.4f}")
        if args.trans_adv:
            logger.info(f"Style Adv Accuracy: {sadv_acc / n_samples:.4f}")
            logger.info(f"Style Adv Msg Accuracy: {sadv_msg_acc / n_samples:.4f}")
        if args.var_adv:
            logger.info(f"Var Adv Accuracy: {vadv_acc / n_samples:.4f}")
            logger.info(f"Var Adv Msg Accuracy: {vadv_msg_acc / n_samples:.4f}")
        if args.all_adv:
            logger.info(f"Dual Adv Accuracy: {dcadv_acc / n_samples:.4f}")
            logger.info(f"Dual Adv Msg Accuracy: {dcadv_msg_acc / n_samples:.4f}")

        logger.info("CodeBLEU scores:")
        for key in codebleu_res.keys():
            logger.info("Original vs Transformed")
            logger.info(f"{key}: {codebleu_res[key] / n_samples:.4f}")
            logger.info("-" * 80)

        if args.trans_adv or args.var_adv or args.all_adv:
            for key in adv_codebleu_res.keys():
                logger.info("Transformed vs Adv")
                logger.info(f"{key}: {adv_codebleu_res[key] / n_samples:.4f}")
                logger.info("-" * 80)

        logger.info(
            f"Valid transformed: {valid_t}/{valid_all} ({valid_t / valid_all:.4f})"
        )

        logger.info(f"Average Embedding Time: {tot_embed_time / n_samples:.4f}")
        logger.info(f"Average Extraction Time: {tot_extract_time / n_samples:.4f}")
        avg_total_time = tot_embed_time / n_samples + tot_extract_time / n_samples
        logger.info(f"Average Total Time: {avg_total_time:.4f}")

    assert len(test_instances) == len(new_test_objs)
    ckpt_name = os.path.basename(os.path.dirname(args.checkpoint_path))
    if args.write_output:
        fo_name = f"./results/{ckpt_name}_test.jsonl"
        with open(fo_name, "w") as fo:
            for instance in new_test_objs:
                fo.write(json.dumps(instance, ensure_ascii=False) + "\n")
        print(f"Wrote test examples to {fo_name}")

    if args.var_adv or args.trans_adv or args.all_adv:
        assert len(test_instances) == len(adv_test_objs)
        if args.var_adv:
            label = (
                int(args.var_adv_proportion * 100)
                if args.var_adv_proportion is not None
                else args.var_adv_budget
            )
            fo_name = f"./results/{ckpt_name}_vadv{label}.jsonl"
        if args.trans_adv:
            fo_name = f"./results/{ckpt_name}_tadv_{args.n_trans_adv}.jsonl"
        if args.all_adv:
            fo_name = f"./results/{ckpt_name}_dcadv.jsonl"
        with open(fo_name, "w") as fo:
            for instance in adv_test_objs:
                fo.write(json.dumps(instance, ensure_ascii=False) + "\n")
        print(f"Wrote adversarial examples to {fo_name}")

    if repo_wise:
        if args.write_output:
            pickle.dump(
                [repowise_long_msg, repowise_long_gt],
                open(f"./results/{ckpt_name}_long.pkl", "wb"),
            )
        if args.var_adv:
            label = (
                int(args.var_adv_proportion * 100)
                if args.var_adv_proportion is not None
                else args.var_adv_budget
            )
            adv_res_save = f"./results/{ckpt_name}_vadv{label}_long.pkl"
            pickle.dump(
                [repowise_long_msg_adv, repowise_long_gt], open(adv_res_save, "wb")
            )
        if args.trans_adv:
            adv_res_save = f"./results/{ckpt_name}_tadv_{args.n_trans_adv}_long.pkl"
            pickle.dump(
                [repowise_long_msg_adv, repowise_long_gt], open(adv_res_save, "wb")
            )
        if args.all_adv:
            adv_res_save = f"./results/{ckpt_name}_dcadv_long.pkl"
            pickle.dump(
                [repowise_long_msg_adv, repowise_long_gt], open(adv_res_save, "wb")
            )


if __name__ == "__main__":
    args = parse_args_for_evaluation()
    main(args)