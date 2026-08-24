#!/usr/bin/env bash
set -euo pipefail

# Two-stage Java training + stage-2 only evaluation runner.
# Usage:
#   bash script_train_two_stage_java.sh [DATASET_DIR]
# Example:
#   bash script_train_two_stage_java.sh ./datasets/csn_java

DATASET_DIR="${1:-./datasets/csn_java}"
DATASET_NAME="csn_java"
LANG="java"
SEED=42
N_BITS=4

mkdir -p logs results

export BIST_VAR_KEY_SALT="${BIST_VAR_KEY_SALT:-csn-java-bi-stealth-v3}"
export BIST_VAR_CAND_MODE="${BIST_VAR_CAND_MODE:-soft_prior}"
export BIST_VAR_PRIOR_BETA="${BIST_VAR_PRIOR_BETA:-0.80}"
export BIST_VAR_KEEP_RATIO_JAVA="${BIST_VAR_KEEP_RATIO_JAVA:-0.62}"
export BIST_VAR_KEEP_RATIO_JS="${BIST_VAR_KEEP_RATIO_JS:-0.60}"
export BIST_ENABLE_RNNS="${BIST_ENABLE_RNNS:-0}"

STAGE1_PREFIX="java_msg_restore-v4"
STAGE2_PREFIX="java_bi_stealth_v4"

STAGE1_CW_BITS="${STAGE1_CW_BITS:-8}"
STAGE2_CW_BITS="${STAGE2_CW_BITS:-${STAGE1_CW_BITS}}"

RESUME_EXISTING="${RESUME_EXISTING:-1}"

STAGE1_CKPT="./ckpts/${STAGE1_PREFIX}_${SEED}_${DATASET_NAME}/models_best.pt"


# ===========================
# Stage 1: message-first
# ===========================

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
      --varmask_prob=0.5 \
      --use_message_head \
      --message_loss_weight=5.0 \
      --message_focal_gamma=1.0 \
      --cw_n_bits="${STAGE1_CW_BITS}" \
      --cw_lambda=0.30 \
      --cw_align_lambda=0.30 \
      --wm_strength_java=1.0 \
      --stage1_message_first
fi


test -f "${STAGE1_CKPT}" || {
    echo "Stage 1 checkpoint missing: ${STAGE1_CKPT}"
    exit 1
}


if [[ "${STAGE1_CW_BITS}" != "${STAGE2_CW_BITS}" ]]; then
    echo "CW bits mismatch"
    exit 1
fi


STAGE2_CKPT="./ckpts/${STAGE2_PREFIX}_${SEED}_${DATASET_NAME}/models_best.pt"


# ===========================
# Stage 2: stealth fine-tune
# ===========================

if [[ "${RESUME_EXISTING}" == "1" && -f "${STAGE2_CKPT}" ]]; then

    echo "[Stage 2] Skipping existing checkpoint: ${STAGE2_CKPT}"

else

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
      --choice_balance_all_langs \
      --stealth_gate_msg_loss=0.25 \
      --stealth_gate_sharpness=12.0 \
      --wv 0.65 \
      --wt 0.35 \
      --wm_strength_java=0.95

fi


test -f "${STAGE2_CKPT}" || {
    echo "Stage 2 checkpoint missing: ${STAGE2_CKPT}"
    exit 1
}



CKPT_NAME="$(basename "$(dirname "${STAGE2_CKPT}")")"

DETECTOR_OUTPUT="./results/detector_eval_csn_java_stage2_argmax_full-v4.json"

CLEAN_OUTPUT="./results/${CKPT_NAME}_test.jsonl"



# ===========================
# Evaluation
# ===========================


if [[ "${RESUME_EXISTING}" == "1" && -f "${DETECTOR_OUTPUT}" ]]; then

    echo "[Eval] detector skip existing: ${DETECTOR_OUTPUT}"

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
      --varmask_prob=0.5 \
      --batch_size=72 \
      --detector_hidden_dim=256 \
      --detector_lr=1e-4 \
      --detector_epochs=15 \
      --select_policy pareto_safe \
      --select_topk_var 8 \
      --select_topk_style 4 \
      --select_cw_margin 0.10 \
      --write_output \
      --output_path "${DETECTOR_OUTPUT}"

fi



if [[ "${RESUME_EXISTING}" == "1" && -f "${CLEAN_OUTPUT}" ]]; then

    echo "[Eval] clean extraction skip existing: ${CLEAN_OUTPUT}"

else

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
      --select_topk_var 8 \
      --select_topk_style 4 \
      --select_cw_margin 0.10 \
      --select_stealth_lambda 1.2 \
      --write_output

fi


echo "Done."
echo "Stage 2 checkpoint: ${STAGE2_CKPT}"