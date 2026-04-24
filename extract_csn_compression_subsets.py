#!/usr/bin/env python3
"""随机抽取 CSN-java / CSN-js 的 train/valid/test 10% 子集。

输出目录：
- datasets/compression/CSN-java/{train,valid,test}.jsonl
- datasets/compression/CSN-js/{train,valid,test}.jsonl
"""

from __future__ import annotations

import argparse
import random
from pathlib import Path
from typing import Iterable

SPLITS = ("train", "valid", "test")


def read_lines(path: Path) -> list[str]:
    with path.open("r", encoding="utf-8") as f:
        return f.readlines()


def write_lines(path: Path, lines: Iterable[str]) -> None:
    path.parent.mkdir(parents=True, exist_ok=True)
    with path.open("w", encoding="utf-8") as f:
        for line in lines:
            f.write(line)


def count_split_lines(src_dir: Path) -> dict[str, int | None]:
    """返回各 split 的原始样本数；缺失文件返回 None。"""
    counts: dict[str, int | None] = {}
    for split in SPLITS:
        src = src_dir / f"{split}.jsonl"
        if not src.exists():
            counts[split] = None
            continue
        with src.open("r", encoding="utf-8") as f:
            counts[split] = sum(1 for _ in f)
    return counts


def sample_split(src: Path, dst: Path, ratio: float, seed: int) -> tuple[int, int]:
    rows = read_lines(src)
    total = len(rows)
    if total == 0:
        picked: list[str] = []
    else:
        # 随机无放回抽样
        n = max(1, int(total * ratio))
        rng = random.Random(seed)
        indices = rng.sample(range(total), n)
        picked = [rows[i] for i in indices]

    write_lines(dst, picked)
    return total, len(picked)


def print_raw_counts(dataset_name: str, counts: dict[str, int | None]) -> None:
    print(f"\n[{dataset_name}] 原始数据量统计")
    for split in SPLITS:
        c = counts[split]
        if c is None:
            print(f"  - {split}: missing")
        else:
            print(f"  - {split}: {c}")


def run_job(dataset_name: str, src_dir: Path, dst_dir: Path, ratio: float, seed: int) -> None:
    print(f"\n[{dataset_name}] source={src_dir} -> target={dst_dir}")

    raw_counts = count_split_lines(src_dir)
    print_raw_counts(dataset_name, raw_counts)

    missing = []
    for i, split in enumerate(SPLITS):
        src = src_dir / f"{split}.jsonl"
        dst = dst_dir / f"{split}.jsonl"
        if not src.exists():
            missing.append(src)
            continue

        total, sampled = sample_split(src, dst, ratio, seed + i)
        print(f"  - 抽样 {split}: {sampled}/{total} written to {dst}")

    if missing:
        print("  ! missing files:")
        for p in missing:
            print(f"    - {p}")


def main() -> None:
    parser = argparse.ArgumentParser(description="抽取 CSN-java / CSN-js 的压缩子集")
    parser.add_argument("--ratio", type=float, default=0.1, help="抽样比例，默认 0.1")
    parser.add_argument("--seed", type=int, default=42, help="随机种子，默认 42")
    parser.add_argument(
        "--datasets-root",
        type=Path,
        default=Path("datasets"),
        help="数据集根目录，默认 datasets",
    )
    args = parser.parse_args()

    if not (0 < args.ratio <= 1):
        raise ValueError("--ratio 必须在 (0, 1] 区间")

    datasets_root: Path = args.datasets_root
    compression_root = datasets_root / "compression"

    jobs = [
        ("CSN-java", datasets_root / "csn_java", compression_root / "CSN-java"),
        ("CSN-js", datasets_root / "csn_js", compression_root / "CSN-js"),
    ]

    for name, src_dir, dst_dir in jobs:
        run_job(name, src_dir, dst_dir, args.ratio, args.seed)


if __name__ == "__main__":
    main()