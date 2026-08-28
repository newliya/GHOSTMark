GHOSTMark
=========

GHOSTMark is a source-code watermarking framework developed on top of SrcMarker.
It keeps the dual-channel watermarking design of SrcMarker, including variable
substitution and code transformations, while extending the framework with
additional mechanisms for candidate selection, watermark recovery, stealthiness,
robustness, and detectability evaluation.

This repository contains the implementation used for GHOSTMark experiments.

Original project:
https://github.com/YBRua/SrcMarker

Original paper:
B. Yang, W. Li, L. Xiang, and B. Li,
"SrcMarker: Dual-Channel Source Code Watermarking via Scalable Code Transformations,"
2024 IEEE Symposium on Security and Privacy (SP), 2024.
DOI: 10.1109/SP54263.2024.00097


1. Overview
-----------

GHOSTMark is built upon the open-source implementation of SrcMarker. The main
extensions in this repository include:

- RNNS-style variable candidate retrieval based on CodeBERT representations.
  Candidate variable names are retrieved according to semantic distance and
  identifier-length constraints before watermark embedding.

- ALERT-style candidate validation and filtering for variable substitution.

- A two-stage training strategy. The first stage can emphasize watermark-message
  recovery, while the second stage supports fine-tuning for stealthiness and
  robustness from a previously trained checkpoint.

- Additional training objectives for message recovery and representation
  alignment, including optional message-level prediction, redundant codeword
  supervision, feature/distribution alignment, robustness regularization, and
  selector regularization.

- Dedicated watermark detectability evaluation using lightweight TF-IDF +
  Logistic Regression and CodeBERT + Logistic Regression detectors.

- Evaluation scripts for watermark extraction, robustness, re-watermarking,
  de-watermarking, MBXP functional testing, and ablation studies.


2. Repository Structure
-----------------------

Main files and directories include:

  train_main.py
      Main entry point for watermark-model training.

  eval_main.py
      Main watermark evaluation script.

  eval_detector.py
      General detector evaluation utilities.

  eval_ghostmark_detector.py
      Detectability evaluation for original/watermarked code pairs.

  rnns_retriever.py
      RNNS-style variable candidate retriever using CodeBERT embeddings.

  alert_candidate_utils.py
      Utilities for validating and filtering variable candidates.

  code_transform_provider.py
      Interface for applying source-code transformations.

  collect_variable_names_jsonl.py
      Collects candidate variable names from datasets.

  collect_feasible_transforms_jsonl.py
      Collects feasible code transformations for each source-code sample.

  models/
      Model components used by the watermark encoder, decoder, selector,
      approximator, and related modules.

  trainers/
      Training procedures and optimization logic.

  data_processing/
      Dataset processing, vocabulary, collation, and data-instance utilities.

  mutable_tree/
      MutableAST-based source-code transformations inherited/adapted from
      SrcMarker.

  natgen_transformer/
      NatGen transformation implementations used by the framework.

  ropgen_transform/
      RopGen transformation implementations used by the framework.

  metrics/
      Evaluation metrics and related utilities.

  mbxp/
      MBXP-related source files used for functional evaluation.


3. Environment
--------------

The implementation follows the environment of SrcMarker. Python 3.10 is
recommended.

Main dependencies include:

  - Python 3.10
  - PyTorch
  - tree-sitter (0.20 or 0.21 is recommended for compatibility)
  - Hugging Face Transformers
  - NumPy
  - scikit-learn
  - tqdm
  - inflection
  - sctokenizer

Example installation:

  pip install torch transformers numpy scikit-learn tqdm inflection sctokenizer
  pip install "tree-sitter>=0.20,<0.22"

Some transformation pipelines may require additional tools such as SrcML.


4. Tree-sitter Parsers
----------------------

GHOSTMark uses tree-sitter for parsing, syntax checking, MutableAST
transformations, and related processing.

The parser source repositories and compiled parser files are not included in
this repository. Please follow the parser-building procedure provided by the
original SrcMarker project:

https://github.com/YBRua/SrcMarker

After preparing the required tree-sitter language repositories, run:

  python build_treesitter_langs.py ./tree-sitter

The generated parser should be available to the project at the expected parser
path.


5. CodeBERT
-----------

The RNNS-style candidate retriever uses CodeBERT to encode variable names.
The CodeBERT model files are not included in this repository.

You can either place the model under:

  ./codebert

or specify a local model directory with:

  export BIST_CODEBERT_PATH=/path/to/codebert

The default base model is:

  microsoft/codebert-base


6. Datasets
-----------

Large datasets are not included in this repository.

The implementation is designed to work with the datasets used by SrcMarker,
including CodeSearchNet and MBXP-derived evaluation data. Please refer to the
SrcMarker repository for the original dataset acquisition and preprocessing
instructions:

