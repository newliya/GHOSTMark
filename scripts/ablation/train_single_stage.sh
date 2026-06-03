#!/usr/bin/env bash
set -euo pipefail

run_one() {
  local LANG_TAG="$1"

  local SEED=42
  local N_BITS=4
  local DATASET_DIR
  local DATASET_NAME
  local LANG
  local PREFIX
  local VARMASK
  local MSG_WEIGHT
  local CW_LAMBDA
  local CW_ALIGN
  local ADV_LAMBDA
  local ADV_STEPS
  local UNDETECT
  local CORAL
  local SIM
  local SPARSE
  local ROB
  local STYLE_BAL
  local VAR_BAL
  local ENTROPY_VALUES
  local ENTROPY_STARTS
  local WM_STRENGTH_ARG

  if [[ "${LANG_TAG}" == "java" ]]; then
    DATASET_DIR="./datasets/compression/csn-java"
    DATASET_NAME="csn_java"
    LANG="java"

    export BIST_VAR_KEY_SALT="${BIST_VAR_KEY_SALT:-csn-java-bi-stealth-v3}"
    export BIST_VAR_CAND_MODE="${BIST_VAR_CAND_MODE:-soft_prior}"
    export BIST_VAR_PRIOR_BETA="${BIST_VAR_PRIOR_BETA:-0.80}"
    export BIST_VAR_KEEP_RATIO_JAVA="${BIST_VAR_KEEP_RATIO_JAVA:-0.62}"
    export BIST_VAR_KEEP_RATIO_JS="${BIST_VAR_KEEP_RATIO_JS:-0.60}"
    export BIST_ENABLE_RNNS="${BIST_ENABLE_RNNS:-0}"

    PREFIX="java_ab_single_stage_v1"
    VARMASK=0.5
    MSG_WEIGHT=5.0
    CW_LAMBDA=0.25
    CW_ALIGN=0.6
    ADV_LAMBDA=0.18
    ADV_STEPS=3
    UNDETECT=0.003
    CORAL=0.03
    SIM=0.06
    SPARSE=0.003
    ROB=0.30
    STYLE_BAL=0.0015
    VAR_BAL=0.0010
    ENTROPY_VALUES="0,0.0003,0.0008"
    ENTROPY_STARTS="0,3,8"
    WM_STRENGTH_ARG="--wm_strength_java=0.95"

  elif [[ "${LANG_TAG}" == "js" ]]; then
    DATASET_DIR="./datasets/compression/CSN-js"
    DATASET_NAME="csn_js"
    LANG="javascript"

    export BIST_VAR_KEY_SALT="${BIST_VAR_KEY_SALT:-CSN-js-bi-stealth-v1}"
    export BIST_VAR_CAND_MODE="${BIST_VAR_CAND_MODE:-soft_prior}"
    export BIST_VAR_PRIOR_BETA="${BIST_VAR_PRIOR_BETA:-0.75}"
    export BIST_VAR_KEEP_RATIO_JAVA="${BIST_VAR_KEEP_RATIO_JAVA:-0.50}"
    export BIST_VAR_KEEP_RATIO_JS="${BIST_VAR_KEEP_RATIO_JS:-0.72}"
    export BIST_ENABLE_RNNS="${BIST_ENABLE_RNNS:-0}"

    PREFIX="js_ab_single_stage_v1"
    VARMASK=0.45
    MSG_WEIGHT=4.0
    CW_LAMBDA=0.20
    CW_ALIGN=0.45
    ADV_LAMBDA=0.12
    ADV_STEPS=2
    UNDETECT=0.01
    CORAL=0.03
    SIM=0.06
    SPARSE=0.005
    ROB=0.25
    STYLE_BAL=0.003
    VAR_BAL=0.0015
    ENTROPY_VALUES="0,0.0002,0.0006"
    ENTROPY_STARTS="0,3,8"
    WM_STRENGTH_ARG="--wm_strength_js=0.95"

  else
    echo "[ERROR] LANG_TAG must be java or js"
    exit 1
  fi

  echo "[Train Single Stage] ${LANG_TAG}"
  echo "Prefix: ${PREFIX}"

  python train_main.py \
    --lang="${LANG}" \
    --dataset="${DATASET_NAME}" \
    --dataset_dir="${DATASET_DIR}" \
    --n_bits="${N_BITS}" \
    --epochs=35 \
    --log_prefix="${PREFIX}" \
    --batch_size=72 \
    --model_arch=transformer \
    --shared_encoder \
    --scheduler \
    --seed="${SEED}" \
    --varmask_prob="${VARMASK}" \
    --use_message_head \
    --message_loss_weight="${MSG_WEIGHT}" \
    --message_focal_gamma=1.0 \
    --cw_n_bits=8 \
    --cw_lambda="${CW_LAMBDA}" \
    --cw_align_lambda="${CW_ALIGN}" \
    --adv_lambda="${ADV_LAMBDA}" \
    --adv_steps="${ADV_STEPS}" \
    --undetect_lambda="${UNDETECT}" \
    --coral_lambda="${CORAL}" \
    --sim_lambda="${SIM}" \
    --sparse_lambda="${SPARSE}" \
    --rob_lambda="${ROB}" \
    --style_balance_lambda="${STYLE_BAL}" \
    --var_balance_lambda="${VAR_BAL}" \
    --selector_entropy_ramp_values "${ENTROPY_VALUES}" \
    --selector_entropy_ramp_starts "${ENTROPY_STARTS}" \
    --choice_balance_all_langs \
    --stealth_gate_msg_loss=0.25 \
    --stealth_gate_sharpness=12.0 \
    --wv 0.65 \
    --wt 0.35 \
    ${WM_STRENGTH_ARG}

  echo "[DONE] checkpoint:"
  echo "./ckpts/${PREFIX}_${SEED}_${DATASET_NAME}/models_best.pt"
}

run_default_suite() {
  echo "[INFO] No arguments supplied; running Java and JS single-stage ablations sequentially."
  mkdir -p ./logs/ablation/java ./logs/ablation/js

  local lang
  for lang in java js; do
    echo "[QUEUE] ${lang} | single_stage"
    bash "$0" "${lang}" 2>&1 | tee "./logs/ablation/${lang}/single_stage_train.log"
  done

  echo "[DONE] all single-stage training jobs finished."
}

if [[ "$#" -eq 0 ]]; then
  run_default_suite
elif [[ "$#" -eq 1 ]]; then
  run_one "$1"
else
  echo "Usage:"
  echo "  bash ./scripts/ablation/train_single_stage.sh"
  echo "  bash ./scripts/ablation/train_single_stage.sh <java|js>"
  exit 1
fi