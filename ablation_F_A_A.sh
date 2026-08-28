#!/usr/bin/env bash
set -euo pipefail

# Evaluate detector F1 / AUC / Acc for the current mixed ablation queue.
# Java wo_adv/wo_align use the completed 25-epoch checkpoints; all jobs queued
# from Java wo_diversity onward use the new 23-epoch checkpoints.
# Run from repo root after training with: bash ablation_F_A_A.sh

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
REPO_ROOT="${SCRIPT_DIR}"
ABLATION_ROOT="${ABLATION_ROOT:-${REPO_ROOT}/ablation_experiments}"
CKPT_ROOT="${CKPT_ROOT:-${ABLATION_ROOT}/ckpts}"
RESULT_ROOT="${RESULT_ROOT:-${ABLATION_ROOT}/F_A_A_results}"
PYTHON_BIN="${PYTHON_BIN:-python}"
TOTAL_EPOCHS="${TOTAL_EPOCHS:-23}"
JAVA_COMPLETED_EPOCHS="${JAVA_COMPLETED_EPOCHS:-25}"
SUMMARY_CSV="${RESULT_ROOT}/summary_F_A_A.csv"

append_summary() {
  local json_path="$1"
  local lang_tag="$2"
  local exp_name="$3"
  local ckpt="$4"

  "${PYTHON_BIN}" - "${json_path}" "${lang_tag}" "${exp_name}" "${ckpt}" "${SUMMARY_CSV}" <<'PY'
import csv
import json
import os
import sys

json_path, lang_tag, exp_name, ckpt, summary_csv = sys.argv[1:]
with open(json_path, "r", encoding="utf-8") as f:
    metrics = json.load(f)

os.makedirs(os.path.dirname(summary_csv), exist_ok=True)
write_header = not os.path.exists(summary_csv)
with open(summary_csv, "a", newline="", encoding="utf-8") as f:
    writer = csv.DictWriter(
        f,
        fieldnames=["lang", "experiment", "accuracy", "f1", "auc", "checkpoint", "json"],
    )
    if write_header:
        writer.writeheader()
    writer.writerow(
        {
            "lang": lang_tag,
            "experiment": exp_name,
            "accuracy": metrics.get("accuracy", ""),
            "f1": metrics.get("f1", ""),
            "auc": metrics.get("auc", ""),
            "checkpoint": ckpt,
            "json": json_path,
        }
    )
PY
}

run_one() {
  local LANG_TAG="$1"   # java | js
  local EXP_NAME="$2"   # wo_adv | wo_align | wo_diversity | single_stage | full
  local CKPT="$3"

  local LANG DATASET DATASET_DIR VARMASK TOPK_VAR TOPK_STYLE

  if [[ "${LANG_TAG}" == "java" ]]; then
    LANG="java"
    DATASET="csn_java"
    DATASET_DIR="${JAVA_DATASET_DIR:-${REPO_ROOT}/datasets/csn_java}"
    VARMASK=0.5
    TOPK_VAR=8
    TOPK_STYLE=4
  elif [[ "${LANG_TAG}" == "js" ]]; then
    LANG="javascript"
    DATASET="csn_js"
    DATASET_DIR="${JS_DATASET_DIR:-${REPO_ROOT}/datasets/csn_js}"
    VARMASK=0.45
    TOPK_VAR=12
    TOPK_STYLE=6
  else
    echo "[ERROR] LANG_TAG must be java or js" >&2
    exit 1
  fi

  test -f "${CKPT}" || { echo "[ERROR] checkpoint not found: ${CKPT}" >&2; exit 1; }
  mkdir -p "${RESULT_ROOT}/${LANG_TAG}" "${RESULT_ROOT}/logs/${LANG_TAG}"

  local OUT_JSON="${RESULT_ROOT}/${LANG_TAG}/detector_${EXP_NAME}.json"
  local LOG_FILE="${RESULT_ROOT}/logs/${LANG_TAG}/${EXP_NAME}_eval_detector.log"

  echo "[Eval Detector F/A/A] ${LANG_TAG} | ${EXP_NAME}"
  echo "[INFO] checkpoint: ${CKPT}"
  echo "[INFO] output json: ${OUT_JSON}"

  "${PYTHON_BIN}" "${REPO_ROOT}/eval_detector.py" \
    --lang "${LANG}" \
    --dataset "${DATASET}" \
    --dataset_dir "${DATASET_DIR}" \
    --n_bits 4 \
    --checkpoint_path "${CKPT}" \
    --seed 42 \
    --model_arch=transformer \
    --shared_encoder \
    --varmask_prob="${VARMASK}" \
    --batch_size=72 \
    --detector_hidden_dim=256 \
    --detector_lr=1e-4 \
    --detector_epochs="${DETECTOR_EPOCHS:-15}" \
    --select_policy pareto_safe \
    --select_topk_var "${TOPK_VAR}" \
    --select_topk_style "${TOPK_STYLE}" \
    --select_cw_margin 0.10 \
    --write_output \
    --output_path "${OUT_JSON}" \
    2>&1 | tee "${LOG_FILE}"

  append_summary "${OUT_JSON}" "${LANG_TAG}" "${EXP_NAME}" "${CKPT}"
  echo "[DONE] ${LANG_TAG} | ${EXP_NAME} -> ${OUT_JSON}"
}

