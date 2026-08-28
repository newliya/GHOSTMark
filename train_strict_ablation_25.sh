#!/usr/bin/env bash
set -euo pipefail

# RQ3 strict 25-epoch ablation runner.
# From the repository root, run: bash train_strict_ablation_25.sh
# All new ablation logs/checkpoints are produced inside ablation_experiments/.

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
REPO_ROOT="${SCRIPT_DIR}"
ABLATION_ROOT="${ABLATION_ROOT:-${REPO_ROOT}/ablation_experiments}"
PYTHON_BIN="${PYTHON_BIN:-python}"
TOTAL_EPOCHS="${TOTAL_EPOCHS:-23}"

run_one() {
  local LANG_TAG="$1"      # java | js
  local ABLATION="$2"      # wo_adv | wo_align | wo_diversity | single_stage

  local SEED=42
  local N_BITS=4
  local DATASET_DIR DATASET_NAME LANG STAGE1_CKPT PREFIX
  local VARMASK MSG_WEIGHT CW_LAMBDA CW_ALIGN ADV_LAMBDA ADV_STEPS UNDETECT CORAL SIM SPARSE ROB STYLE_BAL VAR_BAL
  local ENTROPY_VALUES ENTROPY_STARTS WM_ARG

  mkdir -p "${ABLATION_ROOT}/logs/wrapper" "${ABLATION_ROOT}/logs" "${ABLATION_ROOT}/ckpts"
  # train_main.py still loads several repo-local resources via relative paths
  # (for example ./parser/languages.so, ./datasets/*.json, and ./codebert).
  # Because this runner executes training from inside ablation_experiments to
  # keep outputs there, mirror those read-only resources with symlinks.
  link_repo_resource() {
    local name="$1"
    local src="${REPO_ROOT}/${name}"
    local dst="${ABLATION_ROOT}/${name}"
    if [[ ! -e "${src}" ]]; then
      return 0
    fi
    if [[ -e "${dst}" && ! -L "${dst}" ]]; then
      echo "[ERROR] ${dst} already exists and is not a symlink; remove it or set ABLATION_ROOT elsewhere." >&2
      exit 1
    fi
    ln -sfn "${src}" "${dst}"
  }
  link_repo_resource parser
  link_repo_resource datasets
  link_repo_resource codebert

  if [[ "${LANG_TAG}" == "java" ]]; then
    DATASET_DIR="${JAVA_DATASET_DIR:-${REPO_ROOT}/datasets/csn_java}"
    DATASET_NAME="csn_java"
    LANG="java"
    STAGE1_CKPT="${REPO_ROOT}/ckpts/java_msg_restore-v4_42_${DATASET_NAME}/models_best.pt"

    export BIST_VAR_KEY_SALT="${BIST_VAR_KEY_SALT:-csn-java-bi-stealth-v3}"
    export BIST_VAR_CAND_MODE="${BIST_VAR_CAND_MODE:-soft_prior}"
    export BIST_VAR_PRIOR_BETA="${BIST_VAR_PRIOR_BETA:-0.80}"
    export BIST_VAR_KEEP_RATIO_JAVA="${BIST_VAR_KEEP_RATIO_JAVA:-0.62}"
    export BIST_VAR_KEEP_RATIO_JS="${BIST_VAR_KEEP_RATIO_JS:-0.60}"
    export BIST_ENABLE_RNNS="${BIST_ENABLE_RNNS:-0}"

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
    WM_ARG="--wm_strength_java=0.95"
  elif [[ "${LANG_TAG}" == "js" ]]; then
    DATASET_DIR="${JS_DATASET_DIR:-${REPO_ROOT}/datasets/csn_js}"
    DATASET_NAME="csn_js"
    LANG="javascript"
    STAGE1_CKPT="${REPO_ROOT}/ckpts/js_msg_restore-v4_42_${DATASET_NAME}/models_best.pt"

    export BIST_VAR_KEY_SALT="${BIST_VAR_KEY_SALT:-CSN-js-bi-stealth-v1}"
    export BIST_VAR_CAND_MODE="${BIST_VAR_CAND_MODE:-soft_prior}"
    export BIST_VAR_PRIOR_BETA="${BIST_VAR_PRIOR_BETA:-0.75}"
    export BIST_VAR_KEEP_RATIO_JAVA="${BIST_VAR_KEEP_RATIO_JAVA:-0.50}"
    export BIST_VAR_KEEP_RATIO_JS="${BIST_VAR_KEEP_RATIO_JS:-0.72}"
    export BIST_ENABLE_RNNS="${BIST_ENABLE_RNNS:-0}"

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
    WM_ARG="--wm_strength_js=0.95"
  else
    echo "[ERROR] LANG_TAG must be java or js" >&2
    exit 1
  fi

  local -a RESUME_ARGS=()
  local -a EXTRA_ARGS=()
  local -a ENTROPY_ARGS=(--selector_entropy_ramp_values "${ENTROPY_VALUES}" --selector_entropy_ramp_starts "${ENTROPY_STARTS}")

  case "${ABLATION}" in
    wo_adv)
      PREFIX="${LANG_TAG}_ab_wo_adv_${TOTAL_EPOCHS}"
      RESUME_ARGS=(--resume_epoch=20 --resume_ckpt="${STAGE1_CKPT}")
      EXTRA_ARGS=(--adv_lambda=0.0)
      ;;
    wo_align)
      PREFIX="${LANG_TAG}_ab_wo_align_strict_${TOTAL_EPOCHS}"
      RESUME_ARGS=(--resume_epoch=20 --resume_ckpt="${STAGE1_CKPT}")
      EXTRA_ARGS=(
        --undetect_lambda=0.0
        --coral_lambda=0.0
        --sim_lambda=0.0
        --mean_align_lambda=0.0
        --norm_align_lambda=0.0
        --residual_center_lambda=0.0
        --mmd_lambda=0.0
        --benign_inv_lambda=0.0
      )
      ;;
    wo_diversity)
      PREFIX="${LANG_TAG}_ab_wo_diversity_${TOTAL_EPOCHS}"
      RESUME_ARGS=(--resume_epoch=20 --resume_ckpt="${STAGE1_CKPT}")
      EXTRA_ARGS=(
        --sparse_lambda=0.0
        --style_balance_lambda=0.0
        --var_balance_lambda=0.0
        --selector_entropy_lambda=0.0
      )
      ENTROPY_ARGS=()
      ;;
    single_stage)
      PREFIX="${LANG_TAG}_ab_single_stage_${TOTAL_EPOCHS}"
      RESUME_ARGS=()
      ;;
    *)
      echo "[ERROR] ABLATION must be wo_adv, wo_align, wo_diversity, single_stage, or all" >&2
      exit 1
      ;;
  esac

  if [[ "${ABLATION}" != "single_stage" ]]; then
    test -f "${STAGE1_CKPT}" || { echo "[ERROR] missing stage1 checkpoint: ${STAGE1_CKPT}" >&2; exit 1; }
  fi

  echo "[RUN] ${LANG_TAG} | ${ABLATION} -> ${PREFIX}"
  echo "[INFO] outputs root: ${ABLATION_ROOT}"

  (
    cd "${ABLATION_ROOT}"
    PYTHONPATH="${REPO_ROOT}${PYTHONPATH:+:${PYTHONPATH}}" "${PYTHON_BIN}" "${REPO_ROOT}/train_main.py" \
      --lang="${LANG}" \
      --dataset="${DATASET_NAME}" \
      --dataset_dir="${DATASET_DIR}" \
      --n_bits="${N_BITS}" \
      --epochs="${TOTAL_EPOCHS}" \
      "${RESUME_ARGS[@]}" \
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
      --mean_align_lambda=0.20 \
      --norm_align_lambda=0.10 \
      --residual_center_lambda=0.20 \
      --mmd_lambda=0.02 \
      --benign_inv_lambda=0.10 \
      "${ENTROPY_ARGS[@]}" \
      --choice_balance_all_langs \
      --stealth_gate_msg_loss=0.25 \
      --stealth_gate_sharpness=12.0 \
      --wv 0.65 \
      --wt 0.35 \
      ${WM_ARG} \
      "${EXTRA_ARGS[@]}"
  )

  echo "[DONE] ${ABLATION_ROOT}/ckpts/${PREFIX}_42_${DATASET_NAME}/models_best.pt"
}

