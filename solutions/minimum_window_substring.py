"""Question: Find the shortest substring containing the target's characters and counts.
Solution explanation: Expand a character-count window until valid, then shrink it while it remains valid.
"""

from collections import Counter


def minimum_window_substring(text, target):
    """Return the shortest window containing target's characters and counts."""
    if not text or not target:
        return ""

    needed = Counter(target)
    missing = len(target)
    left = 0
    best_start = 0
    best_length = len(text) + 1

    for right, character in enumerate(text):
        if needed[character] > 0:
            missing -= 1
        needed[character] -= 1

        if missing == 0:
            while needed[text[left]] < 0:
                needed[text[left]] += 1
                left += 1

            window_length = right - left + 1
            if window_length < best_length:
                best_start = left
                best_length = window_length

            needed[text[left]] += 1
            missing += 1
            left += 1

    if best_length > len(text):
        return ""
    return text[best_start:best_start + best_length]


if __name__ == "__main__":
    assert minimum_window_substring("ADOBECODEBANC", "ABC") == "BANC"
    assert minimum_window_substring("a", "aa") == ""
    print("Minimum window:", minimum_window_substring("ADOBECODEBANC", "ABC"))