run_suite_for_lang() {
  local lang_tag="$1"
  local dataset suffix
  if [[ "${lang_tag}" == "java" ]]; then
    dataset="csn_java"
  elif [[ "${lang_tag}" == "js" ]]; then
    dataset="csn_js"
  else
    echo "[ERROR] lang must be java or js" >&2
    exit 1
  fi

  if [[ "${INCLUDE_FULL:-0}" == "1" ]]; then
    if [[ "${lang_tag}" == "java" ]]; then
      run_one java full "${REPO_ROOT}/ckpts/java_bi_stealth_v4_42_csn_java/models_best.pt"
    else
      run_one js full "${REPO_ROOT}/ckpts/js_bi_stealth-v4_42_csn_js/models_best.pt"
    fi
  fi

  local completed_epochs="${TOTAL_EPOCHS}"
  if [[ "${lang_tag}" == "java" ]]; then
    completed_epochs="${JAVA_COMPLETED_EPOCHS}"
  fi

  run_one "${lang_tag}" wo_adv "${CKPT_ROOT}/${lang_tag}_ab_wo_adv_${completed_epochs}_42_${dataset}/models_best.pt"
  run_one "${lang_tag}" wo_align "${CKPT_ROOT}/${lang_tag}_ab_wo_align_strict_${completed_epochs}_42_${dataset}/models_best.pt"
  run_one "${lang_tag}" wo_diversity "${CKPT_ROOT}/${lang_tag}_ab_wo_diversity_${TOTAL_EPOCHS}_42_${dataset}/models_best.pt"
  run_one "${lang_tag}" single_stage "${CKPT_ROOT}/${lang_tag}_ab_single_stage_${TOTAL_EPOCHS}_42_${dataset}/models_best.pt"
}

mkdir -p "${RESULT_ROOT}"
rm -f "${SUMMARY_CSV}"

if [[ "$#" -eq 0 ]]; then
  run_suite_for_lang java
  run_suite_for_lang js
elif [[ "$#" -eq 1 ]]; then
  run_suite_for_lang "$1"
elif [[ "$#" -eq 3 ]]; then
  run_one "$1" "$2" "$3"
else
  echo "Usage:" >&2
  echo "  bash ablation_F_A_A.sh" >&2
  echo "  bash ablation_F_A_A.sh <java|js>" >&2
  echo "  bash ablation_F_A_A.sh <java|js> <experiment_name> <checkpoint_path>" >&2
  exit 1
fi

echo "[SUMMARY] ${SUMMARY_CSV}"