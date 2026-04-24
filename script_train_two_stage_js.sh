#!/usr/bin/env bash
set -euo pipefail

# Two-stage JavaScript training + detector evaluation runner.
# Usage:
#   bash script_train_two_stage_js.sh [DATASET_DIR]
#
# Example:
#   bash script_train_two_stage_js.sh ./datasets/compression/CSN-js

DATASET_DIR="${1:-./datasets/compression/CSN-js}"
DATASET_NAME="csn_js"
LANG="javascript"
SEED=42
N_BITS=4

# Choice-space / candidate controls (JS looser than Java).
export BIST_VAR_KEEP_RATIO_JAVA="${BIST_VAR_KEEP_RATIO_JAVA:-0.35}"
export BIST_VAR_KEEP_RATIO_JS="${BIST_VAR_KEEP_RATIO_JS:-0.60}"
export BIST_VAR_KEY_SALT="${BIST_VAR_KEY_SALT:-wm-key}"

STAGE1_PREFIX="stage1_msg_js_tf_10per"
STAGE2_PREFIX="stage2_pareto_js_tf_10per"
EVAL_OUTPUT="./results/detector_eval_csn_js_stage2_10per.json"

echo "[Stage 1] dataset_dir=${DATASET_DIR}"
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
  --seed="${SEED}" \
  --varmask_prob=0.5 \
  --use_message_head \
  --message_loss_weight=1.0 \
  --message_focal_gamma=2.0 \
  --cw_n_bits=8 \
  --cw_lambda=0.30 \
  --cw_align_lambda=0.15 \
  --adv_lambda=0.0 \
  --undetect_lambda=0.0 \
  --coral_lambda=0.0 \
  --sim_lambda=0.05 \
  --sparse_lambda=0.02 \
  --rob_lambda=0.10 \
  --style_balance_lambda=0.03 \
  --var_balance_lambda=0.03 \
  --wm_strength_js=1.00

STAGE1_CKPT="./ckpts/${STAGE1_PREFIX}_${SEED}_${DATASET_NAME}/models_best.pt"
if [[ ! -f "${STAGE1_CKPT}" ]]; then
  echo "ERROR: stage-1 checkpoint not found: ${STAGE1_CKPT}" >&2
  exit 1
fi

echo "[Stage 2] resume_ckpt=${STAGE1_CKPT}"
python train_main.py \
  --lang="${LANG}" \
  --dataset="${DATASET_NAME}" \
  --dataset_dir="${DATASET_DIR}" \
  --n_bits="${N_BITS}" \
  --epochs=12 \
  --resume_epoch=0 \
  --resume_ckpt="${STAGE1_CKPT}" \
  --log_prefix="${STAGE2_PREFIX}" \
  --batch_size=64 \
  --model_arch=transformer \
  --shared_encoder \
  --seed="${SEED}" \
  --varmask_prob=0.5 \
  --use_message_head \
  --message_loss_weight=0.7 \
  --message_focal_gamma=1.5 \
  --cw_n_bits=8 \
  --cw_lambda=0.40 \
  --cw_align_lambda=0.20 \
  --adv_lambda=0.15 \
  --undetect_lambda=0.20 \
  --coral_lambda=0.10 \
  --sim_lambda=0.10 \
  --sparse_lambda=0.05 \
  --rob_lambda=0.25 \
  --style_balance_lambda=0.06 \
  --var_balance_lambda=0.06 \
  --wm_strength_js=1.00

STAGE2_CKPT="./ckpts/${STAGE2_PREFIX}_${SEED}_${DATASET_NAME}/models_best.pt"
if [[ ! -f "${STAGE2_CKPT}" ]]; then
  echo "ERROR: stage-2 checkpoint not found: ${STAGE2_CKPT}" >&2
  exit 1
fi

echo "[Eval] detector checkpoint=${STAGE2_CKPT}"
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
  --varmask_prob=0.5 \
  --batch_size=72 \
  --detector_hidden_dim=256 \
  --detector_lr=1e-4 \
  --detector_epochs=15 \
  --write_output \
  --output_path="${EVAL_OUTPUT}"

echo "[Eval Main] checkpoint=${STAGE2_CKPT}"
python eval_main.py \
  --checkpoint_path "${STAGE2_CKPT}" \
  --lang="${LANG}" \
  --dataset="${DATASET_NAME}" \
  --dataset_dir="${DATASET_DIR}" \
  --n_bits="${N_BITS}" \
  --model_arch=transformer \
  --shared_encoder \
  --write_output

echo "Done."
echo "Stage-2 checkpoint dir: ./ckpts/${STAGE2_PREFIX}_${SEED}_${DATASET_NAME}"
echo "Detector output: ${EVAL_OUTPUT}"