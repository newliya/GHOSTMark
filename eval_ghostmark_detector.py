#!/usr/bin/env python3
# -*- coding: utf-8 -*-

import argparse
import json
import os
import re
import random
from typing import List, Tuple

import numpy as np

from sklearn.model_selection import train_test_split
from sklearn.metrics import accuracy_score, f1_score, roc_auc_score
from sklearn.feature_extraction.text import TfidfVectorizer
from sklearn.linear_model import LogisticRegression
from sklearn.pipeline import make_pipeline
from sklearn.preprocessing import StandardScaler


TOKEN_RE = re.compile(
    r"""
    "(?:\\.|[^"\\])*"              |
    '(?:\\.|[^'\\])*'              |
    `(?:\\.|[^`\\])*`              |
    [A-Za-z_$][A-Za-z0-9_$]*       |
    \d+\.\d+|\d+                   |
    ===|!==|==|!=|<=|>=|\+\+|--    |
    &&|\|\||=>                     |
    [+\-*/%=&|!<>?:;.,()[\]{}]
    """,
    re.VERBOSE,
)


def set_seed(seed: int):
    random.seed(seed)
    np.random.seed(seed)


def normalize_code(code: str) -> str:
    """
    将代码统一转成 token 序列，减少空格、换行、缩进造成的影响。
    """
    tokens = TOKEN_RE.findall(code or "")
    return " ".join(tokens)


def load_pairs(jsonl_path: str) -> List[Tuple[str, str]]:
    """
    每一行是一对：
    original_string：原始代码
    after_watermark：水印代码
    """
    pairs = []

    with open(jsonl_path, "r", encoding="utf-8") as f:
        for line in f:
            if not line.strip():
                continue

            obj = json.loads(line)

            original = obj.get("original_string") or obj.get("code")
            watermarked = obj.get("after_watermark")

            if not original or not watermarked:
                continue

            pairs.append((normalize_code(original), normalize_code(watermarked)))

    return pairs


def build_xy_from_pair_indices(pairs, pair_indices):
    """
    严格版关键点：
    按函数对划分后，再把每一对展开成两个样本。
    这样同一个函数的 original 和 watermarked 不会分别落入 train/test。
    """
    texts = []
    labels = []

    for idx in pair_indices:
        original, watermarked = pairs[int(idx)]

        texts.append(original)
        labels.append(0)

        texts.append(watermarked)
        labels.append(1)

    return texts, np.array(labels, dtype=np.int64)


def calc_metrics(y_true, prob):
    pred = (prob >= 0.5).astype(np.int64)

    acc = accuracy_score(y_true, pred) * 100
    f1 = f1_score(y_true, pred, zero_division=0) * 100
    auc = roc_auc_score(y_true, prob) * 100

    return {
        "acc": acc,
        "f1": f1,
        "auc": auc,
    }


def run_tfidf_lr(pairs, train_pair_idx, test_pair_idx):
    x_train, y_train = build_xy_from_pair_indices(pairs, train_pair_idx)
    x_test, y_test = build_xy_from_pair_indices(pairs, test_pair_idx)

    clf = make_pipeline(
        TfidfVectorizer(
            tokenizer=str.split,
            token_pattern=None,
            lowercase=False,
            ngram_range=(1, 3),
            min_df=2,
            max_features=50000,
        ),
        LogisticRegression(
            max_iter=2000,
            class_weight="balanced",
            n_jobs=-1,
        ),
    )

    clf.fit(x_train, y_train)

    prob = clf.predict_proba(x_test)[:, 1]

    return calc_metrics(y_test, prob)


def flatten_pairs(pairs):
    texts = []
    labels = []

    for original, watermarked in pairs:
        texts.append(original)
        labels.append(0)

        texts.append(watermarked)
        labels.append(1)

    return texts, np.array(labels, dtype=np.int64)


def pair_indices_to_rows(pair_indices):
    """
    第 i 对样本在展平后的行号是：
    original: 2*i
    watermarked: 2*i + 1
    """
    rows = []

    for idx in pair_indices:
        idx = int(idx)
        rows.append(2 * idx)
        rows.append(2 * idx + 1)

    return np.array(rows, dtype=np.int64)


def encode_codebert(texts, model_path, batch_size, max_length, device):
    import torch
    from transformers import AutoTokenizer, AutoModel

    if device == "cuda" and not torch.cuda.is_available():
        print("[WARN] CUDA 不可用，自动切换到 CPU")
        device = "cpu"

    print(f"[INFO] Loading CodeBERT from: {model_path}")

    tokenizer = AutoTokenizer.from_pretrained(model_path)
    model = AutoModel.from_pretrained(model_path)

    model.to(device)
    model.eval()

    all_vecs = []

    with torch.no_grad():
        for start in range(0, len(texts), batch_size):
            end = min(start + batch_size, len(texts))
            batch = texts[start:end]

            enc = tokenizer(
                batch,
                padding=True,
                truncation=True,
                max_length=max_length,
                return_tensors="pt",
            )

            enc = {k: v.to(device) for k, v in enc.items()}

            out = model(**enc).last_hidden_state
            mask = enc["attention_mask"].unsqueeze(-1)

            # mean pooling
            vec = (out * mask).sum(dim=1) / mask.sum(dim=1).clamp(min=1)

            all_vecs.append(vec.cpu().numpy())

            if start % (batch_size * 20) == 0:
                print(f"[INFO] Encoded {end}/{len(texts)}")

    return np.concatenate(all_vecs, axis=0)


