#!/usr/bin/env bash
set -euo pipefail

# Supplemental training-budget sensitivity experiments.
# Runs Stage-2 only from an existing Stage-1 checkpoint for schedules:
#   20 + 5  -> total 25 epochs
#   20 + 10 -> total 30 epochs
#   20 + 15 -> total 35 epochs
#
# Default: run both Java and JavaScript CSN settings.
# Examples:
#   bash add.sh
#   CUDA_VISIBLE_DEVICES=0 RUN_LANGS=java bash add.sh
#   RUN_LANGS="java js" JAVA_DATASET_DIR=./datasets/compression/csn-java bash add.sh
#
# Useful knobs:
#   RUN_LANGS="java js"       Languages to run (java, js).
#   SKIP_EXISTING=1           Skip training/eval whose expected outputs already exist.
#   EXP_ROOT=./supplemental_experiments/training_budget_sensitivity
#                              Dedicated folder for results, process records, and logs.
#   DETECTOR_EPOCHS=15        Detector training epochs.
#   STAGE1_CW_BITS=8          Must match the Stage-1 checkpoint.
#   STAGE2_CW_BITS=8          Defaults to STAGE1_CW_BITS.

RUN_LANGS="${RUN_LANGS:-java js}"
SEED="${SEED:-42}"
N_BITS="${N_BITS:-4}"
DETECTOR_EPOCHS="${DETECTOR_EPOCHS:-15}"
SKIP_EXISTING="${SKIP_EXISTING:-0}"
EXP_ROOT="${EXP_ROOT:-./supplemental_experiments/training_budget_sensitivity}"
EXP_RESULTS_DIR="${EXP_ROOT}/results"
EXP_LOG_DIR="${EXP_ROOT}/logs"
EXP_PROCESS_DIR="${EXP_ROOT}/process"
EXP_CKPT_DIR="${EXP_ROOT}/checkpoints"
STAGE1_CW_BITS="${STAGE1_CW_BITS:-8}"
STAGE2_CW_BITS="${STAGE2_CW_BITS:-${STAGE1_CW_BITS}}"

if [[ "${STAGE1_CW_BITS}" != "${STAGE2_CW_BITS}" ]]; then
  echo "CW bits mismatch: stage1=${STAGE1_CW_BITS}, stage2=${STAGE2_CW_BITS}."
  echo "Stage-2 resume requires cw_n_bits to match the Stage-1 checkpoint."
  exit 1
fi

mkdir -p results logs "${EXP_RESULTS_DIR}" "${EXP_LOG_DIR}" "${EXP_PROCESS_DIR}" "${EXP_CKPT_DIR}"

run_python() {
  if [[ -n "${CUDA_VISIBLE_DEVICES:-}" ]]; then
    CUDA_VISIBLE_DEVICES="${CUDA_VISIBLE_DEVICES}" python "$@"
  else
    python "$@"
  fi
}

run_python_logged() {
  local log_file="$1"
  shift
  echo "[$(date -Iseconds)] python $*" | tee -a "${log_file}"
  run_python "$@" 2>&1 | tee -a "${log_file}"
}

write_process_record() {
  local lang_label="$1"
  local total_epochs="$2"
  local stage1_ckpt="$3"
  local stage2_ckpt="$4"
  local detector_out="$5"
  local eval_jsonl="$6"
  local record_path="${EXP_PROCESS_DIR}/${lang_label}_${total_epochs}.txt"
  {
    echo "language=${lang_label}"
    echo "schedule=20+$((total_epochs - 20))"
    echo "total_epochs=${total_epochs}"
    echo "resume_epoch=20"
    echo "stage1_ckpt=${stage1_ckpt}"
    echo "stage2_ckpt=${stage2_ckpt}"
    echo "detector_output=${detector_out}"
    echo "eval_output=${eval_jsonl}"
    echo "seed=${SEED}"
    echo "n_bits=${N_BITS}"
    echo "detector_epochs=${DETECTOR_EPOCHS}"
    echo "created_at=$(date -Iseconds)"
  } > "${record_path}"
}

copy_artifact_if_exists() {
  local src="$1"
  local dst_dir="$2"
  if [[ -f "${src}" ]]; then
    cp -f "${src}" "${dst_dir}/"
  fi
}

copy_artifact_as_if_exists() {
  local src="$1"
  local dst="$2"
  if [[ -f "${src}" ]]; then
    cp -f "${src}" "${dst}"
  fi
}

