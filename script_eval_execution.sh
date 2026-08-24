#!/usr/bin/env bash
# Run Execution / functional-correctness experiments on MBJP and MBJSP only.
#
# By default this script evaluates exactly these two execution benchmarks:
#   - mbjp  -> Java checkpoint: ./ckpts/java_bi_stealth_v4_42_csn_java/models_best.pt
#   - mbjsp -> JS checkpoint:   ./ckpts/js_bi_stealth-v4_42_csn_js/models_best.pt
#
# Run both:
#   bash script_eval_execution.sh 0
#
# Run one MBXP dataset only:
#   bash script_eval_execution.sh 0 mbjp ./ckpts/java_bi_stealth_v4_42_csn_java/models_best.pt
#
# Optional environment variables:
#   ACTIVATE_CONDA=0           Do not touch your current env by default; set to 1 to activate Conda.
#   TORCH_CONDA_ENV=torch112      Conda env name used only when ACTIVATE_CONDA=1.
#   PREPARE_METADATA=1           Build missing variable/transform metadata before eval.
#   REBUILD_METADATA=0           Force rebuilding metadata when set to 1.
#   N_BITS=4                     Watermark bit width.
#   MODEL_ARCH=transformer       Model architecture passed to eval_mbxp.py.
#   SHARED_ENCODER=1             Pass --shared_encoder when set to 1.
#   VAR_TRANSFORM_MODE=replace   Variable transform mode: replace or append.
#   MBJP_CKPT=...                Checkpoint for mbjp when running all.
#   MBJSP_CKPT=...               Checkpoint for mbjsp when running all.
#   MBJP_DATASET_DIR=...         Dataset dir override for mbjp.
#   MBJSP_DATASET_DIR=...        Dataset dir override for mbjsp.
#   MBJP_JDK_HOME=/path/to/jdk    JDK used by MBJP; otherwise JAVA_HOME/PATH is used.

set -euo pipefail

GPU_ID="${1:-0}"
DATASET="${2:-all}"
CHECKPOINT_ARG="${3:-}"
DATASET_DIR_ARG="${4:-}"

N_BITS="${N_BITS:-4}"
MODEL_ARCH="${MODEL_ARCH:-transformer}"
SHARED_ENCODER="${SHARED_ENCODER:-1}"
VAR_TRANSFORM_MODE="${VAR_TRANSFORM_MODE:-replace}"
PREPARE_METADATA="${PREPARE_METADATA:-1}"
REBUILD_METADATA="${REBUILD_METADATA:-0}"
ACTIVATE_CONDA="${ACTIVATE_CONDA:-0}"
TORCH_CONDA_ENV="${TORCH_CONDA_ENV:-torch112}"

LOG_DIR="./logs/execution"
mkdir -p "${LOG_DIR}"

usage() {
  cat >&2 <<'USAGE'
Usage:
  bash script_eval_execution.sh [gpu_id]
  bash script_eval_execution.sh [gpu_id] all
  bash script_eval_execution.sh [gpu_id] <mbjp|mbjsp> [checkpoint_path] [dataset_dir]

This script intentionally supports only MBJP and MBJSP execution datasets.
MBCPP is skipped because this project has no trained C/C++ checkpoint for execution.
USAGE
}

if [[ "${ACTIVATE_CONDA}" == "1" ]]; then
  if command -v conda >/dev/null 2>&1; then
    # shellcheck disable=SC1091
    source "$(conda info --base)/etc/profile.d/conda.sh"
    conda activate "${TORCH_CONDA_ENV}"
  else
    echo "[WARN] conda command not found; continuing in the current environment." >&2
  fi
fi

if [[ ! -f "parser/languages.so" ]]; then
  echo "[INFO] parser/languages.so not found; building tree-sitter languages..."
  python build_treesitter_langs.py
fi

resolve_lang() {
  case "$1" in
    mbjp) echo "java" ;;
    mbjsp) echo "javascript" ;;
    *) return 1 ;;
  esac
}

resolve_default_ckpt() {
  case "$1" in
    mbjp) echo "${MBJP_CKPT:-./ckpts/java_bi_stealth_v4_42_csn_java/models_best.pt}" ;;
    mbjsp) echo "${MBJSP_CKPT:-./ckpts/js_bi_stealth-v4_42_csn_js/models_best.pt}" ;;
    *) return 1 ;;
  esac
}

resolve_dataset_dir() {
  case "$1" in
    mbjp) echo "${MBJP_DATASET_DIR:-./datasets/mbjp}" ;;
    mbjsp) echo "${MBJSP_DATASET_DIR:-./datasets/mbjsp}" ;;
    *) return 1 ;;
  esac
}

