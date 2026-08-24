#!/usr/bin/env bash
set -euo pipefail

# Two-stage JavaScript full-dataset training + stage-2 only evaluation runner.
# Usage:
#   bash script_train_two_stage_js.sh [DATASET_DIR]
# Example:
#   bash script_train_two_stage_js.sh ./datasets/csn_js

DATASET_DIR="${1:-./datasets/csn_js}"
DATASET_NAME="csn_js"
LANG="javascript"
SEED=42
N_BITS=4

mkdir -p logs results

export BIST_VAR_KEY_SALT="${BIST_VAR_KEY_SALT:-CSN-js-bi-stealth-v1}"
export BIST_VAR_CAND_MODE="${BIST_VAR_CAND_MODE:-soft_prior}"
export BIST_VAR_PRIOR_BETA="${BIST_VAR_PRIOR_BETA:-0.75}"
export BIST_VAR_KEEP_RATIO_JAVA="${BIST_VAR_KEEP_RATIO_JAVA:-0.50}"
export BIST_VAR_KEEP_RATIO_JS="${BIST_VAR_KEEP_RATIO_JS:-0.72}"
export BIST_ENABLE_RNNS="${BIST_ENABLE_RNNS:-0}"

STAGE1_PREFIX="js_msg_restore-v4"
STAGE2_PREFIX="js_bi_stealth-v4"
STAGE1_CW_BITS="${STAGE1_CW_BITS:-8}"
STAGE2_CW_BITS="${STAGE2_CW_BITS:-${STAGE1_CW_BITS}}"
RESUME_EXISTING="${RESUME_EXISTING:-1}"
FAST_TRAIN_SAMPLES="${FAST_TRAIN_SAMPLES:-6000}"
FAST_TEST_SAMPLES="${FAST_TEST_SAMPLES:-2500}"

STAGE1_CKPT="./ckpts/${STAGE1_PREFIX}_${SEED}_${DATASET_NAME}/models_best.pt"
# ---------------------------
# Stage 1: message-first
# ---------------------------
if [[ "${RESUME_EXISTING}" == "1" && -f "${STAGE1_CKPT}" ]]; then
  echo "[Stage 1] Skipping existing checkpoint: ${STAGE1_CKPT}"
else
  echo "[Stage 1] Message-first training"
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
    --varmask_prob=0.35 \
    --use_message_head \
    --message_loss_weight=4.0 \
    --message_focal_gamma=1.0 \
    --cw_n_bits="${STAGE1_CW_BITS}" \
    --cw_lambda=0.25 \
    --cw_align_lambda=0.30 \
    --wm_strength_js=1.0 \
    --stage1_message_first
fi

test -f "${STAGE1_CKPT}" || { echo "Stage 1 checkpoint missing: ${STAGE1_CKPT}"; exit 1; }

if [[ "${STAGE1_CW_BITS}" != "${STAGE2_CW_BITS}" ]]; then
  echo "CW bits mismatch: stage1=${STAGE1_CW_BITS}, stage2=${STAGE2_CW_BITS}."
  echo "When resuming from Stage-1 checkpoint, cw_n_bits must match."
  echo "Fix by exporting STAGE2_CW_BITS=${STAGE1_CW_BITS} (recommended),"
  echo "or rerun Stage-1 with STAGE1_CW_BITS=${STAGE2_CW_BITS}."
  exit 1
fi

STAGE2_CKPT="./ckpts/${STAGE2_PREFIX}_${SEED}_${DATASET_NAME}/models_best.pt"
# ---------------------------
# Stage 2: stealth fine-tune (benign-invariance + stronger distribution alignment)
# ---------------------------
if [[ "${RESUME_EXISTING}" == "1" && -f "${STAGE2_CKPT}" ]]; then
  echo "[Stage 2] Skipping existing checkpoint: ${STAGE2_CKPT}"