need_file() {
  local path="$1"
  if [[ ! -f "${path}" ]]; then
    echo "Required file is missing: ${path}" >&2
    exit 1
  fi
}

run_java_schedule() {
  local total_epochs="$1"
  local stage2_epochs=$((total_epochs - 20))
  local dataset_dir="${JAVA_DATASET_DIR:-./datasets/compression/csn-java}"
  local dataset="csn_java"
  local lang="java"
  local stage1_prefix="${JAVA_STAGE1_PREFIX:-java_msg_restore-v4}"
  local stage2_prefix="java_bi_stealth_${total_epochs}"
  local stage1_ckpt="./ckpts/${stage1_prefix}_${SEED}_${dataset}/models_best.pt"
  local stage2_ckpt="./ckpts/${stage2_prefix}_${SEED}_${dataset}/models_best.pt"
  local detector_out="${EXP_RESULTS_DIR}/detector_eval_${dataset}_${stage2_prefix}.json"
  local run_log="${EXP_LOG_DIR}/${dataset}_${total_epochs}.log"
  local eval_jsonl="./results/${stage2_prefix}_${SEED}_${dataset}_test.jsonl"

  need_file "${stage1_ckpt}"
  echo "[Java][20 + ${stage2_epochs}] Stage-2 training -> ${stage2_prefix}"
  if [[ "${SKIP_EXISTING}" == "1" && -f "${stage2_ckpt}" ]]; then
    echo "[Java][20 + ${stage2_epochs}] Skip training: ${stage2_ckpt} exists"
  else
    run_python_logged "${run_log}" train_main.py \
      --lang="${lang}" \
      --dataset="${dataset}" \
      --dataset_dir="${dataset_dir}" \
      --n_bits="${N_BITS}" \
      --epochs="${total_epochs}" \
      --resume_epoch=20 \
      --resume_ckpt="${stage1_ckpt}" \
      --log_prefix="${stage2_prefix}" \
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
  need_file "${stage2_ckpt}"

  echo "[Java][20 + ${stage2_epochs}] Detector evaluation"
  if [[ "${SKIP_EXISTING}" == "1" && -f "${detector_out}" ]]; then
    echo "[Java][20 + ${stage2_epochs}] Skip detector eval: ${detector_out} exists"
  else
    run_python_logged "${run_log}" eval_detector.py \
      --lang "${lang}" \
      --dataset "${dataset}" \
      --dataset_dir "${dataset_dir}" \
      --n_bits "${N_BITS}" \
      --checkpoint_path "${stage2_ckpt}" \
      --seed "${SEED}" \
      --model_arch=transformer \
      --shared_encoder \
      --varmask_prob=0.5 \
      --batch_size=72 \
      --detector_hidden_dim=256 \
      --detector_lr=1e-4 \
      --detector_epochs="${DETECTOR_EPOCHS}" \
      --select_policy pareto_safe \
      --select_topk_var 8 \
      --select_topk_style 4 \
      --select_cw_margin 0.10 \
      --write_output \
      --output_path "${detector_out}"
  fi

  echo "[Java][20 + ${stage2_epochs}] Clean extraction / CodeBLEU evaluation"
  run_python_logged "${run_log}" eval_main.py \
    --checkpoint_path "${stage2_ckpt}" \
    --lang "${lang}" \
    --dataset "${dataset}" \
    --dataset_dir "${dataset_dir}" \
    --n_bits "${N_BITS}" \
    --model_arch=transformer \
    --shared_encoder \
    --select_policy pareto_safe \
    --select_topk_var 8 \
    --select_topk_style 4 \
    --select_cw_margin 0.10 \
    --select_stealth_lambda 1.2 \
    --write_output

  write_process_record "java" "${total_epochs}" "${stage1_ckpt}" "${stage2_ckpt}" "${detector_out}" "${eval_jsonl}"
  copy_artifact_as_if_exists "${stage2_ckpt}" "${EXP_CKPT_DIR}/${stage2_prefix}_models_best.pt"
  copy_artifact_if_exists "${eval_jsonl}" "${EXP_RESULTS_DIR}"
}