prepare_metadata() {
  local dataset="$1"
  local dataset_dir="$2"
  local var_names_path="./datasets/variable_names_${dataset}.json"
  local feasible_path="./datasets/feasible_transform_${dataset}.json"

  if [[ "${PREPARE_METADATA}" != "1" ]]; then
    echo "[INFO] PREPARE_METADATA=0; skipping metadata preparation for ${dataset}."
    return
  fi

  if [[ "${REBUILD_METADATA}" == "1" || ! -f "${var_names_path}" ]]; then
    echo "[INFO] Building variable-name metadata for ${dataset}: ${var_names_path}"
    python collect_variable_names_jsonl.py "${dataset}" \
      --data-dir "${dataset_dir}" \
      --output-path "${var_names_path}"
  else
    echo "[INFO] Reusing variable-name metadata for ${dataset}: ${var_names_path}"
  fi

  if [[ "${REBUILD_METADATA}" == "1" || ! -f "${feasible_path}" ]]; then
    echo "[INFO] Building feasible-transform metadata for ${dataset}: ${feasible_path}"
    python collect_feasible_transforms_jsonl.py "${dataset}" \
      --data-dir "${dataset_dir}" \
      --output-dir ./datasets
  else
    echo "[INFO] Reusing feasible-transform metadata for ${dataset}: ${feasible_path}"
  fi
}

run_one() {
  local dataset="$1"
  local checkpoint_path="${2:-}"
  local dataset_dir="${3:-}"
  local lang
  lang="$(resolve_lang "${dataset}")"

  if [[ -z "${checkpoint_path}" ]]; then
    checkpoint_path="$(resolve_default_ckpt "${dataset}")"
  fi
  if [[ -z "${dataset_dir}" ]]; then
    dataset_dir="$(resolve_dataset_dir "${dataset}")"
  fi

  if [[ ! -d "${dataset_dir}" ]]; then
    echo "[ERROR] Dataset directory not found for ${dataset}: ${dataset_dir}" >&2
    exit 1
  fi

  if [[ ! -f "${checkpoint_path}" ]]; then
    echo "[ERROR] Checkpoint not found for ${dataset}: ${checkpoint_path}" >&2
    echo "        Pass it as arg 3 for single-dataset runs, or set ${dataset^^}_CKPT for all-dataset runs." >&2
    exit 1
  fi

  if [[ "${dataset}" == "mbjp" ]]; then
    if [[ -n "${MBJP_JDK_HOME:-}" ]]; then
      echo "[INFO] Using MBJP_JDK_HOME=${MBJP_JDK_HOME}"
    elif [[ -n "${JAVA_HOME:-}" ]]; then
      echo "[INFO] Using JAVA_HOME=${JAVA_HOME} for MBJP."
    else
      echo "[INFO] MBJP_JDK_HOME/JAVA_HOME not set; benchmark_mbxp.py will use javac/java from PATH."
    fi
  fi

  prepare_metadata "${dataset}" "${dataset_dir}"

  local log_path="${LOG_DIR}/${dataset}_$(date +%Y%m%d_%H%M%S).log"
  local cmd=(
    python eval_mbxp.py
    --checkpoint_path "${checkpoint_path}"
    --lang "${lang}"
    --dataset "${dataset}"
    --dataset_dir "${dataset_dir}"
    --n_bits "${N_BITS}"
    --model_arch "${MODEL_ARCH}"
    --var_transform_mode "${VAR_TRANSFORM_MODE}"
  )

  if [[ "${SHARED_ENCODER}" == "1" ]]; then
    cmd+=(--shared_encoder)
  fi

  echo "[INFO] Execution experiment"
  echo "  GPU:        ${GPU_ID}"
  echo "  dataset:    ${dataset} (${lang})"
  echo "  data dir:   ${dataset_dir}"
  echo "  checkpoint: ${checkpoint_path}"
  echo "  log:        ${log_path}"
  echo "[INFO] Running: CUDA_VISIBLE_DEVICES=${GPU_ID} ${cmd[*]}"

  CUDA_VISIBLE_DEVICES="${GPU_ID}" "${cmd[@]}" 2>&1 | tee "${log_path}"
}

case "${DATASET}" in
  all)
    if [[ -n "${CHECKPOINT_ARG}" || -n "${DATASET_DIR_ARG}" ]]; then
      echo "[ERROR] checkpoint_path/dataset_dir positional args are only supported for single-dataset runs." >&2
      usage
      exit 1
    fi
    for mbxp_dataset in mbjp mbjsp; do
      run_one "${mbxp_dataset}"
    done
    ;;
  mbjp|mbjsp)
    run_one "${DATASET}" "${CHECKPOINT_ARG}" "${DATASET_DIR_ARG}"
    ;;
  *)
    echo "[ERROR] Unknown execution dataset: ${DATASET}" >&2
    usage
    exit 1
    ;;
esac