https://github.com/YBRua/SrcMarker

For CodeSearchNet, the expected structure is similar to:

  datasets/
    csn_java/
      train.jsonl
      valid.jsonl
      test.jsonl
    csn_js/
      train.jsonl
      valid.jsonl
      test.jsonl

Before training, collect variable names and feasible transformations, for
example:

  python collect_variable_names_jsonl.py csn_java
  python collect_feasible_transforms_jsonl.py csn_java

The same preprocessing can be performed for other supported datasets.


7. Training
-----------

The main training entry point is train_main.py.

A basic Transformer example is:

  python train_main.py \
      --lang java \
      --dataset csn_java \
      --dataset_dir ./datasets/csn_java \
      --n_bits 4 \
      --epochs 25 \
      --batch_size 64 \
      --model_arch transformer \
      --shared_encoder \
      --seed 42

GHOSTMark also provides options for two-stage training and additional objectives.
Useful arguments include:

  --stage1_message_first
  --resume_ckpt <checkpoint_path>
  --resume_epoch <epoch>
  --use_message_head
  --message_loss_weight <weight>
  --cw_n_bits <length>
  --cw_lambda <weight>
  --cw_align_lambda <weight>
  --adv_lambda <weight>
  --undetect_lambda <weight>
  --coral_lambda <weight>
  --mean_align_lambda <weight>
  --norm_align_lambda <weight>
  --residual_center_lambda <weight>
  --mmd_lambda <weight>
  --sim_lambda <weight>
  --rob_lambda <weight>
  --sparse_lambda <weight>

Please check parse_args() in train_main.py for the complete set of training
options and their default values.

Model checkpoints are normally stored under ./ckpts. Checkpoints are not
included in this public repository.


8. Evaluation
-------------

The main watermark evaluation entry point is eval_main.py.

Example:

  python eval_main.py \
      --checkpoint_path /path/to/models_best.pt \
      --lang java \
      --dataset csn_java \
      --dataset_dir ./datasets/csn_java \
      --n_bits 4 \
      --model_arch transformer \
      --shared_encoder

Additional evaluation scripts are provided for robustness, MBXP functional
correctness, re-watermarking, de-watermarking, detector evaluation, and
ablation experiments.


9. Detectability Evaluation
---------------------------

GHOSTMark provides eval_ghostmark_detector.py to evaluate whether a classifier
can distinguish original code from watermarked code.

The input JSONL file should contain paired fields such as:

  original_string
  after_watermark

TF-IDF detector example:

  python eval_ghostmark_detector.py \
      --jsonl /path/to/pairs.jsonl \
      --method GHOSTMark \
      --dataset CSN-Java \
      --detector tfidf

CodeBERT detector example:

  python eval_ghostmark_detector.py \
      --jsonl /path/to/pairs.jsonl \
      --method GHOSTMark \
      --dataset CSN-Java \
      --detector codebert \
      --codebert_path /path/to/codebert

The detector reports Accuracy, F1 score, and ROC-AUC.


10. Notes on Reproducibility
----------------------------

To keep the public repository lightweight, the following files are not
included:

  - datasets
  - model checkpoints
  - experiment logs
  - generated result files
  - local CodeBERT model files
  - compiled tree-sitter artifacts
  - local shell scripts

Please prepare these resources locally before running the corresponding
experiments.


11. Acknowledgement
-------------------

GHOSTMark is developed based on SrcMarker:

  https://github.com/YBRua/SrcMarker

We thank the authors of SrcMarker for releasing their implementation. Portions
of the data-processing pipeline, training/evaluation framework, MutableAST
transformations, and supporting utilities in this repository originate from or
are adapted from SrcMarker.

The repository also contains/adapts transformation components associated with
NatGen and RopGen, following the dependency structure of SrcMarker. Please cite
the corresponding original works when using those components.


12. Citation
------------

If you use the SrcMarker-derived components of this repository, please cite the
original SrcMarker paper:

@inproceedings{yang2024srcmarker,
    author    = {B. Yang and W. Li and L. Xiang and B. Li},
    title     = {SrcMarker: Dual-Channel Source Code Watermarking via Scalable Code Transformations},
    booktitle = {2024 IEEE Symposium on Security and Privacy (SP)},
    publisher = {IEEE},
    year      = {2024},
    doi       = {10.1109/SP54263.2024.00097}
}

A citation entry for GHOSTMark can be added here after the corresponding paper
or technical report is publicly available.


13. License
-----------

This repository contains code derived from SrcMarker, which is distributed
under the MIT License. The original copyright and license notice are retained
in the LICENSE file. Please also respect the licenses of third-party components
and datasets used by this project.
