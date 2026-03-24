import math
import os
from pathlib import Path
import torch
import torch.nn as nn
from transformers import RobertaModel


class CodeBertEncoder(nn.Module):
    def __init__(self, hidden_size: int = 512) -> None:
        super().__init__()
        model_path = self._resolve_model_source()
        self.codebert = RobertaModel.from_pretrained(model_path, local_files_only=True)
        self.linear = nn.Linear(768, hidden_size)
        self.act1 = nn.ReLU()

    @staticmethod
    def _normalize_path(path_str: str) -> str:
        expanded = os.path.expanduser(path_str)
        if os.path.isdir(expanded):
            return expanded
        if len(expanded) >= 3 and expanded[1:3] in {":\\", ":/"}:
            drive = expanded[0].lower()
            rest = expanded[3:].replace("\\", "/")
            wsl_path = f"/mnt/{drive}/{rest}"
            if os.path.isdir(wsl_path):
                return wsl_path
        return expanded

    def _resolve_model_source(self) -> str:
        env_model_path = os.getenv("BIST_CODEBERT_PATH")
        repo_codebert_dir = str(Path(__file__).resolve().parents[1] / "codebert")
        candidate_paths = [
            env_model_path,
            "./codebert",
            repo_codebert_dir,
            "/mnt/d/lfw/Src/bist_first/codebert",
        ]
        for path_str in candidate_paths:
            if not path_str:
                continue
            normalized = self._normalize_path(path_str)
            if os.path.isdir(normalized):
                return normalized
        raise FileNotFoundError(
            "CodeBertEncoder cannot find local CodeBERT files. "
            "Set BIST_CODEBERT_PATH to your local model directory "
            f"(searched: {[p for p in candidate_paths if p]})."
        )
    
    def forward(
        self, x: torch.Tensor, lengths: torch.Tensor, src_key_padding_mask: torch.Tensor
    ):
        # attention_mask: 1 if not mask; 0 if mask
        # last_hidden_state: B, L, H
        feature = self.codebert(input_ids=x, attention_mask=src_key_padding_mask)[0]
        # pooled = torch.mean(feature, dim=1)  # B, H
        clss = feature[:, 0, :]  # B, H

        return self.act1(self.linear(clss))
