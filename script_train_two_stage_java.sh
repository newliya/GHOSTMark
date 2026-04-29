#!/usr/bin/env bash
set -euo pipefail

# Two-stage Java training + stage-2 only evaluation runner.
# Usage:
#   bash script_train_two_stage_java.sh [DATASET_DIR]
# Example:
#   bash script_train_two_stage_java.sh ./datasets/compression/csn-java

DATASET_DIR="${1:-./datasets/compression/csn-java}"
DATASET_NAME="csn_java"
LANG="java"
SEED=42
N_BITS=4

export BIST_VAR_KEY_SALT="${BIST_VAR_KEY_SALT:-csn-java-bi-stealth-v3}"
export BIST_VAR_CAND_MODE="${BIST_VAR_CAND_MODE:-soft_prior}"
export BIST_VAR_PRIOR_BETA="${BIST_VAR_PRIOR_BETA:-1.0}"
export BIST_VAR_KEEP_RATIO_JAVA="${BIST_VAR_KEEP_RATIO_JAVA:-0.50}"
export BIST_VAR_KEEP_RATIO_JS="${BIST_VAR_KEEP_RATIO_JS:-0.60}"
export BIST_ENABLE_RNNS="${BIST_ENABLE_RNNS:-0}"

STAGE1_PREFIX="java_msg_restore-v3"
STAGE2_PREFIX="java_bi_stealth_v3"
STAGE1_CW_BITS="${STAGE1_CW_BITS:-8}"
STAGE2_CW_BITS="${STAGE2_CW_BITS:-${STAGE1_CW_BITS}}"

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
  --varmask_prob=0.5 \
  --use_message_head \
  --message_loss_weight=5.0 \
  --message_focal_gamma=1.0 \
  --cw_n_bits="${STAGE1_CW_BITS}" \
  --cw_lambda=0.30 \
  --cw_align_lambda=0.30 \
  --wm_strength_java=1.0 \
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
echo "[Stage 2] Stealth fine-tuning"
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
  --varmask_prob=0.5 \
  --use_message_head \
  --message_loss_weight=5.0 \
  --message_focal_gamma=1.0 \
  --cw_n_bits="${STAGE2_CW_BITS}" \
  --cw_lambda=0.25 \
  --cw_align_lambda=0.6 \
  --adv_lambda=0.18 \
  --adv_steps=3 \
  --undetect_lambda=0.003 \
  --coral_lambda=0.03 \
  --sim_lambda=0.06 \
  --sparse_lambda=0.003 \
  --rob_lambda=0.30 \
  --style_balance_lambda=0.0015 \
  --var_balance_lambda=0.0010 \
  --selector_entropy_ramp_values 0,0.0003,0.0008 \
  --selector_entropy_ramp_starts 0,3,8 \
  --wv 0.65 \
  --wt 0.35 \
  --wm_strength_java=0.95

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
  --varmask_prob=0.5 \
  --batch_size=72 \
  --detector_hidden_dim=256 \
  --detector_lr=1e-4 \
  --detector_epochs=8 \
  --max_train_samples 6000 \
  --max_test_samples 2586 \
  --select_policy argmax \
  --write_output \
  --output_path "./results/detector_eval_csn_java_stage2_argmax_fast.json"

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
  --varmask_prob=0.5 \
  --batch_size=72 \
  --detector_hidden_dim=256 \
  --detector_lr=1e-4 \
  --detector_epochs=15 \
  --select_policy argmax \
  --write_output \
  --output_path "./results/detector_eval_csn_java_stage2_argmax_full.json"

echo "[Eval] clean extraction on Stage-2 checkpoint"
python eval_main.py \
  --checkpoint_path "${STAGE2_CKPT}" \
  --lang "${LANG}" \
  --dataset "${DATASET_NAME}" \
  --dataset_dir "${DATASET_DIR}" \
  --n_bits "${N_BITS}" \
  --model_arch=transformer \
  --shared_encoder \
  --select_policy argmax \
  --select_stealth_lambda 1.0 \
  --write_output

echo "Done."
echo "Stage 2 checkpoint: ${STAGE2_CKPT}"