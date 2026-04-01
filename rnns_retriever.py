from __future__ import annotations

from dataclasses import dataclass
import os
from pathlib import Path
from typing import Dict, Iterable, List, Optional, Sequence, Tuple

import numpy as np
import torch
from transformers import RobertaModel, RobertaTokenizer

from alert_candidate_utils import is_valid_variable_name


@dataclass
class RNNSRetrieverConfig:
    base_model: str = "microsoft/codebert-base"
    local_model_path: Optional[str] = None
    local_files_only: bool = True
    block_size: int = 64
    min_distance: float = 0.0
    max_distance: float = 0.15
    max_length_diff: int = 3
    top_m: int = 64
    diversify_bins: int = 1
    encode_batch_size: int = 256
    device: Optional[str] = None


class RNNSRetriever:
    """RNNS-style candidate retriever used as a candidate recall stage.

    This class intentionally keeps only RNNS retriever capabilities:
    1) build a variable pool from corpus names
    2) encode names with a base MLM encoder
    3) retrieve nearest neighbors with distance + length constraints

    It does *not* include the iterative victim-query attack loop.
    """

    def __init__(self, config: Optional[RNNSRetrieverConfig] = None):
        self.config = config or RNNSRetrieverConfig()
        self.device = self.config.device or ("cuda" if torch.cuda.is_available() else "cpu")

        model_path, local_files_only = self._resolve_model_source()
        self.tokenizer = RobertaTokenizer.from_pretrained(
            model_path,
            local_files_only=local_files_only,
        )
        # We only need encoder representations for variable names.
        # Loading RobertaModel avoids MLM-head mismatch warnings when
        # local checkpoints were saved without lm_head parameters.
        self.model = RobertaModel.from_pretrained(
            model_path,
            local_files_only=local_files_only,
        )
        self.model.to(self.device)
        self.model.eval()

        self.pool_names: List[str] = []
        self.pool_embs: Optional[np.ndarray] = None
        self.pool_embs_norm: Optional[np.ndarray] = None
        self._name_emb_cache: Dict[str, np.ndarray] = {}
        self._raw_retrieval_cache: Dict[Tuple[str, str, float, float, int, int], List[str]] = {}

    def _normalize_path(self, path_str: str) -> str:
        if not path_str:
            return path_str
        expanded = os.path.expanduser(path_str)
        if os.path.isdir(expanded):
            return expanded

        # Support Windows absolute paths when running under WSL/Linux.
        if len(expanded) >= 3 and expanded[1:3] in {":\\", ":/"}:
            drive = expanded[0].lower()
            rest = expanded[3:].replace("\\", "/")
            wsl_path = f"/mnt/{drive}/{rest}"
            if os.path.isdir(wsl_path):
                return wsl_path
        return expanded

    def _resolve_model_source(self) -> Tuple[str, bool]:
        repo_codebert_dir = str(Path(__file__).resolve().parent / "codebert")
        env_model_path = os.getenv("BIST_CODEBERT_PATH")

        candidate_paths = [
            self.config.local_model_path,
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
                return normalized, True

        if self.config.local_files_only:
            searched = [p for p in candidate_paths if p]
            raise FileNotFoundError(
                "RNNSRetriever cannot find local CodeBERT files. "
                "Set BIST_CODEBERT_PATH to your local model directory "
                f"(searched: {searched})."
            )
        return self.config.base_model, False

    def encode_variable_name(self, name: str) -> np.ndarray:
        if name in self._name_emb_cache:
            return self._name_emb_cache[name]

        sub_words = self.tokenizer.tokenize(name)
        sub_words = [self.tokenizer.cls_token] + sub_words[: self.config.block_size - 2] + [
            self.tokenizer.sep_token
        ]
        input_ids = torch.tensor([self.tokenizer.convert_tokens_to_ids(sub_words)], device=self.device)
        with torch.no_grad():
            embeddings = self.model(input_ids)[0][0][1:-1]
            if embeddings.shape[0] == 0:
                emb = np.zeros(self.model.config.hidden_size, dtype=np.float32)
            else:
                emb = torch.mean(embeddings, dim=0).detach().cpu().numpy()

        self._name_emb_cache[name] = emb
        return emb

    def _encode_variable_names(self, names: Sequence[str]) -> List[np.ndarray]:
        if len(names) == 0:
            return []

        batch_size = max(1, int(self.config.encode_batch_size))
        all_embs: List[np.ndarray] = []
        for start in range(0, len(names), batch_size):
            chunk = names[start : start + batch_size]
            encoded = self.tokenizer(
                list(chunk),
                add_special_tokens=True,
                truncation=True,
                max_length=self.config.block_size,
                padding=True,
                return_tensors="pt",
            )
            input_ids = encoded["input_ids"].to(self.device)
            attention_mask = encoded["attention_mask"].to(self.device)

            with torch.no_grad():
                hidden = self.model(input_ids=input_ids, attention_mask=attention_mask)[0]

            # Exclude [CLS] and [SEP], and ignore paddings.
            token_mask = attention_mask.bool()
            lengths = attention_mask.sum(dim=1)
            for i in range(token_mask.shape[0]):
                if lengths[i] > 0:
                    token_mask[i, 0] = False
                if lengths[i] > 1:
                    token_mask[i, lengths[i] - 1] = False

            token_mask_f = token_mask.unsqueeze(-1).float()
            token_sum = (hidden * token_mask_f).sum(dim=1)
            token_cnt = token_mask_f.sum(dim=1).clamp(min=1.0)
            pooled = (token_sum / token_cnt).detach().cpu().numpy()

            for name, emb in zip(chunk, pooled):
                self._name_emb_cache[name] = emb
                all_embs.append(emb)
        return all_embs

    def build_variable_pool(self, names: Iterable[str], lang: str) -> Tuple[List[str], np.ndarray]:
        deduped: List[str] = []
        seen = set()
        for name in names:
            if name in seen:
                continue
            if not is_valid_variable_name(name, lang=lang):
                continue
            seen.add(name)
            deduped.append(name)

        embs = self._encode_variable_names(deduped)
        self.pool_names = deduped
        self.pool_embs = np.array(embs, dtype=np.float32) if embs else np.zeros((0, 0), dtype=np.float32)
        if len(self.pool_embs) > 0:
            norms = np.linalg.norm(self.pool_embs, axis=1, keepdims=True)
            self.pool_embs_norm = self.pool_embs / np.clip(norms, 1e-12, None)
        else:
            self.pool_embs_norm = np.zeros((0, 0), dtype=np.float32)
        self._raw_retrieval_cache.clear()
        return self.pool_names, self.pool_embs

    def retrieve_topm(
        self,
        tgt_word: str,
        lang: str,
        existing_names: Optional[Sequence[str]] = None,
        top_m: Optional[int] = None,
        min_distance: Optional[float] = None,
        max_distance: Optional[float] = None,
        max_length_diff: Optional[int] = None,
        diversify_bins: Optional[int] = None,
    ) -> List[str]:
        if self.pool_embs is None or self.pool_embs_norm is None or len(self.pool_names) == 0:
            return []

        top_m = top_m if top_m is not None else self.config.top_m
        min_distance = min_distance if min_distance is not None else self.config.min_distance
        max_distance = max_distance if max_distance is not None else self.config.max_distance
        max_length_diff = max_length_diff if max_length_diff is not None else self.config.max_length_diff
        diversify_bins = diversify_bins if diversify_bins is not None else self.config.diversify_bins

        if max_distance <= min_distance:
            return []

        cache_key = (
            tgt_word,
            lang,
            float(min_distance),
            float(max_distance),
            int(max_length_diff),
            int(max(1, diversify_bins)),
        )
        if cache_key in self._raw_retrieval_cache:
            raw_candidates = self._raw_retrieval_cache[cache_key]
        else:
            tgt_emb = self.encode_variable_name(tgt_word)
            tgt_norm = np.linalg.norm(tgt_emb)
            if tgt_norm <= 1e-12:
                return []
            tgt_emb_norm = tgt_emb / tgt_norm
            similarities = np.dot(self.pool_embs_norm, tgt_emb_norm)
            distances = 1 - similarities
            order = np.argsort(distances)

            raw_pairs: List[Tuple[str, float]] = []
            cache_cap = max(self.config.top_m * 8, 512)
            for idx in order:
                name = self.pool_names[int(idx)]
                if name == tgt_word:
                    continue
                dist = float(distances[int(idx)])
                if dist >= max_distance:
                    break
                if dist < min_distance:
                    continue
                if len(name) > len(tgt_word) + max_length_diff:
                    continue
                if not is_valid_variable_name(name, lang=lang):
                    continue
                raw_pairs.append((name, dist))
                if len(raw_pairs) >= cache_cap:
                    break

            raw_candidates = [name for name, _ in raw_pairs]
            if diversify_bins and diversify_bins > 1 and len(raw_candidates) > top_m:
                # Select candidates from multiple distance buckets to improve
                # separability while keeping deterministic ordering.
                ordered = [name for name, _ in sorted(raw_pairs, key=lambda x: x[1])]
                bins = np.array_split(np.array(ordered, dtype=object), diversify_bins)
                per_bin = max(1, top_m // diversify_bins)
                diversified: List[str] = []
                for bucket in bins:
                    for name in bucket[:per_bin]:
                        diversified.append(str(name))
                        if len(diversified) >= top_m:
                            break
                    if len(diversified) >= top_m:
                        break
                if len(diversified) < top_m:
                    seen = set(diversified)
                    for name in ordered:
                        if name in seen:
                            continue
                        diversified.append(name)
                        if len(diversified) >= top_m:
                            break
                raw_candidates = diversified
            self._raw_retrieval_cache[cache_key] = raw_candidates

        blocked = set(existing_names or [])
        if len(blocked) == 0:
            return raw_candidates[:top_m]
        filtered = [cand for cand in raw_candidates if cand not in blocked]
        return filtered[:top_m]