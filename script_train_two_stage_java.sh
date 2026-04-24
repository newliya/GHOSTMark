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

export BIST_VAR_KEY_SALT="${BIST_VAR_KEY_SALT:-wm-key}"
export BIST_VAR_CAND_MODE="${BIST_VAR_CAND_MODE:-soft_prior}"
export BIST_VAR_PRIOR_BETA="${BIST_VAR_PRIOR_BETA:-2.0}"
export BIST_VAR_KEEP_RATIO_JAVA="${BIST_VAR_KEEP_RATIO_JAVA:-0.35}"
export BIST_VAR_KEEP_RATIO_JS="${BIST_VAR_KEEP_RATIO_JS:-0.60}"

STAGE1_PREFIX="stage1_msg_java_tf_10-1per"
STAGE2_PREFIX="stage2_pareto_java_tf_10-1per"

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
  --varmask_prob=0.20 \
  --use_message_head \
  --message_loss_weight=3.0 \
  --message_focal_gamma=1.0 \
  --cw_n_bits=8 \
  --cw_lambda=0.25 \
  --cw_align_lambda=0.20 \
  --wm_strength_java=1.0 \
  --stage1_message_first

STAGE1_CKPT="./ckpts/${STAGE1_PREFIX}_${SEED}_${DATASET_NAME}/models_best.pt"
test -f "${STAGE1_CKPT}" || { echo "Stage 1 checkpoint missing: ${STAGE1_CKPT}"; exit 1; }

# ---------------------------
# Stage 2: pareto fine-tune
# ---------------------------
echo "[Stage 2] Pareto fine-tuning"
python train_main.py \
  --lang="${LANG}" \
  --dataset="${DATASET_NAME}" \
  --dataset_dir="${DATASET_DIR}" \
  --n_bits="${N_BITS}" \
  --epochs=15 \
  --resume_epoch=0 \
  --resume_ckpt="${STAGE1_CKPT}" \
  --log_prefix="${STAGE2_PREFIX}" \
  --batch_size=64 \
  --model_arch=transformer \
  --shared_encoder \
  --scheduler \
  --seed="${SEED}" \
  --varmask_prob=0.20 \
  --use_message_head \
  --message_loss_weight=2.2 \
  --message_focal_gamma=1.0 \
  --cw_n_bits=8 \
  --cw_lambda=0.15 \
  --cw_align_lambda=0.15 \
  --adv_lambda=0.03 \
  --adv_steps=1 \
  --undetect_lambda=0.10 \
  --coral_lambda=0.03 \
  --sim_lambda=0.05 \
  --sparse_lambda=0.02 \
  --rob_lambda=0.10 \
  --style_balance_lambda=0.02 \
  --var_balance_lambda=0.005 \
  --wm_strength_java=0.80

STAGE2_CKPT="./ckpts/${STAGE2_PREFIX}_${SEED}_${DATASET_NAME}/models_best.pt"
test -f "${STAGE2_CKPT}" || { echo "Stage 2 checkpoint missing: ${STAGE2_CKPT}"; exit 1; }

# Stage-2 only evaluation

echo "[Eval] detector on Stage-2 checkpoint"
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
  --varmask_prob=0.20 \
  --batch_size=72 \
  --detector_hidden_dim=256 \
  --detector_lr=1e-4 \
  --detector_epochs=15 \
  --write_output \
  --output_path "./results/detector_eval_csn_java_stage2_30per.json"

echo "[Eval] clean extraction on Stage-2 checkpoint"
python eval_main.py \
  --checkpoint_path "${STAGE2_CKPT}" \
  --lang "${LANG}" \
  --dataset "${DATASET_NAME}" \
  --dataset_dir "${DATASET_DIR}" \
  --n_bits "${N_BITS}" \
  --model_arch=transformer \
  --shared_encoder \
  --write_output

echo "Done."
echo "Stage 2 checkpoint: ${STAGE2_CKPT}"