#!/usr/bin/env bash
set -euo pipefail

run_one() {
  local LANG_TAG="$1"   # java 或 js
  local CHANNEL="$2"    # var_only 或 style_only

  local SEED=42
  local N_BITS=4
  local -a CHANNEL_ARGS

  if [[ "${CHANNEL}" == "var_only" ]]; then
    CHANNEL_ARGS=(--var_only --wv 1.0 --wt 0.0)
  elif [[ "${CHANNEL}" == "style_only" ]]; then
    CHANNEL_ARGS=(--style_only --wv 0.0 --wt 1.0)
  else
    echo "[ERROR] CHANNEL must be var_only or style_only"
    exit 1
  fi

  local DATASET_DIR
  local DATASET_NAME
  local LANG
  local STAGE1_PREFIX
  local STAGE2_PREFIX
  local STAGE1_VARMASK
  local STAGE2_VARMASK
  local MSG_WEIGHT
  local STAGE1_CW_LAMBDA
  local STAGE1_CW_ALIGN
  local STAGE2_CW_LAMBDA
  local STAGE2_CW_ALIGN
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
  local STAGE1_WM
  local STAGE2_WM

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

    STAGE1_PREFIX="java_ab_${CHANNEL}_stage1_v1"
    STAGE2_PREFIX="java_ab_${CHANNEL}_v1"

    STAGE1_VARMASK=0.5
    STAGE2_VARMASK=0.5
    MSG_WEIGHT=5.0
    STAGE1_CW_LAMBDA=0.30
    STAGE1_CW_ALIGN=0.30
    STAGE2_CW_LAMBDA=0.25
    STAGE2_CW_ALIGN=0.6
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
    STAGE1_WM="--wm_strength_java=1.0"
    STAGE2_WM="--wm_strength_java=0.95"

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

    STAGE1_PREFIX="js_ab_${CHANNEL}_stage1_v1"
    STAGE2_PREFIX="js_ab_${CHANNEL}_v1"

    STAGE1_VARMASK=0.35
    STAGE2_VARMASK=0.45
    MSG_WEIGHT=4.0
    STAGE1_CW_LAMBDA=0.25
    STAGE1_CW_ALIGN=0.30
    STAGE2_CW_LAMBDA=0.20
    STAGE2_CW_ALIGN=0.45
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
    STAGE1_WM="--wm_strength_js=1.0"
    STAGE2_WM="--wm_strength_js=0.95"

  else
    echo "[ERROR] LANG_TAG must be java or js"
    exit 1
  fi

  echo "[Stage 1] ${LANG_TAG} | ${CHANNEL}"

  python train_main.py \
    --lang="${LANG}" \
    --dataset="${DATASET_NAME}" \
    --dataset_dir="${DATASET_DIR}" \
    --n_bits="${N_BITS}" \
    --epochs=20 \
    --log_prefix="${STAGE1_PREFIX}" \
    --batch_size=72 \
    --model_arch=transformer \
    --shared_encoder \
    --scheduler \
    --seed="${SEED}" \
    --varmask_prob="${STAGE1_VARMASK}" \
    --use_message_head \
    --message_loss_weight="${MSG_WEIGHT}" \
    --message_focal_gamma=1.0 \
    --cw_n_bits=8 \
    --cw_lambda="${STAGE1_CW_LAMBDA}" \
    --cw_align_lambda="${STAGE1_CW_ALIGN}" \
    ${STAGE1_WM} \
    "${CHANNEL_ARGS[@]}" \
    --stage1_message_first

  local STAGE1_CKPT="./ckpts/${STAGE1_PREFIX}_${SEED}_${DATASET_NAME}/models_best.pt"
  test -f "${STAGE1_CKPT}" || { echo "[ERROR] missing stage1 ckpt: ${STAGE1_CKPT}"; exit 1; }

  echo "[Stage 2] ${LANG_TAG} | ${CHANNEL}"

  python train_main.py \
    --lang="${LANG}" \
    --dataset="${DATASET_NAME}" \
    --dataset_dir="${DATASET_DIR}" \
    --n_bits="${N_BITS}" \
    --epochs=35 \
    --resume_epoch=20 \
    --resume_ckpt="${STAGE1_CKPT}" \
    --log_prefix="${STAGE2_PREFIX}" \
    --batch_size=72 \
    --model_arch=transformer \
    --shared_encoder \
    --scheduler \
    --seed="${SEED}" \
    --varmask_prob="${STAGE2_VARMASK}" \
    --use_message_head \
    --message_loss_weight="${MSG_WEIGHT}" \
    --message_focal_gamma=1.0 \
    --cw_n_bits=8 \
    --cw_lambda="${STAGE2_CW_LAMBDA}" \
    --cw_align_lambda="${STAGE2_CW_ALIGN}" \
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
    "${CHANNEL_ARGS[@]}" \
    ${STAGE2_WM}

  echo "[DONE] checkpoint:"
  echo "./ckpts/${STAGE2_PREFIX}_${SEED}_${DATASET_NAME}/models_best.pt"
}

run_default_suite() {
  echo "[INFO] No arguments supplied; running all channel ablations sequentially."
  mkdir -p ./logs/ablation/java ./logs/ablation/js

  local lang
  local channel
  for lang in java js; do
    for channel in var_only style_only; do
      echo "[QUEUE] ${lang} | ${channel}"
      bash "$0" "${lang}" "${channel}" 2>&1 | tee "./logs/ablation/${lang}/${channel}_train.log"
    done
  done

  echo "[DONE] all channel ablation training jobs finished."
}

if [[ "$#" -eq 0 ]]; then
  run_default_suite
elif [[ "$#" -eq 2 ]]; then
  run_one "$1" "$2"
else
  echo "Usage:"
  echo "  bash ./scripts/ablation/train_channel_ablation.sh"
  echo "  bash ./scripts/ablation/train_channel_ablation.sh <java|js> <var_only|style_only>"
  exit 1
fi