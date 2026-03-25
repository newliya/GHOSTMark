import re
from collections import Counter
from keyword import iskeyword
from typing import Iterable, List, Optional, Sequence, Set


_IDENT_RE = re.compile(r"^[A-Za-z_][A-Za-z0-9_]*$")
_CAMEL_RE = re.compile(r"(?<!^)(?=[A-Z])")

python_keywords = {
    "False", "None", "True", "and", "as", "assert", "async", "await", "break", "class",
    "continue", "def", "del", "elif", "else", "except", "finally", "for", "from", "global",
    "if", "import", "in", "is", "lambda", "nonlocal", "not", "or", "pass", "raise", "return",
    "try", "while", "with", "yield",
}
java_keywords = {
    "abstract", "assert", "boolean", "break", "byte", "case", "catch", "do", "double", "else",
    "enum", "extends", "final", "finally", "float", "for", "goto", "if", "implements", "import",
    "instanceof", "int", "interface", "long", "native", "new", "package", "private", "protected",
    "public", "return", "short", "static", "strictfp", "super", "switch", "throws", "transient",
    "try", "void", "volatile", "while",
}
c_keywords = {
    "auto", "break", "case", "char", "const", "continue", "default", "do", "double", "else", "enum",
    "extern", "float", "for", "goto", "if", "inline", "int", "long", "register", "restrict", "return",
    "short", "signed", "sizeof", "static", "struct", "switch", "typedef", "union", "unsigned", "void",
    "volatile", "while", "_Alignas", "_Alignof", "_Atomic", "_Bool", "_Complex", "_Generic", "_Imaginary",
    "_Noreturn", "_Static_assert", "_Thread_local", "__func__",
}

javascript_keywords = {
    "await", "break", "case", "catch", "class", "const", "continue", "debugger", "default", "delete",
    "do", "else", "enum", "export", "extends", "false", "finally", "for", "function", "if",
    "import", "in", "instanceof", "let", "new", "null", "return", "super", "switch", "this",
    "throw", "true", "try", "typeof", "var", "void", "while", "with", "yield",
}

javascript_restricted_ids = {
    "arguments", "eval",
}


def split_subtokens(name: str) -> List[str]:
    name = name.strip("_")
    if not name:
        return []
    chunks = []
    for piece in name.split("_"):
        if not piece:
            continue
        chunks.extend(_CAMEL_RE.sub(" ", piece).split())
    return [c.lower() for c in chunks if c]


def _is_identifier(name: str) -> bool:
    return bool(_IDENT_RE.match(name))


def is_valid_variable_name(name: str, lang: Optional[str] = None) -> bool:
    if not _is_identifier(name):
        return False

    if lang is None:
        return True

    lang = lang.lower()
    if lang in {"python", "py"}:
        return not iskeyword(name) and name not in python_keywords
    if lang in {"java"}:
        return name not in java_keywords
    if lang in {"javascript", "js"}:
        return name not in javascript_keywords and name not in javascript_restricted_ids
    if lang in {"c", "cpp", "c++"}:
        return name not in c_keywords
    return True


def is_valid_substitue(substitute: str, tgt_word: str, lang: Optional[str] = None) -> bool:
    return substitute != tgt_word and is_valid_variable_name(substitute, lang)


def build_context_subtoken_pool(tokens: Sequence[str], blocked: Iterable[str]) -> List[str]:
    blocked_set = set(blocked)
    all_subtokens: List[str] = []
    for tok in tokens:
        if tok in blocked_set or not _is_identifier(tok):
            continue
        all_subtokens.extend(split_subtokens(tok))
    ranked = Counter(all_subtokens).most_common()
    return [x for x, _ in ranked]


def apply_style(subtokens: Sequence[str], template_name: str) -> str:
    if not subtokens:
        return template_name
    if "_" in template_name:
        return "_".join(subtokens)
    if template_name[:1].isupper():
        return "".join([subtokens[0].capitalize()] + [x.capitalize() for x in subtokens[1:]])
    if any(ch.isupper() for ch in template_name[1:]):
        return subtokens[0] + "".join(x.capitalize() for x in subtokens[1:])
    return "".join(subtokens)


def _alert_contextual_score(src_var: str, cand: str, code_tokens: Sequence[str]) -> float:
    src_sub = split_subtokens(src_var)
    cand_sub = split_subtokens(cand)

    if len(cand_sub) == 0:
        return float("-inf")

    context_pool = build_context_subtoken_pool(code_tokens, blocked={src_var})
    ctx_index = {t: i for i, t in enumerate(context_pool)}

    overlap = len(set(src_sub).intersection(cand_sub))
    style_bonus = 1.0 if (("_" in src_var) == ("_" in cand)) else 0.0
    context_bonus = 0.0
    for st in cand_sub:
        if st in ctx_index:
            context_bonus += 1.0 / (1.0 + ctx_index[st])

    length_penalty = abs(len(cand) - len(src_var)) * 0.05
    return overlap + style_bonus + context_bonus - length_penalty


def rerank_alert_style_candidates(
    src_var: str,
    code_tokens: Sequence[str],
    candidates: Sequence[str],
    top_k: int,
) -> List[str]:
    scored = [(cand, _alert_contextual_score(src_var, cand, code_tokens)) for cand in candidates]
    scored = sorted(scored, key=lambda x: x[1], reverse=True)
    return [cand for cand, _ in scored[:top_k]]


def generate_alert_style_candidates(
    src_var: str,
    code_tokens: Sequence[str],
    existing_names: Set[str],
    top_j: int = 8,
    top_k: int = 16,
    lang: Optional[str] = None,
) -> List[str]:
    src_subtokens = split_subtokens(src_var)
    if not src_subtokens:
        return []
    pool = build_context_subtoken_pool(code_tokens, blocked=existing_names)
    seed_pool = list(dict.fromkeys(src_subtokens + pool[:top_j]))

    cands: List[str] = []
    for i, _ in enumerate(src_subtokens):
        for repl in seed_pool:
            cand_subtokens = list(src_subtokens)
            cand_subtokens[i] = repl
            new_name = apply_style(cand_subtokens, src_var)
            if (
                is_valid_substitue(new_name, src_var, lang)
                and new_name not in existing_names
                and new_name not in cands
            ):
                cands.append(new_name)
            if len(cands) >= top_k:
                return rerank_alert_style_candidates(src_var, code_tokens, cands, top_k=top_k)
    return rerank_alert_style_candidates(src_var, code_tokens, cands, top_k=top_k)
