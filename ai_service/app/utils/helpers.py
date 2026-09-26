from typing import List


def normalize_reason_codes(reasons: List[str]) -> List[str]:
    return sorted(set(reason for reason in reasons if reason))