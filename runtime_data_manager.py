import json
import hashlib
import os
import logging
import random
from transformers import RobertaTokenizer
from copy import deepcopy
from typing import List, Tuple, Dict, Optional
import torch

from code_tokenizer import CodeTokenizer
from code_transform_provider import CodeTransformProvider
from data_processing import (
    DataInstance,
    TokenIdCollator,
    TokenIdCollatorCodeBert,
    CodeVocab,
)
from ropgen_transform.py.var_name_style import normalize_name
from alert_candidate_utils import (
    generate_alert_style_candidates,
    is_valid_substitue,
    rerank_alert_style_candidates,
)
from rnns_retriever import RNNSRetriever, RNNSRetrieverConfig

logger = logging.getLogger(__name__)


class InMemoryJitRuntimeDataManager:
    def __init__(
        self,
        transform_computer: CodeTransformProvider,
        original_instances: List[DataInstance],
        lang: str = "c",
    ):
        self.original_instances = {
            instance.id: instance for instance in original_instances
        }
        self.lang = lang
        self.vocab: CodeVocab = None
        self.transform_mask: Dict = None
        self.all_varnames: List[str] = None
        self.varnames_per_file: Dict = None

        self.code_tokenizer = CodeTokenizer(lang=lang)
        self.collator = TokenIdCollator()

        self.transform_computer = transform_computer
        self.all_transform_keys = self.transform_computer.get_transform_keys()
        self.transform_key_to_idx = {
            k: i for i, k in enumerate(self.all_transform_keys)
        }

        self.transformed_instances = dict()

        self.tokenizer: RobertaTokenizer = None
        self._alert_candidate_cache: Dict[str, Dict[str, List[str]]] = {}
        self.rnns_retriever: Optional[RNNSRetriever] = None
        self.var_candidate_mode = os.getenv("BIST_VAR_CAND_MODE", "soft_prior").lower()
        self.var_candidate_prior_beta = float(os.getenv("BIST_VAR_PRIOR_BETA", "2.0"))
        self.var_candidate_min_size = int(os.getenv("BIST_VAR_CAND_MIN", "8"))
        self.var_candidate_mid_size = int(os.getenv("BIST_VAR_CAND_MID", "20"))
        self.var_candidate_keep_ratio = float(os.getenv("BIST_VAR_KEEP_RATIO", "1.0"))
        self.var_candidate_keep_ratio_java = float(
            os.getenv("BIST_VAR_KEEP_RATIO_JAVA", "0.35")
        )
        self.var_candidate_keep_ratio_js = float(
            os.getenv("BIST_VAR_KEEP_RATIO_JS", "0.6")
        )
        self.var_candidate_key_salt = os.getenv("BIST_VAR_KEY_SALT", "wm-key")
        # Java transform curation to reduce high-exposure / high-failure patterns.
        self.java_transform_blacklist = {
            "ConditionTransformer.switch",
            "InfiniteLoopTransformer.literal_true",
            "IfBlockSwapTransformer.normal",
            "VarDeclLocationTransformer.block_start",
        }
        self.java_transform_pair_blacklist = {
            frozenset(("LoopTransformer.for_loop", "InfiniteLoopTransformer.literal_true")),
            frozenset(("CompoundIfTransformer.if_compound", "ConditionTransformer.switch")),
            frozenset(("VarDeclLocationTransformer.block_start", "VarInitTransformer.split")),
        }
        self._jit_error_signatures = set()
        self._jit_error_count = 0
        self._jit_error_log_limit = 20

    def _language_keep_ratio(self) -> float:
        if self.lang == "java":
            return self.var_candidate_keep_ratio_java
        if self.lang in {"javascript", "js"}:
            return self.var_candidate_keep_ratio_js
        return self.var_candidate_keep_ratio

    def _filter_candidates_by_lang(
        self, instance_id: str, candidates: List[str]
    ) -> List[str]:
        if len(candidates) <= 1:
            return candidates
        keep_ratio = max(0.0, min(1.0, self._language_keep_ratio()))
        if keep_ratio >= 1.0:
            return candidates
        keep_n = max(1, int(round(len(candidates) * keep_ratio)))
        # Key-conditioned deterministic shuffle to reduce global embedding regularity.
        digest = hashlib.sha256(
            f"{self.var_candidate_key_salt}:{self.lang}:{instance_id}".encode("utf-8")
        ).hexdigest()
        seed = int(digest[:8], 16)
        rng = random.Random(seed)
        copied = list(candidates)
        rng.shuffle(copied)
        return copied[:keep_n]
    
    def get_transform_keys(self):
        return self.all_transform_keys

    def get_transform_capacity(self):
        return len(self.all_transform_keys)

    def register_vocab(self, vocab: CodeVocab):
        self.vocab = vocab

    def register_tokenizer(self, tokenizer: RobertaTokenizer):
        self.tokenizer = tokenizer
        self.collator = TokenIdCollatorCodeBert(tokenizer.pad_token_id)

    def load_varname_dict(self, json_fpath: str):
        res_dict = json.load(open(json_fpath, "r"))
        self.all_varnames = res_dict["all_variable_names"]
        self.varnames_per_file = res_dict["variable_names_per_file"]
        if self.rnns_retriever is None:
            self.init_rnns_retriever()
        else:
            self.rnns_retriever.build_variable_pool(self.all_varnames, lang=self.lang)

    def register_rnns_retriever(self, retriever: RNNSRetriever):
        self.rnns_retriever = retriever
        if self.all_varnames is not None:
            self.rnns_retriever.build_variable_pool(self.all_varnames, lang=self.lang)

    def init_rnns_retriever(self, config: Optional[RNNSRetrieverConfig] = None):
        enable_rnns = os.getenv("BIST_ENABLE_RNNS", "0").lower() in {"1", "true", "yes"}
        if not enable_rnns:
            logger.info("RNNS retriever disabled by default (set BIST_ENABLE_RNNS=1 to enable)")
            self.rnns_retriever = None
            return

        disable_rnns = os.getenv("BIST_DISABLE_RNNS", "0").lower() in {"1", "true", "yes"}
        if disable_rnns:
            logger.warning("RNNS retriever disabled by BIST_DISABLE_RNNS; using ALERT-only candidates")
            self.rnns_retriever = None
            return

        try:
            self.rnns_retriever = RNNSRetriever(config=config)
            if self.all_varnames is not None:
                self.rnns_retriever.build_variable_pool(self.all_varnames, lang=self.lang)
        except Exception as exc:
            logger.warning(
                "RNNS retriever initialization failed (%s). Falling back to ALERT-only candidates.",
                exc,
            )
            self.rnns_retriever = None

    def load_transform_mask(self, json_fpath: str):
        loaded = json.load(open(json_fpath, "r"))
        for instance_key in loaded.keys():
            # convert list-of-list to list-of-tuple
            loaded[instance_key] = [tuple(x) for x in loaded[instance_key]]
        self.transform_mask = loaded

    def get_original_instance(self, instance_id: str) -> DataInstance:
        return self.original_instances[instance_id]

    def get_original_instances(self, instance_ids: List[str]) -> List[DataInstance]:
        return [self.get_original_instance(instance_id) for instance_id in instance_ids]

    def _jit_transform(self, instance: DataInstance, key_id: int):
        keys = self.all_transform_keys[key_id]

        code = instance.source
        try:
            transformed_code = self.transform_computer.code_transform(code, keys)
        except Exception as e:
            err_sig = (str(e), tuple(keys))
            self._jit_error_count += 1
            if (
                err_sig not in self._jit_error_signatures
                and len(self._jit_error_signatures) < self._jit_error_log_limit
            ):
                self._jit_error_signatures.add(err_sig)
                logger.warning(
                    "JIT Code Transformation Failed (sample %d): error=%s, keys=%s, instance_id=%s",
                    self._jit_error_count,
                    e,
                    keys,
                    instance.id,
                )
            elif self._jit_error_count == self._jit_error_log_limit + 1:
                logger.warning(
                    "JIT transformation failures continue; suppressing additional detailed logs."
                )
            transformed_code = code
        code_tokens, word_tokens = self.code_tokenizer.get_tokens(transformed_code)
        return DataInstance(
            id=instance.id,
            source=transformed_code,
            source_tokens=code_tokens,
            tokens=word_tokens,
            transform_keys=keys,
            task_label=instance.task_label,
        )

    def _jit_transform_by_instance_id(self, instance_id: str, key_id: int):
        keys = self.all_transform_keys[key_id]
        original_instance = self.get_original_instance(instance_id)
        assert original_instance.id == instance_id

        code = original_instance.source
        transformed_code = self.transform_computer.code_transform(code, keys)
        code_tokens, word_tokens = self.code_tokenizer.get_tokens(transformed_code)
        return DataInstance(
            id=instance_id,
            source=transformed_code,
            source_tokens=code_tokens,
            tokens=word_tokens,
            transform_keys=keys,
            task_label=original_instance.task_label,
        )

    def register_transformed_codes(self, instances: List[DataInstance]):
        for instance in instances:
            if len(instance.tokens) == 0:
                raise ValueError(f"empty instance: {repr(instance)}")
            instance_id = instance.id
            transform_keys = instance.transform_keys
            assert transform_keys is not None
            transform_id = self.transform_key_to_idx[tuple(transform_keys)]

            if instance_id not in self.transformed_instances:
                self.transformed_instances[instance_id] = dict()
            instance_dict = self.transformed_instances[instance_id]

            assert transform_id not in instance_dict
            instance_dict[transform_id] = instance

    def _get_cached_transformed_instances(
        self, instance_id: str, selected_transform: int
    ) -> DataInstance:
        instances = self.transformed_instances[instance_id]
        return instances[selected_transform]

    def transform_code_by_pred(
        self, instances: List[DataInstance], selected_transforms: List[int]
    ) -> List[DataInstance]:
        # jit code transform
        new_instances = []
        for instance, tid in zip(instances, selected_transforms):
            keys = self.all_transform_keys[tid]
            code = instance.source
            transformed_code = self.transform_computer.code_transform(code, keys)
            code_tokens, word_tokens = self.code_tokenizer.get_tokens(transformed_code)
            new_instances.append(
                DataInstance(
                    id=instance.id,
                    source=transformed_code,
                    source_tokens=code_tokens,
                    tokens=word_tokens,
                    transform_keys=keys,
                    task_label=instance.task_label,
                )
            )
        return new_instances

    def transform_on_instances(
        self,
        instances: List[DataInstance],
        selected_transforms: List[int],
        allow_cache: bool = False,
    ) -> List[DataInstance]:
        if allow_cache:
            instance_ids = [instance.id for instance in instances]
            instances_to_jit = []
            for instance, tid in zip(instances, selected_transforms):
                if (
                    instance.id not in self.transformed_instances
                    or tid not in self.transformed_instances[instance.id]
                ):
                    instances_to_jit.append((instance, tid))

            transformed_instances = []
            for instance, tid in instances_to_jit:
                transformed_instances.append(self._jit_transform(instance, tid))
            self.register_transformed_codes(transformed_instances)

            # collect results
            instances = []
            for iid, tid in zip(instance_ids, selected_transforms):
                instances.append(self._get_cached_transformed_instances(iid, tid))

            return instances
        else:
            transformed_instances = []
            for instance, tid in zip(instances, selected_transforms):
                transformed_instances.append(self._jit_transform(instance, tid))
            return transformed_instances

    def get_transformed_codes_by_pred(
        self, instance_ids: List[str], selected_transforms: List[int]
    ) -> List[DataInstance]:
        # jit code transform
        instances_to_jit = []
        for iid, tid in zip(instance_ids, selected_transforms):
            if (
                iid not in self.transformed_instances
                or tid not in self.transformed_instances[iid]
            ):
                instances_to_jit.append((iid, tid))

        transformed_instances = []
        for iid, tid in instances_to_jit:
            transformed_instances.append(self._jit_transform_by_instance_id(iid, tid))
        self.register_transformed_codes(transformed_instances)

        # collect results
        instances = []
        for iid, tid in zip(instance_ids, selected_transforms):
            instances.append(self._get_cached_transformed_instances(iid, tid))

        return instances


    def _choose_deterministic_src_var(
        self,
        instance_id: str,
        new_token: str,
        varnames: List[Tuple[str, int]],
        candidate_map: Optional[Dict[str, List[str]]] = None,
    ) -> str:
        """Pick a stable source variable for a predicted token to reduce training noise."""
        if candidate_map is not None:
            compatible = sorted([v for v, cands in candidate_map.items() if new_token in cands])
            if len(compatible) > 0:
                digest = hashlib.md5(f"{instance_id}::{new_token}".encode("utf-8")).hexdigest()
                return compatible[int(digest, 16) % len(compatible)]

        # fallback: deterministic over all variables in the instance
        names = sorted([name for name, _ in varnames])
        if len(names) == 0:
            return ""
        digest = hashlib.md5(f"{instance_id}::fallback::{new_token}".encode("utf-8")).hexdigest()
        return names[int(digest, 16) % len(names)]
    
    def _jit_varname_substitution(
        self,
        instance: DataInstance,
        new_token: str,
        old_token: Optional[str] = None,
        mode: str = "replace",
        candidate_map: Optional[Dict[str, List[str]]] = None,
    ):
        new_instance = deepcopy(instance)
        varnames = list(self.varnames_per_file[instance.id].items())

        if len(varnames) == 0:
            return new_instance, ("no feasible substitution", "")

        if old_token is None:
            src_var = self._choose_deterministic_src_var(
                instance_id=instance.id,
                new_token=new_token,
                varnames=varnames,
                candidate_map=candidate_map,
            )
        else:
            src_var = old_token

        if mode == "replace":
            new_code = self.transform_computer.variable_substitution(
                new_instance.source, src_var, new_token
            )
        elif mode == "append":
            new_code = self.transform_computer.variable_append(
                new_instance.source, src_var, new_token
            )
            # appending update
            if len(new_token) == 1:
                new_token = src_var + new_token[0].upper()
            else:
                new_token = src_var + new_token[0].upper() + new_token[1:]
        else:
            raise ValueError(f"Unknown mode {mode}")

        source_tokens, tokens = self.code_tokenizer.get_tokens(new_code)
        new_instance = DataInstance(
            id=new_instance.id,
            source=new_code,
            source_tokens=source_tokens,
            tokens=tokens,
            transform_keys=new_instance.transform_keys,
            task_label=new_instance.task_label,
        )

        return new_instance, (src_var, new_token)

    def varname_transform_on_instances_bert(
        self, instances: List[DataInstance], word_preds: List[int]
    ) -> Tuple[List[DataInstance], List[Tuple[str, str]]]:
        assert self.tokenizer is not None

        new_instances = []
        updates = []
        for instance, word_pred in zip(instances, word_preds):
            new_word = self.tokenizer._convert_id_to_token(word_pred).replace("Ġ", "")
            new_instance, update = self._jit_varname_substitution(instance, new_word)
            new_instances.append(new_instance)
            updates.append(update)

        return new_instances, updates

    def varname_transform_on_instances(
        self,
        instances: List[DataInstance],
        word_preds: List[int],
        mode: str,
        candidate_maps: Optional[List[Dict[str, List[str]]]] = None,
    ) -> Tuple[List[DataInstance], List[Tuple[str, str]]]:
        assert self.vocab is not None

        new_instances = []
        updates = []
        if candidate_maps is None:
            candidate_maps = [None for _ in instances]

        for instance, word_pred, cand_map in zip(instances, word_preds, candidate_maps):
            new_word = self.vocab.get_token_by_id(word_pred)
            new_instance, update = self._jit_varname_substitution(
                instance, new_word, mode=mode, candidate_map=cand_map
            )
            new_instances.append(new_instance)
            updates.append(update)

        return new_instances, updates

    def load_to_tensor_bert(self, instances: List[DataInstance]):
        batch = []
        for instance in instances:
            tokens = self.tokenizer.tokenize(" ".join(instance.tokens))[:510]
            token_ids = self.tokenizer.convert_tokens_to_ids(tokens)
            token_ids = self.tokenizer.build_inputs_with_special_tokens(token_ids)
            batch.append(token_ids)

        return self.collator(batch)

    def get_alert_candidate_maps(
        self, instances: List[DataInstance], top_j: int = 8, top_k: int = 16
    ) -> List[Dict[str, List[str]]]:
        """Hybrid candidate builder: RNNS recall + ALERT context re-ranking."""        
        maps: List[Dict[str, List[str]]] = []
        for instance in instances:
            if instance.id in self._alert_candidate_cache:
                maps.append(self._alert_candidate_cache[instance.id])
                continue

            varnames = list(self.varnames_per_file.get(instance.id, {}).keys())
            existing = set(varnames)
            candidate_map: Dict[str, List[str]] = {}
            for var in varnames:
                if self.rnns_retriever is not None:
                    recalled = self.rnns_retriever.retrieve_topm(
                        tgt_word=var,
                        lang=self.lang,
                        existing_names=existing,
                        top_m=max(2 * top_k, top_k + top_j),
                        min_distance=self.rnns_retriever.config.min_distance,
                        max_distance=self.rnns_retriever.config.max_distance,
                        diversify_bins=self.rnns_retriever.config.diversify_bins,
                    )
                    valid = [
                        cand
                        for cand in recalled
                        if is_valid_substitue(cand, var, lang=self.lang)
                        and cand not in existing
                    ]
                    ranked = rerank_alert_style_candidates(
                        src_var=var,
                        code_tokens=instance.tokens,
                        candidates=valid,
                        top_k=top_k,
                    )
                    candidates = ranked
                else:
                    candidates = generate_alert_style_candidates(
                        src_var=var,
                        code_tokens=instance.tokens,
                        existing_names=existing,
                        top_j=top_j,
                        top_k=top_k,
                        lang=self.lang,
                    )
                if len(candidates) > 0:
                    candidate_map[var] = candidates

            self._alert_candidate_cache[instance.id] = candidate_map
            maps.append(candidate_map)
        return maps

    def get_alert_candidate_constraints(
        self,
        instances: List[DataInstance],
        vocab_size: int,
        top_j: int = 8,
        top_k: int = 16,
    ) -> Tuple[torch.Tensor, torch.Tensor, List[Dict[str, List[str]]]]:
        candidate_maps = self.get_alert_candidate_maps(instances, top_j=top_j, top_k=top_k)
        masks = []
        biases = []

        valid_identifier_idx = self.vocab.get_valid_identifier_idx()
        unk_id = self.vocab.get_id_by_token("<unk>")

        for idx, cand_map in enumerate(candidate_maps):
            mask = torch.ones(vocab_size, dtype=torch.bool)
            bias = torch.zeros(vocab_size, dtype=torch.float32)

            # Base validity mask from original SRC behavior.
            mask[valid_identifier_idx] = False

            unique_candidates: List[str] = []
            seen = set()
            for _, cands in cand_map.items():
                for cand in cands:
                    if cand in seen:
                        continue
                    seen.add(cand)
                    unique_candidates.append(cand)
            unique_candidates = self._filter_candidates_by_lang(
                instance_id=instances[idx].id,
                candidates=unique_candidates,
            )
            
            cand_size = len(unique_candidates)
            if self.var_candidate_mode == "hard":
                # Legacy hard mask: keep only candidate tokens.
                mask = torch.ones(vocab_size, dtype=torch.bool)
                for cand in unique_candidates:
                    cid = self.vocab.get_id_by_token(cand)
                    if cid != unk_id:
                        mask[cid] = False
                if mask.all():
                    mask[valid_identifier_idx] = False
            else:
                # Soft prior: keep validity mask, boost candidate logits by ranking.
                if cand_size >= self.var_candidate_min_size:
                    for rank, cand in enumerate(unique_candidates):
                        cid = self.vocab.get_id_by_token(cand)
                        if cid == unk_id:
                            continue
                        score = self.var_candidate_prior_beta / (1.0 + float(rank))
                        bias[cid] += score

            masks.append(mask)
            biases.append(bias)

        return torch.stack(masks, dim=0), torch.stack(biases, dim=0), candidate_maps

    def get_alert_candidate_masks(
        self,
        instances: List[DataInstance],
        vocab_size: int,
        top_j: int = 8,
        top_k: int = 16,
    ) -> Tuple[torch.Tensor, List[Dict[str, List[str]]]]:
        """Backward-compatible wrapper returning only masks + candidate maps."""
        masks, _, candidate_maps = self.get_alert_candidate_constraints(
            instances,
            vocab_size,
            top_j=top_j,
            top_k=top_k,
        )
        return masks, candidate_maps

    def load_to_tensor(self, instances: List[DataInstance]):
        batch = [
            self.vocab.convert_tokens_to_ids(instance.tokens)[:512]
            for instance in instances
        ]

        return self.collator(batch)

    def _get_feasible_transform_ids_for_file(self, instance_id: str):
        feasibles = self.transform_mask[instance_id]
        if self.lang == "java":
            filtered = []
            for combo in feasibles:
                combo_set = set(combo)
                if any(k in self.java_transform_blacklist for k in combo_set):
                    continue
                blocked = False
                for blocked_pair in self.java_transform_pair_blacklist:
                    if blocked_pair.issubset(combo_set):
                        blocked = True
                        break
                if blocked:
                    continue
                filtered.append(combo)
            # Keep fallback for safety when curation removes all candidates.
            if len(filtered) > 0:
                feasibles = filtered
        return [self.transform_key_to_idx[tuple(x)] for x in feasibles]

    def get_feasible_transform_ids(self, instance_ids: List[str]):
        masks = []
        for instance_id in instance_ids:
            masks.append(self._get_feasible_transform_ids_for_file(instance_id))

        return masks

    def _rewatermark_varname_substitution(
        self,
        instance: DataInstance,
        new_token: str,
        update: Tuple[str, str],
        mode: str = "replace",
    ):
        new_instance = deepcopy(instance)
        varnames = list(self.varnames_per_file[instance.id].items())

        if len(varnames) == 0:
            return new_instance, ("no feasible substitution", "")

        src_var = random.choice(varnames)[0]
        src_var_str = normalize_name(src_var).lower()

        prev_src_str = normalize_name(update[0]).lower()
        prev_dst_str = normalize_name(update[1]).lower()

        # chosen var has been modified in the previous transform
        if src_var_str == prev_src_str:
            actual_src = prev_dst_str
        else:
            actual_src = src_var_str

        if mode == "replace":
            new_code = self.transform_computer.variable_substitution(
                new_instance.source, actual_src, new_token
            )
        elif mode == "append":
            new_code = self.transform_computer.variable_append(
                new_instance.source, actual_src, new_token
            )
        else:
            raise ValueError(f"Unknown mode {mode}")

        source_tokens, tokens = self.code_tokenizer.get_tokens(new_code)
        new_instance = DataInstance(
            id=new_instance.id,
            source=new_code,
            source_tokens=source_tokens,
            tokens=tokens,
            transform_keys=new_instance.transform_keys,
            task_label=new_instance.task_label,
        )

        return new_instance, (src_var, new_token)

    def rewatermark_varname_transform(
        self,
        instances: List[DataInstance],
        word_preds: List[int],
        prev_updates: List[Tuple[str]],
        mode: str = "replace",
    ) -> Tuple[List[DataInstance], List[Tuple[str, str]]]:
        assert self.vocab is not None

        new_instances = []
        updates = []
        for instance, word_pred, prev_update in zip(
            instances, word_preds, prev_updates
        ):
            new_word = self.vocab.get_token_by_id(word_pred)
            new_instance, update = self._rewatermark_varname_substitution(
                instance, new_word, prev_update, mode
            )
            new_instances.append(new_instance)
            updates.append(update)

        return new_instances, updates