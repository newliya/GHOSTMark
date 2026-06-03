#!/usr/bin/env bash
set -euo pipefail

run_one() {
  local LANG_TAG="$1"   # java 或 js
  local EXP_NAME="$2"   # wo_robust / var_only / style_only 等
  local CKPT="$3"       # checkpoint path

  local LANG
  local DATASET
  local DATASET_DIR
  local TOPK_VAR
  local TOPK_STYLE
  local STEALTH_LAMBDA
  local LOG_DIR

  if [[ "${LANG_TAG}" == "java" ]]; then
    LANG="java"
    DATASET="csn_java"
    DATASET_DIR="./datasets/compression/csn-java"

    TOPK_VAR=8
    TOPK_STYLE=4
    STEALTH_LAMBDA=1.2

    LOG_DIR="./logs/ablation/java"
  elif [[ "${LANG_TAG}" == "js" ]]; then
    LANG="javascript"
    DATASET="csn_js"
    DATASET_DIR="./datasets/compression/CSN-js"

    TOPK_VAR=12
    TOPK_STYLE=6
    STEALTH_LAMBDA=1.4

    LOG_DIR="./logs/ablation/js"
  else
    echo "[ERROR] LANG_TAG must be java or js"
    exit 1
  fi

  mkdir -p "${LOG_DIR}"

  test -f "${CKPT}" || { echo "[ERROR] checkpoint not found: ${CKPT}"; exit 1; }

  echo "============================================================"
  echo "[Attack Eval] ${LANG_TAG} | ${EXP_NAME}"
  echo "Checkpoint: ${CKPT}"
  echo "============================================================"

  echo "[Variable Renaming Attacks] ${LANG_TAG} | ${EXP_NAME}"

  for P in 0.25 0.50 0.75 1.00; do
    echo "------------------------------------------------------------"
    echo "[Run] ${LANG_TAG} | ${EXP_NAME} | V@${P}"
    echo "------------------------------------------------------------"

    python eval_main.py \
      --checkpoint_path "${CKPT}" \
      --lang "${LANG}" \
      --dataset "${DATASET}" \
      --dataset_dir "${DATASET_DIR}" \
      --n_bits 4 \
      --model_arch=transformer \
      --shared_encoder \
      --select_policy pareto_safe \
      --select_topk_var "${TOPK_VAR}" \
      --select_topk_style "${TOPK_STYLE}" \
      --select_cw_margin 0.10 \
      --select_stealth_lambda "${STEALTH_LAMBDA}" \
      --var_adv \
      --var_adv_proportion "${P}" \
      --write_output \
      2>&1 | tee "${LOG_DIR}/${EXP_NAME}_vadv_${P}.log"
  done

  echo "[Style / Transformation Attacks] ${LANG_TAG} | ${EXP_NAME}"

  for T in 1 2 3; do
    echo "------------------------------------------------------------"
    echo "[Run] ${LANG_TAG} | ${EXP_NAME} | T@${T}"
    echo "------------------------------------------------------------"

    python eval_main.py \
      --checkpoint_path "${CKPT}" \
      --lang "${LANG}" \
      --dataset "${DATASET}" \
      --dataset_dir "${DATASET_DIR}" \
      --n_bits 4 \
      --model_arch=transformer \
      --shared_encoder \
      --select_policy pareto_safe \
      --select_topk_var "${TOPK_VAR}" \
      --select_topk_style "${TOPK_STYLE}" \
      --select_cw_margin 0.10 \
      --select_stealth_lambda "${STEALTH_LAMBDA}" \
      --trans_adv \
      --n_trans_adv "${T}" \
      --write_output \
      2>&1 | tee "${LOG_DIR}/${EXP_NAME}_tadv_${T}.log"
  done

  echo "============================================================"
  echo "[DONE] Attack Eval Finished: ${LANG_TAG} | ${EXP_NAME}"
  echo "============================================================"
}

run_default_suite() {
  echo "[INFO] No arguments supplied; running w/o Robust attack evaluations for Java and JS."
  run_one java wo_robust ./ckpts/java_ab_wo_robust_v1_42_csn_java/models_best.pt
  run_one js wo_robust ./ckpts/js_ab_wo_robust_v1_42_csn_js/models_best.pt
}

if [[ "$#" -eq 0 ]]; then
  run_default_suite
elif [[ "$#" -eq 3 ]]; then
  run_one "$1" "$2" "$3"
else
  echo "Usage:"
  echo "  bash ./scripts/ablation/attack_one.sh"
  echo "  bash ./scripts/ablation/attack_one.sh <java|js> <exp_name> <checkpoint_path>"
  exit 1
fi