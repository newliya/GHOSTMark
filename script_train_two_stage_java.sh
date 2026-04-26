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
export BIST_VAR_PRIOR_BETA="${BIST_VAR_PRIOR_BETA:-1.2}"
export BIST_VAR_KEEP_RATIO_JAVA="${BIST_VAR_KEEP_RATIO_JAVA:-0.50}"
export BIST_VAR_KEEP_RATIO_JS="${BIST_VAR_KEEP_RATIO_JS:-0.60}"
export BIST_ENABLE_RNNS="${BIST_ENABLE_RNNS:-0}"

STAGE1_PREFIX="java_msg_restore"
STAGE2_PREFIX="java_selector_stealth_safe"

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
  --message_loss_weight=5.0 \
  --message_focal_gamma=1.0 \
  --cw_n_bits=8 \
  --cw_lambda=0.30 \
  --cw_align_lambda=0.30 \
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
  --varmask_prob=0.35 \
  --use_message_head \
  --message_loss_weight=6.0 \
  --message_focal_gamma=1.0 \
  --cw_n_bits=8 \
  --cw_lambda=0.30 \
  --cw_align_lambda=0.30 \
  --adv_lambda=0.005 \
  --adv_steps=1 \
  --adv_objective=fixed \
  --adv_target_label=0.25 \
  --undetect_lambda=0.005 \
  --coral_lambda=0.001 \
  --sim_lambda=0.003 \
  --sparse_lambda=0.0 \
  --rob_lambda=0.20 \
  --style_balance_lambda=0.0 \
  --var_balance_lambda=0.0 \
  --selector_entropy_lambda=0.00001 \
  --wm_strength_java=1.0 \
  --freeze_backbone_stage2 \
  --freeze_decoder_stage2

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
  --varmask_prob=0.35 \
  --batch_size=72 \
  --detector_hidden_dim=256 \
  --detector_lr=1e-4 \
  --detector_epochs=15 \
  --select_policy pareto_safe \
  --select_topk_var 4 \
  --select_topk_style 4 \
  --select_cw_margin 0.20 \
  --write_output \
  --output_path "./results/detector_eval_csn_java_stage2_pareto_safe.json"

echo "[Eval] clean extraction on Stage-2 checkpoint"
python eval_main.py \
  --checkpoint_path "${STAGE2_CKPT}" \
  --lang "${LANG}" \
  --dataset "${DATASET_NAME}" \
  --dataset_dir "${DATASET_DIR}" \
  --n_bits "${N_BITS}" \
  --model_arch=transformer \
  --shared_encoder \
  --select_policy pareto_safe \
  --select_topk_var 4 \
  --select_topk_style 4 \
  --select_cw_margin 0.20 \
  --select_stealth_lambda 1.0 \
  --write_output

echo "Done."
echo "Stage 2 checkpoint: ${STAGE2_CKPT}"