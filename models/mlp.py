import torch
import torch.nn as nn
import torch.nn.functional as F


class MLPForMNIST(nn.Module):
    HIDDEN_SIZE = 512
    DROPOUT_RATE = 0.2
    INPUT_SHAPE = 28 * 28
    OUTPUT_CLASSES = 10

    def __init__(self):
        super().__init__()
        self.flatten = nn.Flatten()
        self.fc1 = nn.Linear(self.INPUT_SHAPE, self.HIDDEN_SIZE)
        self.act1 = nn.ReLU()
        self.dropout1 = nn.Dropout(self.DROPOUT_RATE)
        self.fc2 = nn.Linear(self.HIDDEN_SIZE, self.HIDDEN_SIZE)
        self.act2 = nn.ReLU()
        self.dropout2 = nn.Dropout(self.DROPOUT_RATE)

        self.output = nn.Linear(self.HIDDEN_SIZE, self.OUTPUT_CLASSES)

    def forward(self, x: torch.Tensor):
        x = self.flatten(x)
        x = self.dropout1(self.act1(self.fc1(x)))
        h = self.act2(self.fc2(x))
        x = self.dropout2(h)
        x = self.output(x)
        return x, h


class MLP3(nn.Module):
    def __init__(
        self,
        input_dim: int = 512,
        hidden_dim: int = 512,
        output_dim: int = 512,
        dropout: float = 0.2,
    ) -> None:
        super().__init__()
        self.fc1 = nn.Linear(input_dim, hidden_dim)
        self.act1 = nn.ReLU()
        self.dropout1 = nn.Dropout(dropout)

        self.fc2 = nn.Linear(hidden_dim, hidden_dim)
        self.act2 = nn.ReLU()
        self.dropout2 = nn.Dropout(dropout)

        self.out = nn.Linear(hidden_dim, output_dim)

    def forward(self, x: torch.Tensor):
        x = self.dropout1(self.act1(self.fc1(x)))
        x = self.dropout2(self.act2(self.fc2(x)))
        x = self.out(x)

        return x


class MLP2(nn.Module):
    def __init__(
        self,
        input_dim: int = 512,
        hidden_dim: int = 512,
        output_dim: int = 512,
        dropout: float = 0.2,
        bn: bool = True,
    ):
        super().__init__()
        self.fc1 = nn.Linear(input_dim, hidden_dim)
        if bn:
            self.bn = nn.BatchNorm1d(hidden_dim)
        else:
            self.bn = None
        self.act1 = nn.ReLU()
        self.dropout1 = nn.Dropout(dropout)
        self.output = nn.Linear(hidden_dim, output_dim)

    def forward(self, x: torch.Tensor):
        x = self.fc1(x)
        if self.bn is not None:
            x = self.bn(x)

        x = self.dropout1(self.act1(x))
        x = self.output(x)
        return x


class MLP1(nn.Module):
    def __init__(self, input_dim: int = 512, output_dim: int = 512) -> None:
        super().__init__()
        self.fc = nn.Linear(input_dim, output_dim)
        self.act = nn.ReLU()

    def forward(self, x: torch.Tensor) -> torch.Tensor:
        x = self.act(self.fc(x))
        return x


class MultiTaskWMDecoder(nn.Module):
    """Watermark decoder with both bit-level and message-level heads.

    Bit head keeps backward-compatible BCE training behavior.
    Message head predicts the full n-bit message as a 2^n-way class.
    """

    def __init__(
        self,
        input_dim: int = 512,
        hidden_dim: int = 512,
        n_bits: int = 4,
        cw_bits: int = 4,
        dropout: float = 0.1,
    ) -> None:
        super().__init__()
        self.n_bits = n_bits
        self.cw_bits = cw_bits
        self.n_classes = 2**n_bits

        self.shared = nn.Sequential(
            nn.Linear(input_dim, hidden_dim),
            nn.ReLU(),
            nn.Dropout(dropout),
        )
        self.bit_head = nn.Linear(hidden_dim, n_bits)
        self.cw_head = nn.Linear(hidden_dim, cw_bits)
        self.msg_head = nn.Linear(hidden_dim, self.n_classes)

    def bits_to_class(self, bits: torch.Tensor) -> torch.Tensor:
        bits = bits.long()
        weights = (2 ** torch.arange(self.n_bits - 1, -1, -1, device=bits.device)).long()
        return torch.sum(bits * weights.unsqueeze(0), dim=1)

    def class_to_bits(self, cls_ids: torch.Tensor) -> torch.Tensor:
        cls_ids = cls_ids.long()
        out = []
        for shift in range(self.n_bits - 1, -1, -1):
            out.append(((cls_ids >> shift) & 1).unsqueeze(1))
        return torch.cat(out, dim=1)

    def forward(self, x: torch.Tensor):
        h = self.shared(x)
        return {
            "bit_logits": self.bit_head(h),
            "cw_logits": self.cw_head(h),
            "msg_logits": self.msg_head(h),
        }