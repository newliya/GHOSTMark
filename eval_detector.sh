#!/usr/bin/env bash
set -euo pipefail

JSONL_PATH="${JSONL_PATH:-./results/java_bi_stealth_v4_42_csn_java_test.jsonl}"
CODEBERT_PATH="${CODEBERT_PATH:-/mnt/d/lfw/isat4090-Src-ALERT-RNNs/models/codebert}"
SEED="${SEED:-42}"
BATCH_SIZE="${BATCH_SIZE:-64}"
MAX_LENGTH="${MAX_LENGTH:-256}"
DEVICE="${DEVICE:-cuda}"
PYTHON_BIN="${PYTHON_BIN:-python}"

if [[ ! -f "${JSONL_PATH}" ]]; then
  echo "[ERROR] GhostMark JSONL file not found: ${JSONL_PATH}" >&2
  echo "[HINT] Put the CSN-Java GhostMark file at that path, or run with JSONL_PATH=/path/to/file bash eval_detector.sh" >&2
  exit 1
fi

ls "${JSONL_PATH}"

echo "========== GhostMark + TF-IDF+LR =========="
"${PYTHON_BIN}" eval_ghostmark_detector.py \
  --jsonl "${JSONL_PATH}" \
  --method GhostMark \
  --dataset CSN-Java \
  --detector tfidf \
  --seed "${SEED}"

echo "========== GhostMark + CodeBERT+LR =========="
"${PYTHON_BIN}" eval_ghostmark_detector.py \
  --jsonl "${JSONL_PATH}" \
  --method GhostMark \
  --dataset CSN-Java \
  --detector codebert \
  --codebert_path "${CODEBERT_PATH}" \
  --batch_size "${BATCH_SIZE}" \
  --max_length "${MAX_LENGTH}" \
  --device "${DEVICE}" \
  --seed "${SEED}"