run_with_log() {
  local lang="$1"
  local ablation="$2"
  mkdir -p "${ABLATION_ROOT}/logs/wrapper/${lang}"
  INTERNAL_RUN=1 bash "${BASH_SOURCE[0]}" "${lang}" "${ablation}" 2>&1 | tee "${ABLATION_ROOT}/logs/wrapper/${lang}/${ablation}.log"
}

run_lang() {
  local lang="$1"
  local ablation="$2"
  if [[ "${ablation}" == "all" ]]; then
    local ab
    for ab in wo_adv wo_align wo_diversity single_stage; do
      run_with_log "${lang}" "${ab}"
    done
  else
    run_with_log "${lang}" "${ablation}"
  fi
}

if [[ "${INTERNAL_RUN:-0}" == "1" ]]; then
  if [[ "$#" -ne 2 ]]; then
    echo "[ERROR] internal run requires <java|js> <ablation>" >&2
    exit 1
  fi
  run_one "$1" "$2"
elif [[ "$#" -eq 0 ]]; then
  # Java wo_adv and wo_align have already completed. Resume the suite at
  # wo_diversity, then run every remaining JavaScript job.
  run_with_log java wo_diversity
  run_with_log java single_stage
  run_lang js all
elif [[ "$#" -eq 2 ]]; then
  run_lang "$1" "$2"
else
  echo "Usage: bash train_strict_ablation_25.sh [java|js] [wo_adv|wo_align|wo_diversity|single_stage|all]" >&2
  exit 1
fi