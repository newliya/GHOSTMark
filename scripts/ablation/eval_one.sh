#!/usr/bin/env bash
set -euo pipefail

run_one() {
  local LANG_TAG="$1"   # java 或 js
  local EXP_NAME="$2"   # full / stage1_only / wo_adv ...
  local CKPT="$3"       # checkpoint path

  local LANG
  local DATASET
  local DATASET_DIR
  local VARMASK
  local TOPK_VAR
  local TOPK_STYLE
  local STEALTH_LAMBDA
  local OUT_DIR
  local LOG_DIR

  if [[ "${LANG_TAG}" == "java" ]]; then
    LANG="java"
    DATASET="csn_java"
    DATASET_DIR="./datasets/compression/csn-java"
    VARMASK=0.5
    TOPK_VAR=8
    TOPK_STYLE=4
    STEALTH_LAMBDA=1.2
    OUT_DIR="./results/ablation/java"
    LOG_DIR="./logs/ablation/java"
  elif [[ "${LANG_TAG}" == "js" ]]; then
    LANG="javascript"
    DATASET="csn_js"
    DATASET_DIR="./datasets/compression/CSN-js"
    VARMASK=0.35
    TOPK_VAR=12
    TOPK_STYLE=6
    STEALTH_LAMBDA=1.4
    OUT_DIR="./results/ablation/js"
    LOG_DIR="./logs/ablation/js"
  else
    echo "[ERROR] LANG_TAG must be java or js"
    exit 1
  fi

  mkdir -p "${OUT_DIR}" "${LOG_DIR}"

  test -f "${CKPT}" || { echo "[ERROR] checkpoint not found: ${CKPT}"; exit 1; }

  echo "[Eval Main] ${LANG_TAG} | ${EXP_NAME}"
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
    --write_output \
    2>&1 | tee "${LOG_DIR}/${EXP_NAME}_eval_main.log"

  echo "[Eval Detector] ${LANG_TAG} | ${EXP_NAME}"
  python eval_detector.py \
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
    --detector_epochs=15 \
    --select_policy pareto_safe \
    --select_topk_var "${TOPK_VAR}" \
    --select_topk_style "${TOPK_STYLE}" \
    --select_cw_margin 0.10 \
    --write_output \
    --output_path "${OUT_DIR}/detector_${EXP_NAME}.json" \
    2>&1 | tee "${LOG_DIR}/${EXP_NAME}_eval_detector.log"

  echo "[DONE] ${LANG_TAG} | ${EXP_NAME}"
}

run_default_suite() {
  echo "[INFO] No arguments supplied; running the default ablation evaluation suite."
  echo "[INFO] Default suite skips Full because it is assumed to have been evaluated already."
  echo "[INFO] To include Full as well, run: EVAL_INCLUDE_FULL=1 bash ./scripts/ablation/eval_one.sh"

  if [[ "${EVAL_INCLUDE_FULL:-0}" == "1" ]]; then
    run_one java full ./ckpts/java_bi_stealth_v4_42_csn_java/models_best.pt
    run_one js full ./ckpts/js_bi_stealth-v4_42_csn_js/models_best.pt
  fi

  run_one java stage1_only ./ckpts/java_msg_restore-v4_42_csn_java/models_best.pt
  run_one js stage1_only ./ckpts/js_msg_restore-v4_42_csn_js/models_best.pt

  run_one java wo_adv ./ckpts/java_ab_wo_adv_v1_42_csn_java/models_best.pt
  run_one java wo_align ./ckpts/java_ab_wo_align_v1_42_csn_java/models_best.pt
  run_one java wo_robust ./ckpts/java_ab_wo_robust_v1_42_csn_java/models_best.pt
  run_one java wo_diversity ./ckpts/java_ab_wo_diversity_v1_42_csn_java/models_best.pt

  run_one js wo_adv ./ckpts/js_ab_wo_adv_v1_42_csn_js/models_best.pt
  run_one js wo_align ./ckpts/js_ab_wo_align_v1_42_csn_js/models_best.pt
  run_one js wo_robust ./ckpts/js_ab_wo_robust_v1_42_csn_js/models_best.pt
  run_one js wo_diversity ./ckpts/js_ab_wo_diversity_v1_42_csn_js/models_best.pt
}

if [[ "$#" -eq 0 ]]; then
  run_default_suite
elif [[ "$#" -eq 3 ]]; then
  run_one "$1" "$2" "$3"
else
  echo "Usage:"
  echo "  bash ./scripts/ablation/eval_one.sh"
  echo "  bash ./scripts/ablation/eval_one.sh <java|js> <exp_name> <checkpoint_path>"
  exit 1
fi