def run_codebert_lr(pairs, train_pair_idx, test_pair_idx, model_path, batch_size, max_length, device):
    all_texts, all_labels = flatten_pairs(pairs)

    X_all = encode_codebert(
        all_texts,
        model_path=model_path,
        batch_size=batch_size,
        max_length=max_length,
        device=device,
    )

    train_rows = pair_indices_to_rows(train_pair_idx)
    test_rows = pair_indices_to_rows(test_pair_idx)

    X_train = X_all[train_rows]
    y_train = all_labels[train_rows]

    X_test = X_all[test_rows]
    y_test = all_labels[test_rows]

    clf = make_pipeline(
        StandardScaler(),
        LogisticRegression(
            max_iter=2000,
            class_weight="balanced",
            n_jobs=-1,
        ),
    )

    clf.fit(X_train, y_train)

    prob = clf.predict_proba(X_test)[:, 1]

    return calc_metrics(y_test, prob)


def main():
    parser = argparse.ArgumentParser()

    parser.add_argument("--jsonl", required=True)
    parser.add_argument("--method", required=True, help="例如 GhostMark 或 SrcMarker")
    parser.add_argument("--dataset", default="CSN-Java")
    parser.add_argument("--detector", choices=["tfidf", "codebert"], required=True)

    parser.add_argument("--seed", type=int, default=42)
    parser.add_argument("--test_size", type=float, default=0.3)

    parser.add_argument(
        "--codebert_path",
        default="/mnt/d/lfw/isat4090-Src-ALERT-RNNs/models/codebert"
    )
    parser.add_argument("--batch_size", type=int, default=64)
    parser.add_argument("--max_length", type=int, default=256)
    parser.add_argument("--device", default="cuda")

    parser.add_argument("--output", default=None)

    args = parser.parse_args()

    set_seed(args.seed)

    pairs = load_pairs(args.jsonl)

    if len(pairs) == 0:
        raise RuntimeError("没有读取到有效样本，请检查 jsonl 文件字段是否包含 original_string 和 after_watermark。")

    pair_indices = np.arange(len(pairs))

    train_pair_idx, test_pair_idx = train_test_split(
        pair_indices,
        test_size=args.test_size,
        random_state=args.seed,
        shuffle=True,
    )

    print("=" * 80)
    print(f"Dataset : {args.dataset}")
    print(f"Method  : {args.method}")
    print(f"File    : {args.jsonl}")
    print(f"Detector: {args.detector}")
    print(f"Pairs   : {len(pairs)}")
    print(f"Train pairs: {len(train_pair_idx)}")
    print(f"Test pairs : {len(test_pair_idx)}")
    print(f"Train samples: {len(train_pair_idx) * 2}")
    print(f"Test samples : {len(test_pair_idx) * 2}")
    print("=" * 80)

    if args.detector == "tfidf":
        result = run_tfidf_lr(pairs, train_pair_idx, test_pair_idx)
        detector_name = "TF-IDF+LR"
    else:
        result = run_codebert_lr(
            pairs,
            train_pair_idx,
            test_pair_idx,
            model_path=args.codebert_path,
            batch_size=args.batch_size,
            max_length=args.max_length,
            device=args.device,
        )
        detector_name = "CodeBERT+LR"

    print("\n========== Result ==========")
    print(f"Dataset : {args.dataset}")
    print(f"Method  : {args.method}")
    print(f"Detector: {detector_name}")
    print(f"Acc: {result['acc']:.2f}")
    print(f"F1 : {result['f1']:.2f}")
    print(f"AUC: {result['auc']:.2f}")

    if args.output:
        os.makedirs(os.path.dirname(args.output) or ".", exist_ok=True)

        save_obj = {
            "dataset": args.dataset,
            "method": args.method,
            "jsonl": args.jsonl,
            "detector": detector_name,
            "seed": args.seed,
            "test_size": args.test_size,
            "num_pairs": len(pairs),
            "train_pairs": len(train_pair_idx),
            "test_pairs": len(test_pair_idx),
            "result": result,
        }

        with open(args.output, "w", encoding="utf-8") as f:
            json.dump(save_obj, f, indent=2, ensure_ascii=False)

        print(f"\n[INFO] Saved to: {args.output}")


if __name__ == "__main__":
    main()