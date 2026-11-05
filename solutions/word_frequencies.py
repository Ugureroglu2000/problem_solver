"""Question: Count case-insensitive word occurrences in text.
Solution explanation: Lowercase the text, split it into words, and accumulate counts in a dictionary.
"""

import re


def word_frequencies(text):
    """Return a dictionary of lowercase words and their counts."""
    frequencies = {}
    for word in re.findall(r"\b\w+\b", text.lower()):
        frequencies[word] = frequencies.get(word, 0) + 1
    return frequencies


if __name__ == "__main__":
    frequencies = word_frequencies("Hello, world! Hello Python.")
    assert frequencies == {"hello": 2, "world": 1, "python": 1}
    print("Word frequencies:", frequencies)