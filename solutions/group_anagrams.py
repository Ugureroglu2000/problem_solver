"""Question: Group words that contain the same characters.
Solution explanation: Sort each word's letters and use the sorted form as its group key.
"""


def group_anagrams(words):
    """Return anagram groups, preserving input order within each group."""
    groups_by_letters = {}
    for word in words:
        key = tuple(sorted(word))
        groups_by_letters.setdefault(key, []).append(word)
    return list(groups_by_letters.values())


if __name__ == "__main__":
    groups = group_anagrams(["eat", "tea", "tan", "ate", "nat", "bat"])
    assert groups == [["eat", "tea", "ate"], ["tan", "nat"], ["bat"]]
    print("Anagram groups:", groups)