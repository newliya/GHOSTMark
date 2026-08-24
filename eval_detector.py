import os
import json
import torch
import random
import tree_sitter
import torch.nn as nn
from tqdm import tqdm
import torch.nn.functional as F
from argparse import ArgumentParser
from torch.utils.data import DataLoader

from models import (
    TransformSelector,
    TransformerEncoderExtractor,
    GRUEncoder,
    ExtractGRUEncoder,
    WMLinearEncoder,
    FeatureDiscriminator,
    MultiTaskWMDecoder,
    MLP2,
)

from data_processing import JsonlWMDatasetProcessor, DynamicWMCollator, CodeVocab
from logger_setup import setup_evaluation_logger
from code_transform_provider import CodeTransformProvider
from runtime_data_manager import InMemoryJitRuntimeDataManager
import mutable_tree.transformers as ast_transformers
from eval_utils import bits_to_message_class, codeword_probs_to_message_class, decode_wm_predictions


def parse_args():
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

    parser.add_argument("--model_arch", choices=["gru", "transformer"], default="gru")
    parser.add_argument("--shared_encoder", action="store_true")
    parser.add_argument("--var_nomask", action="store_true")
    parser.add_argument("--varmask_prob", type=float, default=0.5)
    parser.add_argument(
        "--var_transform_mode", choices=["replace", "append"], default="replace"
    )

    parser.add_argument("--batch_size", type=int, default=64)
    parser.add_argument("--detector_hidden_dim", type=int, default=256)
    parser.add_argument("--detector_lr", type=float, default=1e-4)
    parser.add_argument("--detector_epochs", type=int, default=15)
    parser.add_argument("--max_train_samples", type=int, default=0)
    parser.add_argument("--max_test_samples", type=int, default=0)
    parser.add_argument("--write_output", action="store_true")
    parser.add_argument(
        "--select_policy", choices=["argmax", "pareto_safe"], default="pareto_safe"
    )
    parser.add_argument("--select_topk_var", type=int, default=8)
    parser.add_argument("--select_topk_style", type=int, default=4)
    parser.add_argument("--select_cw_margin", type=float, default=0.10)
    parser.add_argument("--select_stealth_lambda", type=float, default=1.0)
    parser.add_argument("--select_robust_probe", action="store_true")
    parser.add_argument(
        "--output_path",
        type=str,
        default="",
        help=(
            "Optional output path for detector metrics JSON. "
            "If empty, uses ./results/detector_eval_<dataset>_<model_arch>.json"
        ),
    )

    return parser.parse_args()


def compute_f1(preds: torch.Tensor, labels: torch.Tensor) -> float:
    preds = preds.long()
    labels = labels.long()
    tp = torch.sum((preds == 1) & (labels == 1)).item()
    fp = torch.sum((preds == 1) & (labels == 0)).item()
    fn = torch.sum((preds == 0) & (labels == 1)).item()
    precision = tp / (tp + fp + 1e-8)
    recall = tp / (tp + fn + 1e-8)
    return (2 * precision * recall) / (precision + recall + 1e-8)


def compute_auc(scores: torch.Tensor, labels: torch.Tensor) -> float:
    labels = labels.float()
    pos = labels.sum().item()
    neg = labels.numel() - pos
    if pos == 0 or neg == 0:
        return float("nan")
    sorted_idx = torch.argsort(scores, descending=True)
    labels_sorted = labels[sorted_idx]
    tps = torch.cumsum(labels_sorted, dim=0)
    fps = torch.cumsum(1 - labels_sorted, dim=0)
    tpr = tps / pos
    fpr = fps / neg
    tpr = torch.cat(
        [
            torch.tensor([0.0], device=scores.device),
            tpr,
            torch.tensor([1.0], device=scores.device),
        ]
    )
    fpr = torch.cat(
        [
            torch.tensor([0.0], device=scores.device),
            fpr,
            torch.tensor([1.0], device=scores.device),
        ]
    )
    return torch.trapz(tpr, fpr).item()


def _topk_ids(logits: torch.Tensor, k: int):
    k = max(1, min(k, logits.numel()))
    _, idxs = torch.topk(logits, k=k, dim=0)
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


