import re
from collections import Counter
from typing import Iterable, List, Sequence, Set


_IDENT_RE = re.compile(r"^[A-Za-z_][A-Za-z0-9_]*$")
_CAMEL_RE = re.compile(r"(?<!^)(?=[A-Z])")
_KEYWORDS = {
    "auto", "break", "case", "char", "class", "const", "continue", "default",
    "do", "double", "else", "enum", "extern", "false", "float", "for", "goto",
    "if", "inline", "int", "long", "namespace", "new", "null", "private",
    "protected", "public", "register", "return", "short", "signed", "sizeof",
    "static", "struct", "super", "switch", "template", "this", "throw", "true",
    "try", "typedef", "typename", "union", "unsigned", "using", "var", "void",
    "volatile", "while",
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
    return bool(_IDENT_RE.match(name)) and name not in _KEYWORDS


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


def generate_alert_style_candidates(
    src_var: str,
    code_tokens: Sequence[str],
    existing_names: Set[str],
    top_j: int = 8,
    top_k: int = 16,
) -> List[str]:
    src_subtokens = split_subtokens(src_var)
    if not src_subtokens:
        return []
    pool = build_context_subtoken_pool(code_tokens, blocked=existing_names)
    seed_pool = list(dict.fromkeys(src_subtokens + pool[:top_j]))

    cands: List[str] = []
    for i, st in enumerate(src_subtokens):
        for repl in seed_pool:
            cand_subtokens = list(src_subtokens)
            cand_subtokens[i] = repl
            new_name = apply_style(cand_subtokens, src_var)
            if (
                new_name != src_var
                and _is_identifier(new_name)
                and new_name not in existing_names
                and new_name not in cands
            ):
                cands.append(new_name)
            if len(cands) >= top_k:
                return cands
    return cands
