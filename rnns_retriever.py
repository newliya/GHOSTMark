from __future__ import annotations

from dataclasses import dataclass
from typing import Dict, Iterable, List, Optional, Sequence, Tuple

import numpy as np
import torch
from sklearn.metrics.pairwise import cosine_similarity
from transformers import RobertaForMaskedLM, RobertaTokenizer

from alert_candidate_utils import is_valid_variable_name


@dataclass
class RNNSRetrieverConfig:
    base_model: str = "microsoft/codebert-base"
    block_size: int = 64
    max_distance: float = 0.15
    max_length_diff: int = 3
    top_m: int = 64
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
        self.tokenizer = RobertaTokenizer.from_pretrained(self.config.base_model)
        self.model = RobertaForMaskedLM.from_pretrained(self.config.base_model)
        self.model.to(self.device)
        self.model.eval()

        self.pool_names: List[str] = []
        self.pool_embs: Optional[np.ndarray] = None
        self._name_emb_cache: Dict[str, np.ndarray] = {}

    def encode_variable_name(self, name: str) -> np.ndarray:
        if name in self._name_emb_cache:
            return self._name_emb_cache[name]

        sub_words = self.tokenizer.tokenize(name)
        sub_words = [self.tokenizer.cls_token] + sub_words[: self.config.block_size - 2] + [
            self.tokenizer.sep_token
        ]
        input_ids = torch.tensor([self.tokenizer.convert_tokens_to_ids(sub_words)], device=self.device)
        with torch.no_grad():
            embeddings = self.model.roberta(input_ids)[0][0][1:-1]
            if embeddings.shape[0] == 0:
                emb = np.zeros(self.model.config.hidden_size, dtype=np.float32)
            else:
                emb = torch.mean(embeddings, dim=0).detach().cpu().numpy()

        self._name_emb_cache[name] = emb
        return emb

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

        embs = [self.encode_variable_name(name) for name in deduped]
        self.pool_names = deduped
        self.pool_embs = np.array(embs, dtype=np.float32) if embs else np.zeros((0, 0), dtype=np.float32)
        return self.pool_names, self.pool_embs

    def retrieve_topm(
        self,
        tgt_word: str,
        lang: str,
        existing_names: Optional[Sequence[str]] = None,
        top_m: Optional[int] = None,
        max_distance: Optional[float] = None,
        max_length_diff: Optional[int] = None,
    ) -> List[str]:
        if self.pool_embs is None or len(self.pool_names) == 0:
            return []

        top_m = top_m if top_m is not None else self.config.top_m
        max_distance = max_distance if max_distance is not None else self.config.max_distance
        max_length_diff = max_length_diff if max_length_diff is not None else self.config.max_length_diff

        tgt_emb = self.encode_variable_name(tgt_word)
        distances = 1 - cosine_similarity(self.pool_embs, np.array([tgt_emb], dtype=np.float32)).reshape(-1)
        order = np.argsort(distances)

        blocked = set(existing_names or [])
        candidates: List[str] = []
        for idx in order:
            name = self.pool_names[int(idx)]
            if name == tgt_word or name in blocked:
                continue
            if distances[int(idx)] >= max_distance:
                continue
            if len(name) > len(tgt_word) + max_length_diff:
                continue
            if not is_valid_variable_name(name, lang=lang):
                continue
            candidates.append(name)
            if len(candidates) >= top_m:
                break

        return candidates