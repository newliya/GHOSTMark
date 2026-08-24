#!/usr/bin/env bash
set -euo pipefail

# Run full CSN two-stage training by delegating to the per-language runners.
#
# Default:
#   bash full.sh
#
# Optional knobs:
#   RUN_LANGS="js java"              Languages to run: js, java, or both.
#   JAVA_DATASET_DIR=./datasets/csn_java
#   JS_DATASET_DIR=./datasets/csn_js
#   RESUME_EXISTING=1             Skip completed Stage 1/2 checkpoints when rerunning.
#
# The delegated scripts train Stage 1 for 20 epochs, then resume Stage 2
# from epoch 20 and stop at epoch 25, so Stage 2 runs for 5 epochs.

RUN_LANGS="${RUN_LANGS:-js java}"
JAVA_DATASET_DIR="${JAVA_DATASET_DIR:-./datasets/csn_java}"
JS_DATASET_DIR="${JS_DATASET_DIR:-./datasets/csn_js}"

mkdir -p logs results

run_java() {
  echo "[full.sh] Running Java full CSN training: ${JAVA_DATASET_DIR}"
  bash script_train_two_stage_java.sh "${JAVA_DATASET_DIR}"
}

run_js() {
  echo "[full.sh] Running JavaScript full CSN training: ${JS_DATASET_DIR}"
  bash script_train_two_stage_js.sh "${JS_DATASET_DIR}"
}

for lang in ${RUN_LANGS}; do
  case "${lang}" in
    java)
      run_java
      ;;
    js|javascript)
      run_js
      ;;
    *)
      echo "Unknown RUN_LANGS entry: ${lang} (expected java or js)" >&2
      exit 1
      ;;
  esac
done

echo "[full.sh] Full CSN training finished."