def build_transform_manager(lang: str, dataset: str, all_instances):
    parser = tree_sitter.Parser()
    parser_lang = tree_sitter.Language("./parser/languages.so", lang)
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
    transform_computer = CodeTransformProvider(lang, parser, code_transformers)
    transform_manager = InMemoryJitRuntimeDataManager(
        transform_computer, all_instances, lang=lang
    )
    transform_manager.load_transform_mask(f"datasets/feasible_transform_{dataset}.json")
    transform_manager.load_varname_dict(f"datasets/variable_names_{dataset}.json")
    return transform_manager


def collect_features(
    dataloader: DataLoader,
    code_encoder: nn.Module,
    extract_encoder: nn.Module,
    selector: TransformSelector,
    wm_encoder: nn.Module,
    wm_decoder: nn.Module,
    transform_manager: InMemoryJitRuntimeDataManager,
    device: torch.device,
    random_mask: bool,
    var_transform_mode: str,
    wm_feature_scale: float,
    select_policy: str = "argmax",
    select_topk_var: int = 1,
    select_topk_style: int = 1,
    select_cw_margin: float = 0.20,
    select_stealth_lambda: float = 1.0,
):
    code_encoder.eval()
    if extract_encoder is not None:
        extract_encoder.eval()
    selector.eval()
    wm_encoder.eval()
    wm_decoder.eval()

    all_scores = []
    all_labels = []

    with torch.no_grad():
        for batch in tqdm(dataloader, desc="collect"):
            (x, lengths, src_mask, instance_ids, wms, wmids) = batch
            x = x.to(device)
            wms = wms.float().to(device)
            src_mask = src_mask.to(device)

            s_feasible = transform_manager.get_feasible_transform_ids(instance_ids)
            transform_capacity = transform_manager.get_transform_capacity()
            s_feasible_01 = []
            for s_f in s_feasible:
                val = torch.ones(transform_capacity, device=device).bool()
                val[s_f] = False
                s_feasible_01.append(val)
            s_masks = torch.stack(s_feasible_01, dim=0)

            code_feature = code_encoder(x, lengths, src_mask)
            wm_feature = wm_encoder(wms) * wm_feature_scale
            ori_instances = transform_manager.get_original_instances(instance_ids)
            v_masks, v_bias, candidate_maps = (
                transform_manager.get_alert_candidate_constraints(
                    ori_instances,
                    vocab_size=len(transform_manager.vocab),
                )
            )
            v_masks = v_masks.to(device)
            v_bias = v_bias.to(device)

            vs_output = selector.var_selector_forward(
                code_feature,
                wm_feature,
                variable_mask=v_masks,
                random_mask=random_mask,
                adaptive_random_mask=True,
                logit_bias=v_bias,
            )
            ss_output = selector.transform_selector_forward(
                code_feature, wm_feature, transform_mask=s_masks
            )
            if select_policy == "pareto_safe":
                selected_instances = []
                for i in range(x.size(0)):
                    base_vs = int(torch.argmax(vs_output[i]).item())
                    base_ss = int(torch.argmax(ss_output[i]).item())
                    vs_candidates = _topk_ids(vs_output[i], select_topk_var)
                    ss_candidates = _topk_ids(ss_output[i], select_topk_style)
                    candidate_pairs = [
                        (v, s) for v in vs_candidates for s in ss_candidates
                    ]
                    if (base_vs, base_ss) not in candidate_pairs:
                        candidate_pairs.append((base_vs, base_ss))

                    best_feasible = None
                    best_msg = None
                    best_margin = None
                    best_margin_val = -1e9
                    for cand_vs, cand_ss in candidate_pairs:
                        cand_instances, _ = (
                            transform_manager.varname_transform_on_instances(
                                [ori_instances[i]],
                                [cand_vs],
                                mode=var_transform_mode,
                                candidate_maps=[candidate_maps[i]],
                            )
                        )
                        cand_instances = transform_manager.transform_on_instances(
                            cand_instances, [cand_ss]
                        )
                        c_x, c_l, c_m = transform_manager.load_to_tensor(cand_instances)
                        c_x = c_x.to(device)
                        c_m = c_m.to(device)
                        cand_features = (
                            extract_encoder(c_x, c_l, c_m)
                            if extract_encoder is not None
                            else code_encoder(c_x, c_l, c_m)
                        )
                        cand_outputs = wm_decoder(cand_features)
                        _, cand_preds, _ = decode_wm_predictions(
                            cand_outputs, wms.size(1)
                        )
                        msg_ok = bool(torch.all(cand_preds[0] == wms[i]).item())
                        if not msg_ok:
                            continue
                        cw_margin = _cw_margin_from_outputs(
                            cand_outputs, wms[i : i + 1], wms.size(1)
                        )
                        feat_delta = F.mse_loss(cand_features, code_feature[i : i + 1])
                        cos_delta = 1 - F.cosine_similarity(
                            cand_features, code_feature[i : i + 1]
                        ).mean()
                        norm_delta = torch.abs(
                            cand_features.norm(dim=1)
                            - code_feature[i : i + 1].norm(dim=1)
                        ).mean()
                        stealth_score = (
                            select_stealth_lambda * feat_delta.item()
                            + 0.2 * cos_delta.item()
                            + 0.05 * norm_delta.item()
                        )
                        item = (stealth_score, cand_instances[0], cw_margin)
                        if cw_margin >= select_cw_margin and (
                            best_feasible is None or stealth_score < best_feasible[0]
                        ):
                            best_feasible = item
                        if best_msg is None or stealth_score < best_msg[0]:
                            best_msg = item
                        if cw_margin > best_margin_val:
                            best_margin_val = cw_margin
                            best_margin = item

                    if best_feasible is not None:
                        selected_instances.append(best_feasible[1])
                    elif best_msg is not None:
                        selected_instances.append(best_msg[1])
                    elif best_margin is not None:
                        selected_instances.append(best_margin[1])
                    else:
                        fallback_instances, _ = (
                            transform_manager.varname_transform_on_instances(
                                [ori_instances[i]],
                                [base_vs],
                                mode=var_transform_mode,
                                candidate_maps=[candidate_maps[i]],
                            )
                        )
                        fallback_instances = transform_manager.transform_on_instances(
                            fallback_instances, [base_ss]
                        )
                        selected_instances.append(fallback_instances[0])
                t_instances = selected_instances
            else:
                vs_ids = torch.argmax(vs_output, dim=1).tolist()
                ss_ids = torch.argmax(ss_output, dim=1).tolist()
                t_instances, _ = transform_manager.varname_transform_on_instances(
                    ori_instances,
                    vs_ids,
                    mode=var_transform_mode,
                    candidate_maps=candidate_maps,
                )
                t_instances = transform_manager.transform_on_instances(t_instances, ss_ids)

            tx, tl, tmask = transform_manager.load_to_tensor(t_instances)
            tx = tx.to(device)
            tmask = tmask.to(device)
            if extract_encoder is not None:
                tfeatures = extract_encoder(tx, tl, tmask)
            else:
                tfeatures = code_encoder(tx, tl, tmask)

            all_scores.append(code_feature.detach().cpu())
            all_labels.append(torch.zeros(code_feature.size(0), 1))
            all_scores.append(tfeatures.detach().cpu())
            all_labels.append(torch.ones(tfeatures.size(0), 1))

    scores = torch.cat(all_scores, dim=0)
    labels = torch.cat(all_labels, dim=0)
    return scores, labels


