#!/usr/bin/env bash
set -euo pipefail

# Three-stage Java training + evaluation runner.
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
export BIST_ENABLE_RNNS="${BIST_ENABLE_RNNS:-0}"

STAGE1_PREFIX="stage1_msg_java_tf_final"
STAGE2_PREFIX="stage2_stealth_java_tf_final"
STAGE3_PREFIX="stage3_robust_java_tf_final"

# ---------------------------
# Stage 1: message-first
# ---------------------------
echo "[Stage 1] Message-first training"
export BIST_VAR_KEEP_RATIO_JAVA=0.70
export BIST_VAR_KEEP_RATIO_JS=0.60

python train_main.py \
  --lang="${LANG}" \
  --dataset="${DATASET_NAME}" \
  --dataset_dir="${DATASET_DIR}" \
  --n_bits="${N_BITS}" \
  --epochs=25 \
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
test -f "${STAGE1_CKPT}" || { echo "Stage 1 checkpoint missing"; exit 1; }

echo "[Eval Stage 1: clean]"
python eval_main.py \
  --checkpoint_path "${STAGE1_CKPT}" \
  --lang="${LANG}" \
  --dataset="${DATASET_NAME}" \
  --dataset_dir="${DATASET_DIR}" \
  --n_bits="${N_BITS}" \
  --model_arch=transformer \
  --shared_encoder \
  --var_nomask \
  --varmask_prob=0.20 \
  --write_output

# ---------------------------
# Stage 2: stealth fine-tune
# ---------------------------
echo "[Stage 2] Stealth fine-tuning"
export BIST_VAR_KEEP_RATIO_JAVA=0.35
export BIST_VAR_KEEP_RATIO_JS=0.60

python train_main.py \
  --lang="${LANG}" \
  --dataset="${DATASET_NAME}" \
  --dataset_dir="${DATASET_DIR}" \
  --n_bits="${N_BITS}" \
  --epochs=20 \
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
  --wm_strength_java=0.80 \
  --selector_entropy_ramp_values "0,0.00005,0.0001" \
  --selector_entropy_ramp_starts "0,8,15"

STAGE2_CKPT="./ckpts/${STAGE2_PREFIX}_${SEED}_${DATASET_NAME}/models_best.pt"
test -f "${STAGE2_CKPT}" || { echo "Stage 2 checkpoint missing"; exit 1; }

echo "[Eval Stage 2: clean]"
python eval_main.py \
  --checkpoint_path "${STAGE2_CKPT}" \
  --lang="${LANG}" \
  --dataset="${DATASET_NAME}" \
  --dataset_dir="${DATASET_DIR}" \
  --n_bits="${N_BITS}" \
  --model_arch=transformer \
  --shared_encoder \
  --var_nomask \
  --varmask_prob=0.20 \
  --write_output

echo "[Eval Stage 2: detector]"
python eval_detector.py \
  --lang="${LANG}" \
  --dataset="${DATASET_NAME}" \
  --dataset_dir="${DATASET_DIR}" \
  --n_bits="${N_BITS}" \
  --checkpoint_path="${STAGE2_CKPT}" \
  --seed="${SEED}" \
  --model_arch=transformer \
  --shared_encoder \
  --var_nomask \
  --varmask_prob=0.20 \
  --batch_size=72 \
  --detector_hidden_dim=256 \
  --detector_lr=1e-4 \
  --detector_epochs=15 \
  --write_output \
  --output_path="./results/detector_eval_csn_java_stage2_final.json"

# ---------------------------
# Stage 3 gate: robustness eval
# ---------------------------
echo "[Eval Stage 2: robustness suite]"
for p in 0.25 0.50 0.75 1.00; do
  python eval_main.py \
    --checkpoint_path "${STAGE2_CKPT}" \
    --lang="${LANG}" \
    --dataset="${DATASET_NAME}" \
    --dataset_dir="${DATASET_DIR}" \
    --n_bits="${N_BITS}" \
    --model_arch=transformer \
    --shared_encoder \
    --var_nomask \
    --varmask_prob=0.20 \
    --var_adv \
    --var_adv_proportion="${p}" \
    --write_output
done

for t in 1 2 3; do
  python eval_main.py \
    --checkpoint_path "${STAGE2_CKPT}" \
    --lang="${LANG}" \
    --dataset="${DATASET_NAME}" \
    --dataset_dir="${DATASET_DIR}" \
    --n_bits="${N_BITS}" \
    --model_arch=transformer \
    --shared_encoder \
    --var_nomask \
    --varmask_prob=0.20 \
    --trans_adv \
    --n_trans_adv="${t}" \
    --write_output
done

python eval_main.py \
  --checkpoint_path "${STAGE2_CKPT}" \
  --lang="${LANG}" \
  --dataset="${DATASET_NAME}" \
  --dataset_dir="${DATASET_DIR}" \
  --n_bits="${N_BITS}" \
  --model_arch=transformer \
  --shared_encoder \
  --var_nomask \
  --varmask_prob=0.20 \
  --all_adv \
  --write_output

echo "Done."
echo "Stage 1 checkpoint: ${STAGE1_CKPT}"
echo "Stage 2 checkpoint: ${STAGE2_CKPT}"
echo "Stage 3 prefix (optional robust finetune tag): ${STAGE3_PREFIX}"