else
  echo "[Stage 2] Pareto fine-tuning"
  python train_main.py \
    --lang="${LANG}" \
    --dataset="${DATASET_NAME}" \
    --dataset_dir="${DATASET_DIR}" \
    --n_bits="${N_BITS}" \
    --epochs=25 \
    --resume_epoch=20 \
    --resume_ckpt="${STAGE1_CKPT}" \
    --log_prefix="${STAGE2_PREFIX}" \
    --batch_size=72 \
    --model_arch=transformer \
    --shared_encoder \
    --scheduler \
    --seed="${SEED}" \
    --varmask_prob=0.45 \
    --use_message_head \
    --message_loss_weight=4.0 \
    --message_focal_gamma=1.0 \
    --cw_n_bits="${STAGE2_CW_BITS}" \
    --cw_lambda=0.20 \
    --cw_align_lambda=0.45 \
    --adv_lambda=0.12 \
    --adv_steps=2 \
    --undetect_lambda=0.01 \
    --coral_lambda=0.03 \
    --sim_lambda=0.06 \
    --sparse_lambda=0.005 \
    --rob_lambda=0.25 \
    --style_balance_lambda=0.003 \
    --var_balance_lambda=0.0015 \
    --selector_entropy_ramp_values 0,0.0002,0.0006 \
    --selector_entropy_ramp_starts 0,3,8 \
    --choice_balance_all_langs \
    --stealth_gate_msg_loss=0.25 \
    --stealth_gate_sharpness=12.0 \
    --wv 0.65 \
    --wt 0.35 \
    --wm_strength_js=0.95
fi

test -f "${STAGE2_CKPT}" || { echo "Stage 2 checkpoint missing: ${STAGE2_CKPT}"; exit 1; }

CKPT_NAME="$(basename "$(dirname "${STAGE2_CKPT}")")"
DETECTOR_OUTPUT="./results/detector_eval_csn_js_stage2_argmax_full-v4.json"
CLEAN_OUTPUT="./results/${CKPT_NAME}_test.jsonl"

# Stage-2 only evaluation


if [[ "${RESUME_EXISTING}" == "1" && -f "${DETECTOR_OUTPUT}" ]]; then
  echo "[Eval] detector full (pareto_safe) - Skipping existing output: ${DETECTOR_OUTPUT}"
else
  echo "[Eval] detector full (pareto_safe)"
  python eval_detector.py \
    --lang "${LANG}" \
    --dataset "${DATASET_NAME}" \
    --dataset_dir "${DATASET_DIR}" \
    --n_bits "${N_BITS}" \
    --checkpoint_path "${STAGE2_CKPT}" \
    --seed "${SEED}" \
    --model_arch=transformer \
    --shared_encoder \
    --varmask_prob=0.35 \
    --batch_size=72 \
    --detector_hidden_dim=256 \
    --detector_lr=1e-4 \
    --select_policy pareto_safe \
    --select_topk_var 12 \
    --select_topk_style 6 \
    --select_cw_margin 0.10 \
    --detector_epochs=15 \
    --write_output \
    --output_path "${DETECTOR_OUTPUT}"
fi

if [[ "${RESUME_EXISTING}" == "1" && -f "${CLEAN_OUTPUT}" ]]; then
  echo "[Eval] clean extraction on Stage-2 checkpoint - Skipping existing output: ${CLEAN_OUTPUT}"
else
  echo "[Eval] clean extraction on Stage-2 checkpoint"
  python eval_main.py \
    --checkpoint_path "${STAGE2_CKPT}" \
    --lang "${LANG}" \
    --dataset "${DATASET_NAME}" \
    --dataset_dir "${DATASET_DIR}" \
    --n_bits "${N_BITS}" \
    --model_arch=transformer \
    --select_policy pareto_safe \
    --select_topk_var 12 \
    --select_topk_style 6 \
    --select_cw_margin 0.10 \
    --select_stealth_lambda 1.4 \
    --shared_encoder \
    --write_output
fi

echo "Done."
echo "Stage 2 checkpoint: ${STAGE2_CKPT}"