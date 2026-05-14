import os
import random
import torch
import torch.nn as nn
import torch.optim as optim
import torch.nn.functional as F
import logging

from models import TransformSelector, FeatureApproximator

from tqdm import tqdm
from typing import Dict
from torch.utils.data import DataLoader
from eval_utils import compute_msg_acc
from eval_utils import (
    bits_to_message_class,
    message_class_to_codeword,
    codeword_probs_to_message_class,
    decode_wm_predictions,
)

from logger_setup import DefaultLogger
from runtime_data_manager import InMemoryJitRuntimeDataManager
from typing import Optional
from typing import List

from collections import defaultdict, Counter


class UltimateWMTrainer:
    def __init__(
        self,
        code_encoder: nn.Module,
        extract_encoder: nn.Module,
        wm_encoder: nn.Module,
        selector: TransformSelector,
        approximator: FeatureApproximator,
        wm_decoder: nn.Module,
        scheduled_optimizer: optim.Optimizer,
        other_optimizer: optim.Optimizer,
        discriminator: Optional[nn.Module],
        discriminator_optimizer: Optional[optim.Optimizer],
        device: torch.device,
        train_loader: DataLoader,
        valid_loader: DataLoader,
        test_loader: DataLoader,
        loss_fn: nn.Module,
        transform_manager: InMemoryJitRuntimeDataManager,
        w_var: float,
        w_style: float,
        adv_weight: float = 0.0,
        adv_steps: int = 1,
        adv_target_label: float = 0.0,
        adv_objective: str = "flip",
        undetect_weight: float = 0.0,
        selector_entropy_weight: float = 0.0,
        selector_entropy_ramp_values: Optional[List[float]] = None,
        selector_entropy_ramp_starts: Optional[List[int]] = None,
        message_loss_weight: float = 1.0,
        message_focal_gamma: float = 0.0,
        cw_n_bits: int = 4,
        cw_loss_weight: float = 0.0,
        cw_align_weight: float = 0.0,
        coral_weight: float = 0.0,
        sim_weight: float = 0.0,
        sparse_weight: float = 0.0,
        rob_weight: float = 0.0,
        style_balance_weight: float = 0.0,
        var_balance_weight: float = 0.0,
        choice_balance_java_only: bool = True,
        wm_feature_scale: float = 1.0,
        freeze_backbone_stage2: bool = False,
        freeze_decoder_stage2: bool = False,
        stealth_gate_msg_loss: float = 0.22,
        stealth_gate_sharpness: float = 18.0,
        scheduler: Optional[optim.lr_scheduler._LRScheduler] = None,
        logger: Optional[logging.Logger] = None,
        ckpt_dir: str = "my_model",
        var_transform_mode: str = "replace",
    ):
        self.var_transform_mode = var_transform_mode
        if self.var_transform_mode not in {"replace", "append"}:
            raise ValueError("var_transform_mode must be either replace or append")

        self.code_encoder = code_encoder
        self.extract_encoder = extract_encoder
        self.selector = selector
        self.approximator = approximator
        self.wm_encoder = wm_encoder
        self.wm_decoder = wm_decoder
        self.discriminator = discriminator
        self.discriminator_optimizer = discriminator_optimizer
        self.adv_weight = adv_weight
        self.adv_steps = adv_steps
        self.adv_target_label = adv_target_label
        self.adv_objective = adv_objective
        self.undetect_weight = undetect_weight
        self.selector_entropy_weight = selector_entropy_weight
        self.selector_entropy_ramp_values = selector_entropy_ramp_values
        self.selector_entropy_ramp_starts = selector_entropy_ramp_starts
        self.message_loss_weight = message_loss_weight
        self.message_focal_gamma = message_focal_gamma
        self.cw_n_bits = cw_n_bits
        self.cw_loss_weight = cw_loss_weight
        self.cw_align_weight = cw_align_weight
        self.coral_weight = coral_weight
        self.sim_weight = sim_weight
        self.sparse_weight = sparse_weight
        self.rob_weight = rob_weight
        self.style_balance_weight = style_balance_weight
        self.var_balance_weight = var_balance_weight
        self.choice_balance_java_only = choice_balance_java_only
        self.wm_feature_scale = wm_feature_scale
        self.freeze_backbone_stage2 = freeze_backbone_stage2
        self.freeze_decoder_stage2 = freeze_decoder_stage2
        self.stealth_gate_msg_loss = stealth_gate_msg_loss
        self.stealth_gate_sharpness = stealth_gate_sharpness

        self.main_optimizer = scheduled_optimizer
        self.secondary_optimizer = other_optimizer

        self.train_loader = train_loader
        self.valid_loader = valid_loader
        self.test_loader = test_loader

        self.transform_manager = transform_manager

        self.warper_loss_fn = nn.MSELoss()
        self.loss_fn = loss_fn
        self.adv_loss_fn = nn.BCEWithLogitsLoss()
        self.msg_loss_fn = nn.CrossEntropyLoss(reduction="none")

        self.w_var = w_var
        self.w_style = w_style
        self.device = device
        self.logger = logger if logger is not None else DefaultLogger()
        self.scheduler = scheduler

        self.save_dir = os.path.join("./ckpts", ckpt_dir)
        if not os.path.exists(self.save_dir):
            os.makedirs(self.save_dir)

        self.best_metric = 0
        self.var_random_mask = True
        self.var_adaptive_random_mask = True

        if self.adv_weight > 0 and (
            self.discriminator is None or self.discriminator_optimizer is None
        ):
            raise ValueError(
                "adv_weight > 0 requires discriminator and discriminator_optimizer"
            )
        if self.adv_steps < 1:
            raise ValueError("adv_steps must be >= 1")
        if self.adv_target_label < 0.0 or self.adv_target_label > 1.0:
            raise ValueError("adv_target_label must be in [0, 1]")
        if self.adv_objective not in {"flip", "fixed"}:
            raise ValueError("adv_objective must be one of: flip, fixed")
        if (self.selector_entropy_ramp_values is None) != (
            self.selector_entropy_ramp_starts is None
        ):
            raise ValueError(
                "selector entropy ramp requires both starts and values, or neither"
            )
        if self.selector_entropy_ramp_values is not None:
            if len(self.selector_entropy_ramp_values) != len(
                self.selector_entropy_ramp_starts
            ):
                raise ValueError("selector entropy ramp starts/values length mismatch")
            if len(self.selector_entropy_ramp_values) == 0:
                raise ValueError("selector entropy ramp cannot be empty")
            if self.selector_entropy_ramp_starts != sorted(
                self.selector_entropy_ramp_starts
            ):
                raise ValueError("selector entropy ramp starts must be non-decreasing")

    def set_var_random_mask_enabled(self, enable: bool):
        self.var_random_mask = enable

    def set_var_adaptive_random_mask_enabled(self, enable: bool):
        self.var_adaptive_random_mask = enable

    def _set_discriminator_requires_grad(self, requires_grad: bool):
        if self.discriminator is None:
            return
        for param in self.discriminator.parameters():
            param.requires_grad = requires_grad

    def _coral_loss(self, source: torch.Tensor, target: torch.Tensor) -> torch.Tensor:
        # Deep CORAL: align 2nd-order statistics.
        d = source.size(1)
        src = source - source.mean(dim=0, keepdim=True)
        tgt = target - target.mean(dim=0, keepdim=True)
        src_cov = (src.t() @ src) / max(source.size(0) - 1, 1)
        tgt_cov = (tgt.t() @ tgt) / max(target.size(0) - 1, 1)
        return torch.mean((src_cov - tgt_cov) ** 2) / (4 * d * d)

    def _mmd_rbf_loss(self, x: torch.Tensor, y: torch.Tensor) -> torch.Tensor:
        x = F.normalize(x, dim=1)
        y = F.normalize(y, dim=1)

        xx = torch.cdist(x, x, p=2).pow(2)
        yy = torch.cdist(y, y, p=2).pow(2)
        xy = torch.cdist(x, y, p=2).pow(2)

        loss = 0.0
        for sigma in [1.0, 2.0, 4.0, 8.0, 16.0]:
            gamma = 1.0 / (2.0 * sigma * sigma)
            loss = loss + torch.exp(-gamma * xx).mean()
            loss = loss + torch.exp(-gamma * yy).mean()
            loss = loss - 2.0 * torch.exp(-gamma * xy).mean()

        return loss / 5.0

    def _sample_benign_instances(self, ori_instances, candidate_maps, s_masks):
        rand_vs_ids = []
        unk_id = self.transform_manager.vocab.get_id_by_token("<unk>")

        for cand_map in candidate_maps:
            all_cands = []
            for _, cands in cand_map.items():
                for cand in cands:
                    cid = self.transform_manager.vocab.get_id_by_token(cand)
                    if cid != unk_id:
                        all_cands.append(cid)

            if len(all_cands) == 0:
                rand_vs_ids.append(0)
            else:
                rand_vs_ids.append(random.choice(all_cands))

        rand_ss_ids = []
        for i in range(s_masks.size(0)):
            allowed = torch.nonzero(~s_masks[i], as_tuple=False).view(-1)
            if allowed.numel() == 0:
                rand_ss_ids.append(0)
            else:
                j = torch.randint(0, allowed.numel(), (1,), device=allowed.device).item()
                rand_ss_ids.append(int(allowed[j].item()))

        benign_instances, _ = self.transform_manager.varname_transform_on_instances(
            ori_instances,
            rand_vs_ids,
            mode=self.var_transform_mode,
            candidate_maps=candidate_maps,
        )
        benign_instances = self.transform_manager.transform_on_instances(
            benign_instances, rand_ss_ids
        )
        return benign_instances
    
    def _message_loss(self, msg_logits: torch.Tensor, wms: torch.Tensor) -> torch.Tensor:
        msg_targets = bits_to_message_class(wms, wms.size(1))
        ce = self.msg_loss_fn(msg_logits, msg_targets)
        if self.message_focal_gamma > 0:
            pt = torch.exp(-ce)
            ce = ((1 - pt) ** self.message_focal_gamma) * ce
        return ce.mean()
    
    def _get_selector_entropy_weight(self, eid: int) -> float:
        if self.selector_entropy_ramp_values is None:
            return self.selector_entropy_weight

        weight = self.selector_entropy_ramp_values[0]
        for start, stage_weight in zip(
            self.selector_entropy_ramp_starts, self.selector_entropy_ramp_values
        ):
            if eid >= start:
                weight = stage_weight
            else:
                break
        return weight

    def _train_epoch(self, eid: int, dataloader: DataLoader):
        var_selection = defaultdict(list)
        if self.freeze_backbone_stage2:
            self.code_encoder.eval()
            if self.extract_encoder is not None:
                self.extract_encoder.eval()
        else:
            self.code_encoder.train()
            if self.extract_encoder is not None:
                self.extract_encoder.train()

        self.selector.train()
        self.approximator.train()
        self.wm_encoder.train()
        if self.freeze_decoder_stage2:
            self.wm_decoder.eval()
        else:
            self.wm_decoder.train()
        if self.discriminator is not None:
            self.discriminator.train()

        progress = tqdm(dataloader)
        tot_loss = 0.0
        tot_acc = 0.0
        tot_decode_loss = 0.0
        tot_warp_loss = 0.0
        tot_real_acc = 0.0
        tot_adv_loss = 0.0
        tot_d_loss = 0.0
        tot_undetect_loss = 0.0
        tot_selector_entropy = 0.0
        tot_message_loss = 0.0
        tot_cw_loss = 0.0
        tot_cw_align_loss = 0.0
        tot_coral_loss = 0.0
        tot_sim_loss = 0.0
        tot_sparse_loss = 0.0
        tot_rob_loss = 0.0
        tot_style_bal_loss = 0.0
        tot_var_bal_loss = 0.0

        for bid, batch in enumerate(progress):
            cur_selector_entropy_weight = self._get_selector_entropy_weight(eid)
            (x, length, padding_mask, instance_ids, wms, wmids) = batch

            x = x.to(self.device)
            wms = wms.float().to(self.device)
            padding_mask = padding_mask.to(self.device)
            wmids = wmids.to(self.device)

            # get style masks
            s_feasible = self.transform_manager.get_feasible_transform_ids(instance_ids)
            N_TRANS = self.transform_manager.get_transform_capacity()

            s_feasible_01 = []

            for s_f in s_feasible:
                val = torch.ones(N_TRANS, device=self.device).bool()
                val[s_f] = False
                s_feasible_01.append(val)
            s_masks = torch.stack(s_feasible_01, dim=0)


            # original code feature
            code_feature = self.code_encoder(x, length, padding_mask)
            wm_feature = self.wm_encoder(wms) * self.wm_feature_scale

            # feature warping
            # vs for variable selection, ss for style selection
            ori_instances = self.transform_manager.get_original_instances(instance_ids)
            v_masks, v_bias, candidate_maps = self.transform_manager.get_alert_candidate_constraints(
                ori_instances,
                vocab_size=len(self.transform_manager.vocab),
            )
            v_masks = v_masks.to(self.device)
            v_bias = v_bias.to(self.device)
            vs_output = self.selector.var_selector_forward(
                code_feature,
                wm_feature,
                variable_mask=v_masks,
                random_mask=self.var_random_mask,
                adaptive_random_mask=self.var_adaptive_random_mask,
                logit_bias=v_bias,
            )
            vs_logits = torch.log_softmax(vs_output, dim=1)
            vs_probs = torch.softmax(vs_output, dim=1)
            vs_onehots = F.gumbel_softmax(vs_logits, tau=0.5, hard=True)
            vs_ids = torch.argmax(vs_onehots, dim=1)

            ss_output = self.selector.transform_selector_forward(
                code_feature, wm_feature, transform_mask=s_masks
            )
            ss_logits = torch.log_softmax(ss_output, dim=1)
            ss_probs = torch.softmax(ss_output, dim=1)
            ss_onehots = F.gumbel_softmax(ss_logits, tau=0.5, hard=True)
            ss_ids = torch.argmax(ss_onehots, dim=1)

            vs_embds = torch.matmul(vs_onehots, self.code_encoder.embedding.weight)
            ss_embds = self.approximator.get_transform_embedding(ss_onehots)
            feat_warped = self.approximator(
                code_feature, vs_embds, ss_embds, padding_mask
            )

            # transformed code feature
            t_instances, _ = self.transform_manager.varname_transform_on_instances(
                ori_instances,
                vs_ids.tolist(),
                mode=self.var_transform_mode,
                candidate_maps=candidate_maps,
            )
            t_instances = self.transform_manager.transform_on_instances(
                t_instances, ss_ids.tolist()
            )

            for wmid, vs in zip(wmids.tolist(), vs_ids.tolist()):
                word = self.transform_manager.vocab.get_token_by_id(vs)
                var_selection[wmid].append(word)

            tx, tl, tmask = self.transform_manager.load_to_tensor(t_instances)
            tx = tx.to(self.device)
            tmask = tmask.to(self.device)
            if self.extract_encoder is not None:
                tfeatures = self.extract_encoder(tx, tl, tmask)
            else:
                # shared code encoder
                tfeatures = self.code_encoder(tx, tl, tmask)

            benign_instances = self._sample_benign_instances(
                ori_instances, candidate_maps, s_masks
            )
            bx, bl, bmask = self.transform_manager.load_to_tensor(benign_instances)
            bx = bx.to(self.device)
            bmask = bmask.to(self.device)
            if self.extract_encoder is not None:
                bfeatures = self.extract_encoder(bx, bl, bmask)
            else:
                bfeatures = self.code_encoder(bx, bl, bmask)

            if self.discriminator is not None:
                self._set_discriminator_requires_grad(True)
                d_loss_total = 0.0
                for _ in range(self.adv_steps):
                    self.discriminator_optimizer.zero_grad()
                    d_wm = self.discriminator(tfeatures.detach())
                    d_clean = self.discriminator(code_feature.detach())
                    d_benign = self.discriminator(bfeatures.detach())
                    d_loss = self.adv_loss_fn(d_wm, torch.ones_like(d_wm)) + 0.5 * (
                        self.adv_loss_fn(d_clean, torch.zeros_like(d_clean))
                        + self.adv_loss_fn(d_benign, torch.zeros_like(d_benign))
                    )
                    d_loss.backward()
                    self.discriminator_optimizer.step()
                    d_loss_total += d_loss.item()
                d_loss_avg = d_loss_total / self.adv_steps
            else:
                d_loss_avg = 0.0

            # computing feature distance loss
            warper_dist_loss = self.warper_loss_fn(feat_warped, tfeatures)
            adv_feature = feat_warped
            feat_warped = feat_warped + torch.randn_like(feat_warped) * 0.1

            # compute decoding loss
            outputs = self.wm_decoder(feat_warped)
            probs, preds, msg_logits = decode_wm_predictions(outputs, wms.size(1))
            decode_loss = self.loss_fn(probs, wms)

            toutputs = self.wm_decoder(tfeatures)
            tprobs, tpreds, tmsg_logits = decode_wm_predictions(toutputs, wms.size(1))
            t_loss = self.loss_fn(tprobs, wms)
            # perturbation consistency to improve robustness under mild feature noise
            tfeatures_perturbed = tfeatures + torch.randn_like(tfeatures) * 0.05
            toutputs_perturbed = self.wm_decoder(tfeatures_perturbed)
            tprobs_perturbed, _, _ = decode_wm_predictions(
                toutputs_perturbed, wms.size(1)
            )
            robust_loss = F.mse_loss(tprobs_perturbed, tprobs.detach())
            msg_targets = bits_to_message_class(wms, wms.size(1))
            cw_loss = torch.tensor(0.0, device=self.device)
            cw_align_loss = torch.tensor(0.0, device=self.device)
            cw_logits = outputs["cw_logits"] if isinstance(outputs, dict) and "cw_logits" in outputs else None
            tcw_logits = (
                toutputs["cw_logits"]
                if isinstance(toutputs, dict) and "cw_logits" in toutputs
                else None
            )
            if (
                cw_logits is not None
                and tcw_logits is not None
                and self.cw_n_bits > wms.size(1)
            ):
                cw_targets = message_class_to_codeword(
                    msg_targets, wms.size(1), self.cw_n_bits
                )
                cw_loss = 0.5 * (
                    self.loss_fn(torch.sigmoid(cw_logits), cw_targets)
                    + self.loss_fn(torch.sigmoid(tcw_logits), cw_targets)
                )
                _, cw_cls_logits = codeword_probs_to_message_class(
                    torch.sigmoid(tcw_logits), wms.size(1), self.cw_n_bits
                )
                cw_align_loss = self.msg_loss_fn(cw_cls_logits, msg_targets).mean()
            apply_choice_balance = (not self.choice_balance_java_only) or (
                self.transform_manager.lang == "java"
            )
            if apply_choice_balance:
                q_style = torch.mean(ss_probs, dim=0)
                style_prior = torch.full_like(q_style, 1.0 / q_style.numel())
                style_balance_loss = torch.sum(
                    q_style * (torch.log(q_style + 1e-8) - torch.log(style_prior + 1e-8))
                )

                q_var = torch.mean(vs_probs, dim=0)
                support = q_var > 1e-8
                if support.any():
                    target = torch.full_like(
                        q_var[support], 1.0 / float(support.sum().item())
                    )
                    var_balance_loss = torch.sum(
                        q_var[support]
                        * (torch.log(q_var[support] + 1e-8) - torch.log(target + 1e-8))
                    )
                else:
                    var_balance_loss = torch.tensor(0.0, device=self.device)
            else:
                style_balance_loss = torch.tensor(0.0, device=self.device)
                var_balance_loss = torch.tensor(0.0, device=self.device)
            if msg_logits is not None and tmsg_logits is not None:
                message_loss = 0.5 * (
                    self._message_loss(msg_logits, wms)
                    + self._message_loss(tmsg_logits, wms)
                )
            else:
                message_loss = torch.tensor(0.0, device=self.device)

            if self.discriminator is not None:
                self._set_discriminator_requires_grad(False)
                adv_logits = self.discriminator(adv_feature)
                adv_logits_transformed = self.discriminator(tfeatures)
                if self.adv_objective == "flip":
                    # label-flip objective: transformed/watermarked samples are
                    # labeled as 1 for D, so G pushes them to clean label 0.
                    adv_targets = torch.zeros_like(adv_logits)
                    adv_targets_transformed = torch.zeros_like(adv_logits_transformed)
                else:
                    adv_targets = torch.full_like(adv_logits, self.adv_target_label)
                    adv_targets_transformed = torch.full_like(
                        adv_logits_transformed, self.adv_target_label
                    )
                adv_loss = 0.5 * (
                    self.adv_loss_fn(adv_logits, adv_targets)
                    + self.adv_loss_fn(adv_logits_transformed, adv_targets_transformed)
                )
            else:
                adv_loss = torch.tensor(0.0, device=self.device)

            detached_code_feature = code_feature.detach()
            undetect_loss = self.warper_loss_fn(tfeatures, detached_code_feature)
            coral_loss = self._coral_loss(tfeatures, detached_code_feature)
            sim_loss = 1 - F.cosine_similarity(
                tfeatures, detached_code_feature, dim=1
            ).mean()
            delta = tfeatures - detached_code_feature
            mean_align_loss = F.mse_loss(
                tfeatures.mean(dim=0), detached_code_feature.mean(dim=0)
            )
            norm_align_loss = F.mse_loss(
                tfeatures.norm(dim=1), detached_code_feature.norm(dim=1)
            )
            residual_center_loss = delta.mean(dim=0).pow(2).mean()
            mmd_loss = self._mmd_rbf_loss(tfeatures, detached_code_feature)
            benign_inv_loss = (
                0.5 * self.warper_loss_fn(bfeatures, detached_code_feature)
                + 0.5 * self._coral_loss(bfeatures, detached_code_feature)
                + 0.2
                * (1 - F.cosine_similarity(bfeatures, detached_code_feature, dim=1).mean())
            )
            sparse_loss = 0.5 * (
                torch.max(vs_probs, dim=1).values.mean()
                + torch.max(ss_probs, dim=1).values.mean()
            )
            if cur_selector_entropy_weight > 0:
                # numerically stable entropy: avoid 0 * (-inf) => NaN
                vs_probs_safe = torch.clamp(vs_probs, min=1e-8)
                ss_probs_safe = torch.clamp(ss_probs, min=1e-8)
                selector_entropy = (
                    -(vs_probs_safe * torch.log(vs_probs_safe)).sum(dim=1).mean()
                    - (ss_probs_safe * torch.log(ss_probs_safe)).sum(dim=1).mean()
                )
            else:
                selector_entropy = torch.tensor(0.0, device=self.device)

            msg_gate = torch.sigmoid(
                (self.stealth_gate_msg_loss - message_loss.detach())
                * self.stealth_gate_sharpness
            )
            stealth_loss = (
                self.adv_weight * adv_loss
                + self.undetect_weight * undetect_loss
                + self.coral_weight * coral_loss
                + self.sim_weight * sim_loss
                + self.sparse_weight * sparse_loss
                + self.style_balance_weight * style_balance_loss
                + self.var_balance_weight * var_balance_loss
                + 0.20 * mean_align_loss
                + 0.10 * norm_align_loss
                + 0.20 * residual_center_loss
                + 0.02 * mmd_loss
                + 0.10 * benign_inv_loss
            )

            warper_dist_loss = 0.25 * warper_dist_loss
            loss = (
                decode_loss
                + t_loss
                + warper_dist_loss
                + self.message_loss_weight * message_loss
                + self.cw_loss_weight * cw_loss
                + self.cw_align_weight * cw_align_loss
                + self.rob_weight * robust_loss
                + msg_gate * stealth_loss
                - cur_selector_entropy_weight * selector_entropy
            )
            self.main_optimizer.zero_grad()
            self.secondary_optimizer.zero_grad()
            loss.backward()

            self.main_optimizer.step()
            self.secondary_optimizer.step()
            if self.discriminator is not None:
                self._set_discriminator_requires_grad(True)

            # update metrics
            tot_acc += (preds == wms).float().mean().item()
            tot_real_acc += (tpreds == wms).float().mean().item()
            tot_loss += loss.item()
            tot_warp_loss += warper_dist_loss.item()
            tot_decode_loss += decode_loss.item()
            tot_adv_loss += adv_loss.item()
            tot_d_loss += d_loss_avg
            tot_undetect_loss += undetect_loss.item()
            tot_selector_entropy += selector_entropy.item()
            tot_message_loss += message_loss.item()
            tot_cw_loss += cw_loss.item()
            tot_cw_align_loss += cw_align_loss.item()
            tot_coral_loss += coral_loss.item()
            tot_sim_loss += sim_loss.item()
            tot_sparse_loss += sparse_loss.item()
            tot_rob_loss += robust_loss.item()
            tot_style_bal_loss += style_balance_loss.item()
            tot_var_bal_loss += var_balance_loss.item()

            avg_acc = tot_acc / (bid + 1)
            avg_real_acc = tot_real_acc / (bid + 1)
            avg_loss = tot_loss / (bid + 1)
            avg_warp_loss = tot_warp_loss / (bid + 1)
            avg_decode_loss = tot_decode_loss / (bid + 1)
            avg_adv_loss = tot_adv_loss / (bid + 1)
            avg_d_loss = tot_d_loss / (bid + 1)
            avg_undetect_loss = tot_undetect_loss / (bid + 1)
            avg_selector_entropy = tot_selector_entropy / (bid + 1)
            avg_message_loss = tot_message_loss / (bid + 1)
            avg_cw_loss = tot_cw_loss / (bid + 1)
            avg_cw_align_loss = tot_cw_align_loss / (bid + 1)
            avg_coral_loss = tot_coral_loss / (bid + 1)
            avg_sim_loss = tot_sim_loss / (bid + 1)
            avg_sparse_loss = tot_sparse_loss / (bid + 1)
            avg_rob_loss = tot_rob_loss / (bid + 1)
            avg_style_bal_loss = tot_style_bal_loss / (bid + 1)
            avg_var_bal_loss = tot_var_bal_loss / (bid + 1)

            if self.discriminator is not None:
                progress.set_description(
                    f"| epoch {eid:03d} | acc {avg_acc:.4f} "
                    f"| r_acc {avg_real_acc:.4f} | loss {avg_loss:.4f} "
                    f"| warp {avg_warp_loss:.4f} | decode {avg_decode_loss:.4f} "
                    f"| adv {avg_adv_loss:.4f} | und {avg_undetect_loss:.4f} "
                    f"| msg {avg_message_loss:.4f} | cw {avg_cw_loss:.4f} "
                    f"| cwa {avg_cw_align_loss:.4f} | coral {avg_coral_loss:.4f} "
                    f"| sim {avg_sim_loss:.4f} | sparse {avg_sparse_loss:.4f} "
                    f"| rob {avg_rob_loss:.4f} | sty_bal {avg_style_bal_loss:.4f} "
                    f"| var_bal {avg_var_bal_loss:.4f} "
                    f"| H {avg_selector_entropy:.4f} | Hw {cur_selector_entropy_weight:.4g} "
                    f"| d {avg_d_loss:.4f} |"
                )
            else:
                progress.set_description(
                    f"| epoch {eid:03d} | acc {avg_acc:.4f} "
                    f"| r_acc {avg_real_acc:.4f} | loss {avg_loss:.4f} "
                    f"| warp {avg_warp_loss:.4f} | decode {avg_decode_loss:.4f} "
                    f"| und {avg_undetect_loss:.4f} | msg {avg_message_loss:.4f} "
                    f"| cw {avg_cw_loss:.4f} | cwa {avg_cw_align_loss:.4f} "
                    f"| coral {avg_coral_loss:.4f} | sim {avg_sim_loss:.4f} "
                    f"| sparse {avg_sparse_loss:.4f} | rob {avg_rob_loss:.4f} "
                    f"| sty_bal {avg_style_bal_loss:.4f} | var_bal {avg_var_bal_loss:.4f} "
                    f"| H {avg_selector_entropy:.4f} "
                    f"| Hw {cur_selector_entropy_weight:.4g} |"
                )


        # for wmid, vs in var_selection.items():
        #     self.logger.info(f'wmid: {wmid} | vs: {Counter(vs).most_common(10)}')

        res_dict = {
            "epoch": eid,
            "acc": avg_acc,
            "real_acc": avg_real_acc,
            "loss": avg_loss,
            "warp_loss": avg_warp_loss,
            "decode_loss": avg_decode_loss,
        }
        if self.discriminator is not None:
            res_dict["adv_loss"] = avg_adv_loss
            res_dict["d_loss"] = avg_d_loss
        res_dict["undetect_loss"] = avg_undetect_loss
        res_dict["selector_entropy"] = avg_selector_entropy
        res_dict["message_loss"] = avg_message_loss
        res_dict["cw_loss"] = avg_cw_loss
        res_dict["cw_align_loss"] = avg_cw_align_loss
        res_dict["coral_loss"] = avg_coral_loss
        res_dict["sim_loss"] = avg_sim_loss
        res_dict["sparse_loss"] = avg_sparse_loss
        res_dict["rob_loss"] = avg_rob_loss
        res_dict["style_balance_loss"] = avg_style_bal_loss
        res_dict["var_balance_loss"] = avg_var_bal_loss

        return res_dict

    def _test_epoch(self, eid: int, dataloader: DataLoader):
        self.code_encoder.eval()
        self.selector.eval()
        self.approximator.eval()
        self.wm_encoder.eval()
        self.wm_decoder.eval()
        if self.extract_encoder is not None:
            self.extract_encoder.eval()
        if self.discriminator is not None:
            self.discriminator.eval()

        tot_loss = 0.0
        tot_acc = 0.0
        tot_oracle_acc = 0.0
        tot_warp_loss = 0.0
        tot_msg_acc = 0.0
        n_samples = 0

        for bid, batch in enumerate(dataloader):
            (x, length, padding_mask, instance_ids, wms, wmids) = batch
            B = x.shape[0]
            wm_len = wms.shape[1]

            n_samples += B

            x = x.to(self.device)
            wms = wms.float().to(self.device)
            padding_mask = padding_mask.to(self.device)
            wmids = wmids.to(self.device)

            # get style masks
            s_feasible = self.transform_manager.get_feasible_transform_ids(instance_ids)
            N_TRANS = self.transform_manager.get_transform_capacity()

            s_feasible_01 = []

            for s_f in s_feasible:
                val = torch.ones(N_TRANS, device=self.device).bool()
                val[s_f] = False
                s_feasible_01.append(val)
            s_masks = torch.stack(s_feasible_01, dim=0)

            # simulated encoding process
            code_feature = self.code_encoder(x, length, padding_mask)
            wm_feature = self.wm_encoder(wms) * self.wm_feature_scale

            ori_instances = self.transform_manager.get_original_instances(instance_ids)
            v_masks, v_bias, candidate_maps = self.transform_manager.get_alert_candidate_constraints(
                ori_instances,
                vocab_size=len(self.transform_manager.vocab),
            )
            v_masks = v_masks.to(self.device)
            v_bias = v_bias.to(self.device)
            vs_output = self.selector.var_selector_forward(
                code_feature,
                wm_feature,
                variable_mask=v_masks,
                random_mask=self.var_random_mask,
                adaptive_random_mask=self.var_adaptive_random_mask,
                logit_bias=v_bias,
            )
            vs_logits = torch.log_softmax(vs_output, dim=1)
            vs_onehots = F.gumbel_softmax(vs_logits, tau=0.5, hard=True)
            vs_ids = torch.argmax(vs_onehots, dim=1)

            ss_output = self.selector.transform_selector_forward(
                code_feature, wm_feature, transform_mask=s_masks
            )
            ss_logits = torch.log_softmax(ss_output, dim=1)
            ss_onehots = F.gumbel_softmax(ss_logits, tau=0.5, hard=True)
            ss_ids = torch.argmax(ss_onehots, dim=1)

            vs_embds = torch.matmul(vs_onehots, self.code_encoder.embedding.weight)
            ss_embds = self.approximator.get_transform_embedding(ss_onehots)
            feat_warped = self.approximator(
                code_feature, vs_embds, ss_embds, padding_mask
            )

            instances, _ = self.transform_manager.varname_transform_on_instances(
                ori_instances,
                vs_ids.tolist(),
                mode=self.var_transform_mode,
                candidate_maps=candidate_maps,
            )
            instances = self.transform_manager.transform_on_instances(
                instances, ss_ids.tolist()
            )

            # simulated decoding process
            xx, ll, mm = self.transform_manager.load_to_tensor(instances)
            xx = xx.to(self.device)
            mm = mm.to(self.device)

            if self.extract_encoder is not None:
                t_features = self.extract_encoder(xx, ll, mm)
            else:
                t_features = self.code_encoder(xx, ll, mm)
            outputs = self.wm_decoder(t_features)
            probs, preds, _ = decode_wm_predictions(outputs, wms.size(1))

            loss = self.loss_fn(probs, wms)
            tot_msg_acc += compute_msg_acc(preds, wms, wm_len)

            # oracle decoding process
            oracle_outputs = self.wm_decoder(feat_warped)
            _, oracle_preds, _ = decode_wm_predictions(oracle_outputs, wms.size(1))

            # warp loss
            warp_loss = 0.1 * self.warper_loss_fn(t_features, feat_warped)

            tot_loss += loss.item() * B
            tot_warp_loss += warp_loss.item() * B
            tot_acc += ((preds == wms).float().sum().item()) / wm_len
            tot_oracle_acc += ((oracle_preds == wms).float().sum().item()) / wm_len

        avg_loss = tot_loss / n_samples
        avg_warp_loss = tot_warp_loss / n_samples
        avg_acc = tot_acc / n_samples
        avg_oracle_acc = tot_oracle_acc / n_samples
        avg_msg_acc = tot_msg_acc / n_samples

        return {
            "epoch": eid,
            "oracle_acc": avg_oracle_acc,
            "actual_acc": avg_acc,
            "loss": avg_loss,
            "warp_loss": avg_warp_loss,
            "msg_acc": avg_msg_acc,
        }

    def _save_models(self, save_fname: str):
        torch.save(
            {
                "model": self.code_encoder.state_dict(),
                "wm_encoder": self.wm_encoder.state_dict(),
                "wm_decoder": self.wm_decoder.state_dict(),
                "selector": self.selector.state_dict(),
                "approximator": self.approximator.state_dict(),
                "extract_encoder": (
                    self.extract_encoder.state_dict()
                    if self.extract_encoder is not None
                    else None
                ),
                "discriminator": (
                    self.discriminator.state_dict()
                    if self.discriminator is not None
                    else None
                ),
                "wm_decoder_use_message_head": hasattr(self.wm_decoder, "msg_head"),
                "wm_decoder_cw_bits": getattr(self.wm_decoder, "cw_bits", None),
                "wm_feature_scale": self.wm_feature_scale,
                "var_transform_mode": self.var_transform_mode,
                "vocab": self.transform_manager.vocab,
            },
            save_fname,
        )

    def load_models(self, load_fname: str):
        ckpt = torch.load(load_fname, map_location=self.device)
        self.code_encoder.load_state_dict(ckpt["model"])
        self.wm_encoder.load_state_dict(ckpt["wm_encoder"])
        try:
            self.wm_decoder.load_state_dict(ckpt["wm_decoder"])
        except RuntimeError:
            # Backward compatibility between bit-only and multi-task decoders.
            self.wm_decoder.load_state_dict(ckpt["wm_decoder"], strict=False)
        self.selector.load_state_dict(ckpt["selector"])
        self.approximator.load_state_dict(ckpt["approximator"])

        if self.extract_encoder is not None and ckpt.get("extract_encoder") is not None:
            self.extract_encoder.load_state_dict(ckpt["extract_encoder"])
        if self.discriminator is not None and ckpt.get("discriminator") is not None:
            self.discriminator.load_state_dict(ckpt["discriminator"])
        self.wm_feature_scale = ckpt.get("wm_feature_scale", self.wm_feature_scale)
        self.var_transform_mode = ckpt.get("var_transform_mode", self.var_transform_mode)
        
        # Keep runtime vocab aligned with checkpoint if present.
        if ckpt.get("vocab") is not None:
            self.transform_manager.register_vocab(ckpt["vocab"])

    def _pprint_res_dict(self, res: Dict, prefix: str = None) -> str:
        res_str = "|"
        for k, v in res.items():
            if isinstance(v, float):
                res_str += f" {k}: {v:.4f} |"
            elif isinstance(v, int):
                res_str += f" {k}: {v:3d} |"
            else:
                res_str += f" {k}: {v} |"

        if prefix is not None:
            assert isinstance(prefix, str), "prefix must be a string"
            res_str = prefix + res_str

        return res_str

    def _new_best_metric(self, eval_res: Dict):
        metric = eval_res.get("msg_acc", 0.0) * eval_res.get("actual_acc", 0.0)
        if metric > self.best_metric:
            self.best_metric = metric
            return True
        return False

    def _post_eval_actions(self, eid: int, eval_res: Dict):
        self.logger.info(self._pprint_res_dict(eval_res, prefix="| valid "))
        if self._new_best_metric(eval_res):
            self._save_models(f"{self.save_dir}/models_best.pt")
            self.logger.info(f"| best model saved at {eid} epoch |")

    def _post_train_actions(self, eid: int, train_res: Dict):
        self.logger.info(self._pprint_res_dict(train_res, prefix="| train "))
        if self.scheduler is not None:
            self.scheduler.step()

        if eid == 24 or eid == 49:
            # save at 25th and 50th epoch
            self._save_models(f"{self.save_dir}/models_{eid}.pt")

    def do_train(self, num_epochs: int, start_epoch: int = 0):
        try:
            for eid in range(start_epoch, num_epochs):
                train_res = self._train_epoch(eid, self.train_loader)
                self._post_train_actions(eid, train_res)

                with torch.no_grad():
                    valid_res = self._test_epoch(eid, self.valid_loader)
                    self._post_eval_actions(eid, valid_res)

                    test_res = self._test_epoch(eid, self.test_loader)
                    self.logger.info(self._pprint_res_dict(test_res, prefix="| test  "))
        except KeyboardInterrupt:
            self.logger.warn("interrupted")
            self._save_models(f"{self.save_dir}/models_backup.pt")
            return
        except Exception as e:
            self.logger.error(e)
            raise e