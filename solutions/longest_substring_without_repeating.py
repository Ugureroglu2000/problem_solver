"""Question: Find the length of the longest substring without repeated characters.
Solution explanation: Slide a window and move its start past any repeated character's last position.
"""


def longest_substring_without_repeating(text):
    """Return the length of the longest substring without repeated characters."""
    last_seen = {}
    start = 0
    longest = 0

    for index, character in enumerate(text):
        if character in last_seen and last_seen[character] >= start:
            start = last_seen[character] + 1
        last_seen[character] = index
        longest = max(longest, index - start + 1)

    return longest


if __name__ == "__main__":
    assert longest_substring_without_repeating("abcabcbb") == 3
    assert longest_substring_without_repeating("bbbbb") == 1
    assert longest_substring_without_repeating("") == 0
    print("Longest length:", longest_substring_without_repeating("abcabcbb"))