#!/usr/bin/env bash
set -euo pipefail

echo "============================================================"
echo "[AUTO] JS VarOnly"
echo "============================================================"
bash ./scripts/ablation/eval_one.sh js var_only \
  ./ckpts/js_ab_var_only_v1_42_csn_js/models_best.pt

echo "============================================================"
echo "[AUTO] JS StyleOnly"
echo "============================================================"
bash ./scripts/ablation/eval_one.sh js style_only \
  ./ckpts/js_ab_style_only_v1_42_csn_js/models_best.pt

echo "============================================================"
echo "[AUTO] Java Single-stage"
echo "============================================================"
bash ./scripts/ablation/eval_one.sh java single_stage \
  ./ckpts/java_ab_single_stage_v1_42_csn_java/models_best.pt

echo "============================================================"
echo "[AUTO] JS Single-stage"
echo "============================================================"
bash ./scripts/ablation/eval_one.sh js single_stage \
  ./ckpts/js_ab_single_stage_v1_42_csn_js/models_best.pt

echo "============================================================"
echo "[AUTO DONE] Requested ablation evaluations finished."
echo "============================================================"