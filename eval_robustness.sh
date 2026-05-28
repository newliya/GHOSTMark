#!/usr/bin/env bash
set -euo pipefail

# Run robustness evaluation (Table-6 style) for CSN-Java and CSN-JS.
#
# Usage:
#   bash eval_robustness.sh [gpu_id] [java_ckpt] [js_ckpt] [java_dataset_dir] [js_dataset_dir]
#
# Defaults are the stage-2 checkpoints produced by:
#   - script_train_two_stage_java.sh
#   - script_train_two_stage_js.sh
#
# Example (run both languages directly):
#   bash eval_robustness.sh

GPU_ID="${1:-0}"
JAVA_CKPT="${2:-./ckpts/java_bi_stealth_v4_42_csn_java/models_best.pt}"
JS_CKPT="${3:-./ckpts/js_bi_stealth-v4_42_csn_js/models_best.pt}"
JAVA_DATASET_DIR="${4:-./datasets/compression/csn-java}"
JS_DATASET_DIR="${5:-./datasets/compression/CSN-js}"

N_BITS=4
MODEL_ARCH=transformer
COMMON_ARGS=(--n_bits "${N_BITS}" --model_arch="${MODEL_ARCH}" --shared_encoder --write_output)

run_eval() {
  local lang="$1"
  local dataset="$2"
  local dataset_dir="$3"
  local ckpt="$4"

  if [[ ! -f "${ckpt}" ]]; then
    echo "Checkpoint not found: ${ckpt}"
    exit 1
  fi

  echo "=========================================="
  echo "GPU         : ${GPU_ID}"
  echo "Dataset     : ${dataset}"
  echo "Language    : ${lang}"
  echo "Dataset dir : ${dataset_dir}"
  echo "Checkpoint  : ${ckpt}"
  echo "=========================================="

  # No attack
  echo "[${dataset}] No Attack"
  CUDA_VISIBLE_DEVICES="${GPU_ID}" python eval_main.py \
    --checkpoint_path "${ckpt}" \
    --lang "${lang}" \
    --dataset "${dataset}" \
    --dataset_dir "${dataset_dir}" \
    "${COMMON_ARGS[@]}"

  # Random code transformation attack: T@1/T@2/T@3
  for n_trans in 1 2 3; do
    echo "[${dataset}] T@${n_trans}"
    CUDA_VISIBLE_DEVICES="${GPU_ID}" python eval_main.py \
      --checkpoint_path "${ckpt}" \
      --lang "${lang}" \
      --dataset "${dataset}" \
      --dataset_dir "${dataset_dir}" \
      --trans_adv \
      --n_trans_adv "${n_trans}" \
      "${COMMON_ARGS[@]}"
  done

  # Random variable substitution attack: V@25/V@50/V@75/V@100
  for prop in 0.25 0.50 0.75 1.00; do
    pct=$(python - <<PY
p=float("${prop}")
print(int(round(p*100)))
PY
)
    echo "[${dataset}] V@${pct}%"
    CUDA_VISIBLE_DEVICES="${GPU_ID}" python eval_main.py \
      --checkpoint_path "${ckpt}" \
      --lang "${lang}" \
      --dataset "${dataset}" \
      --dataset_dir "${dataset_dir}" \
      --var_adv \
      --var_adv_proportion "${prop}" \
      "${COMMON_ARGS[@]}"
  done

  # Dual-channel adversary (table row: Dual Ch.)
  echo "[${dataset}] Dual Ch."
  CUDA_VISIBLE_DEVICES="${GPU_ID}" python eval_main.py \
    --checkpoint_path "${ckpt}" \
    --lang "${lang}" \
    --dataset "${dataset}" \
    --dataset_dir "${dataset_dir}" \
    --all_adv \
    "${COMMON_ARGS[@]}"
}

run_eval "java" "csn_java" "${JAVA_DATASET_DIR}" "${JAVA_CKPT}"
run_eval "javascript" "csn_js" "${JS_DATASET_DIR}" "${JS_CKPT}"

echo "Done. Robustness evaluation finished for CSN-Java and CSN-JS."