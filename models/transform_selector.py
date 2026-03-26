import torch
import torch.nn as nn
from typing import Optional, List


class Selector(nn.Module):
    def __init__(
        self,
        num_warpers: int,
        input_dim: int = 512,
        dropout: float = 0.2,
        bn: bool = True,
    ) -> None:
        super().__init__()
        self.fc = nn.Linear(input_dim * 2, input_dim)
        if bn:
            self.bn = nn.BatchNorm1d(input_dim)
        else:
            self.bn = nn.Identity()
        self.dropout = nn.Dropout(dropout)
        self.act = nn.ReLU()

        self.selector = nn.Linear(input_dim, num_warpers)

    def forward(self, code_feature: torch.Tensor, wm_feature: torch.Tensor):
        assert code_feature.shape[1] == wm_feature.shape[1]
        x = torch.cat([code_feature, wm_feature], dim=1)
        # x = code_feature + wm_feature
        x = self.fc(x)
        x = self.bn(x)
        x = self.dropout(self.act(x))
        x = self.selector(x)

        return x


class TransformSelector(nn.Module):
    vocab_mask: Optional[torch.Tensor]

    def __init__(
        self,
        vocab_size: int,
        transform_capacity: int,
        input_dim: int = 512,
        random_mask_prob: float = 0.5,
        dropout: float = 0.2,
        bn: bool = True,
        vocab_mask: Optional[List[bool]] = None,
    ) -> None:
        super().__init__()
        self.mask_prob = random_mask_prob
        self.var_selector = Selector(vocab_size, input_dim, dropout, bn)
        self.transform_selector = Selector(transform_capacity, input_dim, dropout, bn)

        if vocab_mask is not None:
            self.register_buffer(
                "vocab_mask", torch.tensor(vocab_mask, dtype=torch.bool)
            )
        else:
            self.vocab_mask = None

    def _get_random_mask_like(
        self,
        like: torch.Tensor,
        mask_prob: Optional[torch.Tensor] = None,
    ):
        if mask_prob is None:
            return torch.rand_like(like) < self.mask_prob
        return torch.rand_like(like) < mask_prob

    def _compute_adaptive_mask_prob(self, valid_counts: torch.Tensor) -> torch.Tensor:
        # Conservative masking for small candidate sets to protect MsgAcc.
        valid_counts = valid_counts.view(-1, 1)
        probs = torch.full(
            (valid_counts.shape[0], 1),
            float(self.mask_prob),
            device=valid_counts.device,
            dtype=torch.float32,
        )
        probs = torch.where(valid_counts < 20, torch.full_like(probs, 0.1), probs)
        probs = torch.where(valid_counts < 8, torch.zeros_like(probs), probs)
        return probs

    def _mask_with_random_preserve_valid(
        self,
        outputs: torch.Tensor,
        base_mask: Optional[torch.Tensor] = None,
        adaptive_mask: bool = False,
    ) -> torch.Tensor:
        # valid positions are finite logits (i.e., not blocked by base mask)
        valid = torch.isfinite(outputs)
        mask_prob = None
        if adaptive_mask:
            valid_counts = valid.sum(dim=1).float()
            mask_prob = self._compute_adaptive_mask_prob(valid_counts)
        rand_mask = self._get_random_mask_like(outputs, mask_prob=mask_prob)
        if base_mask is not None:
            rand_mask = rand_mask & (~base_mask)
        rand_mask = rand_mask & valid

        # ensure each row keeps at least one valid option after random masking
        remaining = valid & (~rand_mask)
        empty_rows = remaining.sum(dim=1) == 0
        if torch.any(empty_rows):
            row_ids = torch.nonzero(empty_rows, as_tuple=False).view(-1)
            for row in row_ids.tolist():
                valid_idx = torch.nonzero(valid[row], as_tuple=False).view(-1)
                if valid_idx.numel() == 0:
                    continue
                keep_idx = valid_idx[0].item()
                rand_mask[row, keep_idx] = False

        return torch.masked_fill(outputs, rand_mask.bool(), float("-inf"))

    def var_selector_forward(
        self,
        code_feature: torch.Tensor,
        wm_feature: torch.Tensor,
        variable_mask: Optional[torch.Tensor] = None,
        random_mask: bool = True,
        adaptive_random_mask: bool = False,
        logit_bias: Optional[torch.Tensor] = None,
        return_probs: bool = False,
    ):
        outputs = self.var_selector(code_feature, wm_feature)

        if variable_mask is None:
            variable_mask = self.vocab_mask

        if logit_bias is not None:
            outputs = outputs + logit_bias

        if variable_mask is not None:
            outputs = torch.masked_fill(outputs, variable_mask, float("-inf"))

        if random_mask:
            outputs = self._mask_with_random_preserve_valid(
                outputs,
                variable_mask,
                adaptive_mask=adaptive_random_mask,
            )

        if return_probs:
            probs = torch.softmax(outputs, dim=-1)
            return torch.nan_to_num(probs, nan=0.0)
        else:
            return outputs

    def transform_selector_forward(
        self,
        code_feature: torch.Tensor,
        wm_feature: torch.Tensor,
        transform_mask: Optional[torch.Tensor] = None,
        random_mask: bool = False,
        return_probs: bool = False,
    ):
        outputs = self.transform_selector(code_feature, wm_feature)

        if transform_mask is not None:
            outputs = torch.masked_fill(outputs, transform_mask, float("-inf"))

        if random_mask:
            outputs = self._mask_with_random_preserve_valid(outputs, transform_mask)

        if return_probs:
            probs = torch.softmax(outputs, dim=-1)
            return torch.nan_to_num(probs, nan=0.0)
        else:
            return outputs
