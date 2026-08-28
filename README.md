# GHOSTMark: Stealth-Optimized Source Code Watermarking via Adversarial Learning

> GHOSTMark 以变量替换和语义保持变换的双通道水印嵌入框架为基础，通过对抗学习优化变换选择过程，结合变换多样性约束、特征对齐与分布匹配，减少水印嵌入过程中产生的规律性命名模式和结构变换模式。

本项目基于 [SrcMarker](https://github.com/YBRua/SrcMarker) 进行改进。

本仓库提供 GHOSTMark 的主要实现代码，包括模型训练、水印嵌入与提取、鲁棒性评估以及相关实验代码。

## Training

**模型训练入口：**

```bash
python train_main.py
```

具体参数可参考 `train_main.py` 中的 `parse_args()`。

## Evaluation

**主要评估入口：**

```bash
python eval_main.py
```

此外，仓库中提供了水印检测、鲁棒性、重水印、去水印及消融实验等相关评估代码。

## Datasets

本项目主要使用 CodeSearchNet 数据集进行实验。

数据集获取、预处理以及 tree-sitter parser 的配置方式可参考 [SrcMarker](https://github.com/YBRua/SrcMarker) 原项目。

## Acknowledgement

本项目基于 SrcMarker 开源代码进行开发，感谢原作者公开其实现。

**SrcMarker:**

B. Yang, W. Li, L. Xiang, and B. Li,  
*“SrcMarker: Dual-Channel Source Code Watermarking via Scalable Code Transformations,”*  
2024 IEEE Symposium on Security and Privacy, 2024.
