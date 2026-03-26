import os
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
        msg_acc_floor: float = 0.9,
        msg_acc_tolerance: float = 0.05,
        reg_min_scale: float = 0.1,
        decode_boost_factor: float = 10.0,
        trans_decode_weight: float = 2.0,
        decode_noise_std: float = 0.0,
        msg_acc_ema_beta: float = 0.9,
        hard_msg_guard: bool = False,
        selector_entropy_weight: float = 0.0,
        selector_entropy_ramp_values: Optional[List[float]] = None,
        selector_entropy_ramp_starts: Optional[List[int]] = None,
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
        self.msg_acc_floor = msg_acc_floor
        self.msg_acc_tolerance = msg_acc_tolerance
        self.reg_min_scale = reg_min_scale
        self.decode_boost_factor = decode_boost_factor
        self.trans_decode_weight = trans_decode_weight
        self.decode_noise_std = decode_noise_std
        self.msg_acc_ema_beta = msg_acc_ema_beta
        self.hard_msg_guard = hard_msg_guard
        self.selector_entropy_weight = selector_entropy_weight
        self.selector_entropy_ramp_values = selector_entropy_ramp_values
        self.selector_entropy_ramp_starts = selector_entropy_ramp_starts

        self.main_optimizer = scheduled_optimizer
        self.secondary_optimizer = other_optimizer

        self.train_loader = train_loader
        self.valid_loader = valid_loader
        self.test_loader = test_loader

        self.transform_manager = transform_manager

        self.warper_loss_fn = nn.MSELoss()
        self.loss_fn = loss_fn
        self.adv_loss_fn = nn.BCEWithLogitsLoss()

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
        if not (0.0 <= self.msg_acc_floor <= 1.0):
            raise ValueError("msg_acc_floor must be in [0, 1]")
        if self.msg_acc_tolerance <= 0:
            raise ValueError("msg_acc_tolerance must be > 0")
        if not (0.0 <= self.reg_min_scale <= 1.0):
            raise ValueError("reg_min_scale must be in [0, 1]")
        if self.decode_boost_factor < 0.0:
            raise ValueError("decode_boost_factor must be >= 0")
        if self.trans_decode_weight <= 0.0:
            raise ValueError("trans_decode_weight must be > 0")
        if self.decode_noise_std < 0.0:
            raise ValueError("decode_noise_std must be >= 0")
        if not (0.0 <= self.msg_acc_ema_beta < 1.0):
            raise ValueError("msg_acc_ema_beta must be in [0, 1)")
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

    def _set_discriminator_requires_grad(self, requires_grad: bool):
        if self.discriminator is None:
            return
        for param in self.discriminator.parameters():
            param.requires_grad = requires_grad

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
        self.code_encoder.train()
        if self.extract_encoder is not None:
            self.extract_encoder.train()

        self.selector.train()
        self.approximator.train()
        self.wm_encoder.train()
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
        tot_batch_msg_acc = 0.0
        tot_batch_bit_acc = 0.0
        tot_reg_scale = 0.0
        tot_decode_boost = 0.0
        tot_guard_active = 0.0
        ema_msg_acc = 1.0

        for bid, batch in enumerate(progress):
            cur_selector_entropy_weight = self._get_selector_entropy_weight(eid)
            guard_active = self.hard_msg_guard and (ema_msg_acc < self.msg_acc_floor)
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
            wm_feature = self.wm_encoder(wms)

            # feature warping
            # vs for variable selection, ss for style selection
            ori_instances = self.transform_manager.get_original_instances(instance_ids)
            v_masks, candidate_maps = self.transform_manager.get_alert_candidate_masks(
                ori_instances,
                vocab_size=len(self.transform_manager.vocab),
            )
            v_masks = v_masks.to(self.device)
            vs_output = self.selector.var_selector_forward(
                code_feature,
                wm_feature,
                variable_mask=v_masks,
                random_mask=self.var_random_mask,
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

            if self.discriminator is not None and (not guard_active):
                self._set_discriminator_requires_grad(True)
                d_loss_total = 0.0
                for _ in range(self.adv_steps):
                    self.discriminator_optimizer.zero_grad()
                    d_real = self.discriminator(tfeatures.detach())
                    d_fake = self.discriminator(code_feature.detach())
                    d_loss = self.adv_loss_fn(d_real, torch.ones_like(d_real)) + (
                        self.adv_loss_fn(d_fake, torch.zeros_like(d_fake))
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
            if self.decode_noise_std > 0:
                feat_warped = feat_warped + torch.randn_like(feat_warped) * self.decode_noise_std

            # compute decoding loss
            outputs = self.wm_decoder(feat_warped)
            probs = torch.sigmoid(outputs)
            decode_loss = self.loss_fn(probs, wms)
            preds = torch.where(probs > 0.5, 1, 0)
            batch_bit_acc = (preds == wms).float().mean().detach()

            toutputs = self.wm_decoder(tfeatures)
            tprobs = torch.sigmoid(toutputs)
            t_loss = self.loss_fn(tprobs, wms)
            tpreds = torch.where(tprobs > 0.5, 1, 0)

            clean_msg_acc = (preds == wms).all(dim=1).float().mean().detach()
            transformed_msg_acc = (tpreds == wms).all(dim=1).float().mean().detach()
            batch_msg_acc = torch.minimum(clean_msg_acc, transformed_msg_acc)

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

            undetect_loss = self.warper_loss_fn(tfeatures, code_feature.detach())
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

            msg_gap = torch.clamp(
                self.msg_acc_floor - batch_msg_acc, min=0.0
            )
            protection_ratio = torch.clamp(
                msg_gap / self.msg_acc_tolerance, min=0.0, max=1.0
            )
            reg_scale = 1.0 - (1.0 - self.reg_min_scale) * protection_ratio
            decode_boost = 1.0 + self.decode_boost_factor * protection_ratio
            if guard_active:
                reg_scale = torch.tensor(0.0, device=self.device)
                decode_boost = torch.tensor(
                    1.0 + self.decode_boost_factor, device=self.device
                )

            warper_dist_loss = 0.25 * warper_dist_loss
            selector_entropy_term = 0.0 if guard_active else cur_selector_entropy_weight
            loss = (
                decode_boost * (decode_loss + self.trans_decode_weight * t_loss)
                + reg_scale * warper_dist_loss
                + reg_scale * self.adv_weight * adv_loss
                + reg_scale * self.undetect_weight * undetect_loss
                - selector_entropy_term * selector_entropy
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
            tot_batch_msg_acc += batch_msg_acc.item()
            tot_batch_bit_acc += batch_bit_acc.item()
            tot_reg_scale += reg_scale.item()
            tot_decode_boost += decode_boost.item()
            tot_guard_active += 1.0 if guard_active else 0.0
            ema_msg_acc = (
                self.msg_acc_ema_beta * ema_msg_acc
                + (1 - self.msg_acc_ema_beta) * batch_msg_acc.item()
            )

            avg_acc = tot_acc / (bid + 1)
            avg_real_acc = tot_real_acc / (bid + 1)
            avg_loss = tot_loss / (bid + 1)
            avg_warp_loss = tot_warp_loss / (bid + 1)
            avg_decode_loss = tot_decode_loss / (bid + 1)
            avg_adv_loss = tot_adv_loss / (bid + 1)
            avg_d_loss = tot_d_loss / (bid + 1)
            avg_undetect_loss = tot_undetect_loss / (bid + 1)
            avg_selector_entropy = tot_selector_entropy / (bid + 1)
            avg_batch_msg_acc = tot_batch_msg_acc / (bid + 1)
            avg_batch_bit_acc = tot_batch_bit_acc / (bid + 1)
            avg_reg_scale = tot_reg_scale / (bid + 1)
            avg_decode_boost = tot_decode_boost / (bid + 1)
            avg_guard_active = tot_guard_active / (bid + 1)

            if self.discriminator is not None:
                progress.set_description(
                    f"| epoch {eid:03d} | acc {avg_acc:.4f} "
                    f"| r_acc {avg_real_acc:.4f} | loss {avg_loss:.4f} "
                    f"| warp {avg_warp_loss:.4f} | decode {avg_decode_loss:.4f} "
                    f"| adv {avg_adv_loss:.4f} | und {avg_undetect_loss:.4f} "
                    f"| bmsg {avg_batch_msg_acc:.4f} | bbit {avg_batch_bit_acc:.4f} "
                    f"| regS {avg_reg_scale:.3f} "
                    f"| decB {avg_decode_boost:.3f} "
                    f"| guard {avg_guard_active:.2f} "
                    f"| H {avg_selector_entropy:.4f} | Hw {cur_selector_entropy_weight:.4g} "
                    f"| d {avg_d_loss:.4f} |"
                )
            else:
                progress.set_description(
                    f"| epoch {eid:03d} | acc {avg_acc:.4f} "
                    f"| r_acc {avg_real_acc:.4f} | loss {avg_loss:.4f} "
                    f"| warp {avg_warp_loss:.4f} | decode {avg_decode_loss:.4f} "
                    f"| und {avg_undetect_loss:.4f} | bmsg {avg_batch_msg_acc:.4f} "
                    f"| bbit {avg_batch_bit_acc:.4f} "
                    f"| regS {avg_reg_scale:.3f} | decB {avg_decode_boost:.3f} "
                    f"| guard {avg_guard_active:.2f} "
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
        res_dict["batch_msg_acc"] = avg_batch_msg_acc
        res_dict["batch_bit_acc"] = avg_batch_bit_acc
        res_dict["reg_scale"] = avg_reg_scale
        res_dict["decode_boost"] = avg_decode_boost
        res_dict["guard_active"] = avg_guard_active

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
            wm_feature = self.wm_encoder(wms)

            ori_instances = self.transform_manager.get_original_instances(instance_ids)
            v_masks, candidate_maps = self.transform_manager.get_alert_candidate_masks(
                ori_instances,
                vocab_size=len(self.transform_manager.vocab),
            )
            v_masks = v_masks.to(self.device)
            vs_output = self.selector.var_selector_forward(
                code_feature,
                wm_feature,
                variable_mask=v_masks,
                random_mask=self.var_random_mask,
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
            probs = torch.sigmoid(outputs)

            loss = self.loss_fn(probs, wms)
            preds = torch.where(probs > 0.5, 1, 0)
            tot_msg_acc += compute_msg_acc(preds, wms, wm_len)

            # oracle decoding process
            oracle_outputs = self.wm_decoder(feat_warped)
            oracle_probs = torch.sigmoid(oracle_outputs)
            oracle_preds = torch.where(oracle_probs > 0.5, 1, 0)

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
                "vocab": self.transform_manager.vocab,
            },
            save_fname,
        )

    def load_models(self, load_fname: str):
        ckpt = torch.load(load_fname, map_location=self.device)
        self.code_encoder.load_state_dict(ckpt["model"])
        self.wm_encoder.load_state_dict(ckpt["wm_encoder"])
        self.wm_decoder.load_state_dict(ckpt["wm_decoder"])
        self.selector.load_state_dict(ckpt["selector"])
        self.approximator.load_state_dict(ckpt["approximator"])

        if self.extract_encoder is not None and ckpt.get("extract_encoder") is not None:
            self.extract_encoder.load_state_dict(ckpt["extract_encoder"])
        if self.discriminator is not None and ckpt.get("discriminator") is not None:
            self.discriminator.load_state_dict(ckpt["discriminator"])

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
        metric = eval_res["actual_acc"]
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