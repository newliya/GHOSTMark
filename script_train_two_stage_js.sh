#!/usr/bin/env bash
set -euo pipefail

# Two-stage Java training + stage-2 only evaluation runner.
# Usage:
#   bash script_train_two_stage_js.sh [DATASET_DIR]
# Example:
#   bash script_train_two_stage_js.sh ./datasets/compression/CSN-js

DATASET_DIR="${1:-./datasets/compression/CSN-js}"
DATASET_NAME="csn_js"
LANG="javascript"
SEED=42
N_BITS=4

export BIST_VAR_KEY_SALT="${BIST_VAR_KEY_SALT:-CSN-js-bi-stealth-v1}"
export BIST_VAR_CAND_MODE="${BIST_VAR_CAND_MODE:-soft_prior}"
export BIST_VAR_PRIOR_BETA="${BIST_VAR_PRIOR_BETA:-1.0}"
export BIST_VAR_KEEP_RATIO_JAVA="${BIST_VAR_KEEP_RATIO_JAVA:-0.50}"
export BIST_VAR_KEEP_RATIO_JS="${BIST_VAR_KEEP_RATIO_JS:-0.60}"
export BIST_ENABLE_RNNS="${BIST_ENABLE_RNNS:-0}"

STAGE1_PREFIX="js_msg_restore"
STAGE2_PREFIX="js_bi_stealth_v1"
STAGE1_CW_BITS="${STAGE1_CW_BITS:-8}"
STAGE2_CW_BITS="${STAGE2_CW_BITS:-${STAGE1_CW_BITS}}"
FAST_TRAIN_SAMPLES="${FAST_TRAIN_SAMPLES:-6000}"
FAST_TEST_SAMPLES="${FAST_TEST_SAMPLES:-2500}"

# ---------------------------
# Stage 1: message-first
# ---------------------------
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

STAGE1_CKPT="./ckpts/${STAGE1_PREFIX}_${SEED}_${DATASET_NAME}/models_best.pt"
test -f "${STAGE1_CKPT}" || { echo "Stage 1 checkpoint missing: ${STAGE1_CKPT}"; exit 1; }

if [[ "${STAGE1_CW_BITS}" != "${STAGE2_CW_BITS}" ]]; then
  echo "CW bits mismatch: stage1=${STAGE1_CW_BITS}, stage2=${STAGE2_CW_BITS}."
  echo "When resuming from Stage-1 checkpoint, cw_n_bits must match."
  echo "Fix by exporting STAGE2_CW_BITS=${STAGE1_CW_BITS} (recommended),"
  echo "or rerun Stage-1 with STAGE1_CW_BITS=${STAGE2_CW_BITS}."
  exit 1
fi

# ---------------------------
# Stage 2: stealth fine-tune (benign-invariance + stronger distribution alignment)
# ---------------------------
echo "[Stage 2] Pareto fine-tuning"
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
  --varmask_prob=0.20 \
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
  --wv 0.65 \
  --wt 0.35 \
  --wm_strength_js=0.95

STAGE2_CKPT="./ckpts/${STAGE2_PREFIX}_${SEED}_${DATASET_NAME}/models_best.pt"
test -f "${STAGE2_CKPT}" || { echo "Stage 2 checkpoint missing: ${STAGE2_CKPT}"; exit 1; }

# Stage-2 only evaluation

echo "[Eval] detector fast (argmax)"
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
  --detector_epochs=8 \
  --max_train_samples "${FAST_TRAIN_SAMPLES}" \
  --max_test_samples "${FAST_TEST_SAMPLES}" \
  --select_policy argmax \
  --write_output \
  --output_path "./results/detector_eval_csn_js_stage2_argmax_fast.json"

echo "[Eval] detector full (argmax)"
python eval_detector.py \
  --lang "${LANG}" \
  --dataset "${DATASET_NAME}" \
  --dataset_dir "${DATASET_DIR}" \
  --n_bits "${N_BITS}" \
  --checkpoint_path "${STAGE2_CKPT}" \
  --seed "${SEED}" \
  --model_arch=transformer \
  --shared_encoder \
  --var_nomask \
  --varmask_prob=0.35 \
  --batch_size=72 \
  --detector_hidden_dim=256 \
  --detector_lr=1e-4 \
  --select_policy argmax \
  --detector_epochs=15 \
  --write_output \
  --output_path "./results/detector_eval_csn_js_stage2_argmax_full.json"

echo "[Eval] clean extraction on Stage-2 checkpoint"
python eval_main.py \
  --checkpoint_path "${STAGE2_CKPT}" \
  --lang "${LANG}" \
  --dataset "${DATASET_NAME}" \
  --dataset_dir "${DATASET_DIR}" \
  --n_bits "${N_BITS}" \
  --model_arch=transformer \
  --select_policy argmax \
  --select_stealth_lambda 1.0 \
  --shared_encoder \
  --write_output

echo "Done."
echo "Stage 2 checkpoint: ${STAGE2_CKPT}"