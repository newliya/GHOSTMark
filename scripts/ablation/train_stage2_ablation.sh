#!/usr/bin/env bash
set -euo pipefail

run_one() {
  local LANG_TAG="$1"   # java 或 js
  local ABLATION="$2"   # wo_adv / wo_align / wo_robust / wo_diversity

  local SEED=42
  local N_BITS=4
  local DATASET_DIR
  local DATASET_NAME
  local LANG
  local STAGE1_CKPT
  local PREFIX_BASE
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
  local EXTRA_ARGS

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

    STAGE1_CKPT="./ckpts/java_msg_restore-v4_42_csn_java/models_best.pt"
    PREFIX_BASE="java_ab_${ABLATION}_v1"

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

    STAGE1_CKPT="./ckpts/js_msg_restore-v4_42_csn_js/models_best.pt"
    PREFIX_BASE="js_ab_${ABLATION}_v1"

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

  test -f "${STAGE1_CKPT}" || { echo "[ERROR] missing Stage1 checkpoint: ${STAGE1_CKPT}"; exit 1; }

  EXTRA_ARGS=(
    --selector_entropy_ramp_values "${ENTROPY_VALUES}"
    --selector_entropy_ramp_starts "${ENTROPY_STARTS}"
    --choice_balance_all_langs
  )

  case "${ABLATION}" in
    wo_adv)
      # Keep ADV_STEPS at the language default because UltimateWMTrainer requires it to be >= 1.
      # Setting ADV_LAMBDA=0.0 is sufficient to remove the adversarial loss term.
      ADV_LAMBDA=0.0
      ;;
    wo_align)
      UNDETECT=0.0
      CORAL=0.0
      SIM=0.0
      ;;
    wo_robust)
      ROB=0.0
      ;;
    wo_diversity)
      SPARSE=0.0
      STYLE_BAL=0.0
      VAR_BAL=0.0
      EXTRA_ARGS=(--selector_entropy_lambda 0.0)
      ;;
    *)
      echo "[ERROR] unknown ablation: ${ABLATION}"
      echo "Valid: wo_adv / wo_align / wo_robust / wo_diversity"
      exit 1
      ;;
  esac

  echo "[Train Stage2 Ablation] ${LANG_TAG} | ${ABLATION}"
  echo "Stage1 checkpoint: ${STAGE1_CKPT}"
  echo "Stage2 prefix: ${PREFIX_BASE}"

  python train_main.py \
    --lang="${LANG}" \
    --dataset="${DATASET_NAME}" \
    --dataset_dir="${DATASET_DIR}" \
    --n_bits="${N_BITS}" \
    --epochs=35 \
    --resume_epoch=20 \
    --resume_ckpt="${STAGE1_CKPT}" \
    --log_prefix="${PREFIX_BASE}" \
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
    "${EXTRA_ARGS[@]}" \
    --stealth_gate_msg_loss=0.25 \
    --stealth_gate_sharpness=12.0 \
    --wv 0.65 \
    --wt 0.35 \
    ${WM_STRENGTH_ARG}

  echo "[DONE] checkpoint should be:"
  echo "./ckpts/${PREFIX_BASE}_${SEED}_${DATASET_NAME}/models_best.pt"
}

run_default_suite() {
  echo "[INFO] No arguments supplied; running all Stage2 ablation training jobs sequentially."
  mkdir -p ./logs/ablation/java ./logs/ablation/js

  local lang
  local ablation
  for lang in java js; do
    for ablation in wo_adv wo_align wo_robust wo_diversity; do
      echo "[QUEUE] ${lang} | ${ablation}"
      bash "$0" "${lang}" "${ablation}" 2>&1 | tee "./logs/ablation/${lang}/${ablation}_train.log"
    done
  done

  echo "[DONE] all Stage2 ablation training jobs finished."
}

if [[ "$#" -eq 0 ]]; then
  run_default_suite
elif [[ "$#" -eq 2 ]]; then
  run_one "$1" "$2"
else
  echo "Usage:"
  echo "  bash ./scripts/ablation/train_stage2_ablation.sh"
  echo "  bash ./scripts/ablation/train_stage2_ablation.sh <java|js> <wo_adv|wo_align|wo_robust|wo_diversity>"
  exit 1
fi