run_js_schedule() {
  local total_epochs="$1"
  local stage2_epochs=$((total_epochs - 20))
  local dataset_dir="${JS_DATASET_DIR:-./datasets/compression/CSN-js}"
  local dataset="csn_js"
  local lang="javascript"
  local stage1_prefix="${JS_STAGE1_PREFIX:-js_msg_restore-v4}"
  local stage2_prefix="js_bi_stealth_${total_epochs}"
  local stage1_ckpt="./ckpts/${stage1_prefix}_${SEED}_${dataset}/models_best.pt"
  local stage2_ckpt="./ckpts/${stage2_prefix}_${SEED}_${dataset}/models_best.pt"
  local detector_out="${EXP_RESULTS_DIR}/detector_eval_${dataset}_${stage2_prefix}.json"
  local run_log="${EXP_LOG_DIR}/${dataset}_${total_epochs}.log"
  local eval_jsonl="./results/${stage2_prefix}_${SEED}_${dataset}_test.jsonl"

  need_file "${stage1_ckpt}"
  echo "[JS][20 + ${stage2_epochs}] Stage-2 training -> ${stage2_prefix}"
  if [[ "${SKIP_EXISTING}" == "1" && -f "${stage2_ckpt}" ]]; then
    echo "[JS][20 + ${stage2_epochs}] Skip training: ${stage2_ckpt} exists"
  else
    run_python_logged "${run_log}" train_main.py \
      --lang="${lang}" \
      --dataset="${dataset}" \
      --dataset_dir="${dataset_dir}" \
      --n_bits="${N_BITS}" \
      --epochs="${total_epochs}" \
      --resume_epoch=20 \
      --resume_ckpt="${stage1_ckpt}" \
      --log_prefix="${stage2_prefix}" \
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
  need_file "${stage2_ckpt}"

  echo "[JS][20 + ${stage2_epochs}] Detector evaluation"
  if [[ "${SKIP_EXISTING}" == "1" && -f "${detector_out}" ]]; then
    echo "[JS][20 + ${stage2_epochs}] Skip detector eval: ${detector_out} exists"
  else
    run_python_logged "${run_log}" eval_detector.py \
      --lang "${lang}" \
      --dataset "${dataset}" \
      --dataset_dir "${dataset_dir}" \
      --n_bits "${N_BITS}" \
      --checkpoint_path "${stage2_ckpt}" \
      --seed "${SEED}" \
      --model_arch=transformer \
      --shared_encoder \
      --varmask_prob=0.35 \
      --batch_size=72 \
      --detector_hidden_dim=256 \
      --detector_lr=1e-4 \
      --detector_epochs="${DETECTOR_EPOCHS}" \
      --select_policy pareto_safe \
      --select_topk_var 12 \
      --select_topk_style 6 \
      --select_cw_margin 0.10 \
      --write_output \
      --output_path "${detector_out}"
  fi

  echo "[JS][20 + ${stage2_epochs}] Clean extraction / CodeBLEU evaluation"
  run_python_logged "${run_log}" eval_main.py \
    --checkpoint_path "${stage2_ckpt}" \
    --lang "${lang}" \
    --dataset "${dataset}" \
    --dataset_dir "${dataset_dir}" \
    --n_bits "${N_BITS}" \
    --model_arch=transformer \
    --select_policy pareto_safe \
    --select_topk_var 12 \
    --select_topk_style 6 \
    --select_cw_margin 0.10 \
    --select_stealth_lambda 1.4 \
    --shared_encoder \
    --write_output

  write_process_record "js" "${total_epochs}" "${stage1_ckpt}" "${stage2_ckpt}" "${detector_out}" "${eval_jsonl}"
  copy_artifact_as_if_exists "${stage2_ckpt}" "${EXP_CKPT_DIR}/${stage2_prefix}_models_best.pt"
  copy_artifact_if_exists "${eval_jsonl}" "${EXP_RESULTS_DIR}"
}

for lang in ${RUN_LANGS}; do
  for total_epochs in 25 30 35; do
    case "${lang}" in
      java) run_java_schedule "${total_epochs}" ;;
      js|javascript) run_js_schedule "${total_epochs}" ;;
      *) echo "Unknown RUN_LANGS entry: ${lang} (expected java or js)" >&2; exit 1 ;;
    esac
  done
done

echo "Supplemental experiments finished."
echo "Dedicated experiment folder: ${EXP_ROOT}"
echo "Detector JSON files are under ${EXP_RESULTS_DIR}/detector_eval_csn_*_bi_stealth_{25,30,35}.json"
echo "Extraction JSONL copies are under ${EXP_RESULTS_DIR}/{java,js}_bi_stealth_{25,30,35}_${SEED}_csn_*_test.jsonl"
echo "Training/evaluation logs are under ${EXP_LOG_DIR}/"
echo "Process records are under ${EXP_PROCESS_DIR}/"