def main():
    args = parse_args()
    logger = setup_evaluation_logger(args, prefix="detector")
    logger.info(args)

    device = torch.device("cuda")
    random.seed(args.seed)
    torch.manual_seed(args.seed)

    dataset_processor = JsonlWMDatasetProcessor(lang=args.lang)
    instance_dict = dataset_processor.load_jsonls(args.dataset_dir)
    train_instances = instance_dict["train"]
    valid_instances = instance_dict["valid"]
    test_instances = instance_dict["test"]
    if args.max_train_samples > 0:
        train_instances = train_instances[: args.max_train_samples]
    if args.max_test_samples > 0:
        test_instances = test_instances[: args.max_test_samples]
    all_instances = train_instances + valid_instances + test_instances

    ckpt = torch.load(args.checkpoint_path, map_location="cpu", weights_only=False)
    var_transform_mode = ckpt.get("var_transform_mode", args.var_transform_mode)
    wm_feature_scale = ckpt.get(
        "wm_feature_scale", 0.7 if args.lang == "java" else 1.0
    )
    if "vocab" in ckpt:
        vocab: CodeVocab = ckpt["vocab"]
    else:
        logger.warning(
            "Checkpoint does not contain vocab; rebuilding vocab from the training split. "
            "For exact reproducibility, prefer checkpoints saved after vocab persistence was added."
        )
        vocab = dataset_processor.build_vocab(train_instances)
        expected_vocab_size = ckpt["model"]["embedding.weight"].shape[0]
        if len(vocab) != expected_vocab_size:
            raise ValueError(
                "Rebuilt vocab size does not match checkpoint embedding size: "
                f"rebuilt={len(vocab)}, checkpoint={expected_vocab_size}. "
                "Please re-run training so the checkpoint saves its vocab."
            )

    train_dataset = dataset_processor.build_dataset(train_instances, vocab)
    test_dataset = dataset_processor.build_dataset(test_instances, vocab)

    train_loader = DataLoader(
        train_dataset,
        batch_size=args.batch_size,
        shuffle=True,
        collate_fn=DynamicWMCollator(args.n_bits),
    )
    test_loader = DataLoader(
        test_dataset,
        batch_size=args.batch_size,
        shuffle=False,
        collate_fn=DynamicWMCollator(args.n_bits),
    )

    embedding_dim = 768
    feature_dim = 768
    if args.model_arch == "gru":
        encoder = GRUEncoder(
            vocab_size=len(vocab),
            hidden_size=feature_dim,
            embedding_size=embedding_dim,
        )
        if args.shared_encoder:
            extract_encoder = None
        else:
            extract_encoder = ExtractGRUEncoder(
                vocab_size=len(vocab),
                hidden_size=feature_dim,
                embedding_size=embedding_dim,
            )
    else:
        encoder = TransformerEncoderExtractor(
            vocab_size=len(vocab),
            embedding_size=embedding_dim,
            hidden_size=feature_dim,
        )
        if args.shared_encoder:
            extract_encoder = None
        else:
            extract_encoder = TransformerEncoderExtractor(
                vocab_size=len(vocab),
                embedding_size=embedding_dim,
                hidden_size=feature_dim,
            )

    transform_manager = build_transform_manager(
        args.lang, args.dataset, all_instances
    )
    transform_manager.register_vocab(vocab)
    transform_capacity = transform_manager.get_transform_capacity()

    if var_transform_mode == "replace":
        vmask = vocab.get_valid_identifier_mask()
    else:
        vmask = vocab.get_valid_highfreq_mask(32 * 2**args.n_bits)

    selector = TransformSelector(
        vocab_size=len(vocab),
        transform_capacity=transform_capacity,
        input_dim=feature_dim,
        vocab_mask=vmask,
        random_mask_prob=args.varmask_prob,
    )
    wm_encoder = WMLinearEncoder(args.n_bits, embedding_dim=feature_dim)
    decoder_state = ckpt.get("wm_decoder", {})
    use_message_head = ckpt.get(
        "wm_decoder_use_message_head",
        any(k.startswith("msg_head.") for k in decoder_state),
    )
    cw_bits = ckpt.get(
        "wm_decoder_cw_bits",
        (
            decoder_state["cw_head.weight"].shape[0]
            if "cw_head.weight" in decoder_state
            else args.n_bits
        ),
    )
    if use_message_head:
        wm_decoder = MultiTaskWMDecoder(
            input_dim=feature_dim,
            hidden_dim=feature_dim,
            n_bits=args.n_bits,
            cw_bits=cw_bits,
        )
    else:
        wm_decoder = MLP2(output_dim=args.n_bits, bn=False, input_dim=feature_dim)

    encoder.load_state_dict(ckpt["model"])
    wm_encoder.load_state_dict(ckpt["wm_encoder"])
    wm_decoder.load_state_dict(ckpt["wm_decoder"], strict=not use_message_head)
    selector.load_state_dict(ckpt["selector"])
    if extract_encoder is not None and ckpt.get("extract_encoder") is not None:
        extract_encoder.load_state_dict(ckpt["extract_encoder"])

    encoder.to(device)
    if extract_encoder is not None:
        extract_encoder.to(device)
    selector.to(device)
    wm_encoder.to(device)
    wm_decoder.to(device)

    random_mask = not args.var_nomask

    logger.info("Collecting detector training features")
    train_scores, train_labels = collect_features(
        train_loader,
        encoder,
        extract_encoder,
        selector,
        wm_encoder,
        wm_decoder,
        transform_manager,
        device,
        random_mask,
        var_transform_mode,
        wm_feature_scale,
        select_policy=args.select_policy,
        select_topk_var=args.select_topk_var,
        select_topk_style=args.select_topk_style,
        select_cw_margin=args.select_cw_margin,
        select_stealth_lambda=args.select_stealth_lambda,
    )

    detector = FeatureDiscriminator(feature_dim, args.detector_hidden_dim).to(device)
    optim_d = torch.optim.Adam(detector.parameters(), lr=args.detector_lr)
    loss_fn = nn.BCEWithLogitsLoss()

    logger.info("Training detector")
    detector.train()
    train_scores = train_scores.to(device)
    train_labels = train_labels.to(device)
    for epoch in range(args.detector_epochs):
        perm = torch.randperm(train_scores.size(0), device=device)
        train_scores = train_scores[perm]
        train_labels = train_labels[perm]
        total_loss = 0.0
        for i in range(0, train_scores.size(0), args.batch_size):
            batch_scores = train_scores[i : i + args.batch_size]
            batch_labels = train_labels[i : i + args.batch_size]
            optim_d.zero_grad()
            logits = detector(batch_scores)
            loss = loss_fn(logits, batch_labels)
            loss.backward()
            optim_d.step()
            total_loss += loss.item()
        logger.info(f"epoch {epoch:02d} | loss {total_loss:.4f}")

    logger.info("Evaluating detector")
    detector.eval()
    test_scores, test_labels = collect_features(
        test_loader,
        encoder,
        extract_encoder,
        selector,
        wm_encoder,
        wm_decoder,
        transform_manager,
        device,
        random_mask,
        var_transform_mode,
        wm_feature_scale,
        select_policy=args.select_policy,
        select_topk_var=args.select_topk_var,
        select_topk_style=args.select_topk_style,
        select_cw_margin=args.select_cw_margin,
        select_stealth_lambda=args.select_stealth_lambda,
    )
    test_scores = test_scores.to(device)
    test_labels = test_labels.to(device)
    with torch.no_grad():
        logits = detector(test_scores)
        probs = torch.sigmoid(logits).squeeze(1)
        preds = (probs > 0.5).float()
    acc = (preds == test_labels.squeeze(1)).float().mean().item()
    f1 = compute_f1(preds.cpu(), test_labels.squeeze(1).cpu())
    auc = compute_auc(probs.cpu(), test_labels.squeeze(1).cpu())

    logger.info(f"Detect Accuracy: {acc:.4f}")
    logger.info(f"Detect F1: {f1:.4f}")
    logger.info(f"Detect AUC: {auc:.4f}")

    if args.write_output:
        os.makedirs("./results", exist_ok=True)
        if args.output_path:
            out_path = args.output_path
            out_dir = os.path.dirname(out_path)
            if out_dir:
                os.makedirs(out_dir, exist_ok=True)
        else:
            out_path = (
                f"./results/detector_eval_{args.dataset}_{args.model_arch}.json"
            )
        with open(out_path, "w") as fo:
            json.dump(
                {
                    "accuracy": acc,
                    "f1": f1,
                    "auc": auc,
                },
                fo,
                indent=2,
            )
        logger.info(f"Wrote detector metrics to {out_path}")


if __name__ == "__main__":
    main()