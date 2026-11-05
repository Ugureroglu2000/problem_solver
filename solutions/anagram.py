"""
Anagram Checker
Question: Decide whether two strings contain the same letters and counts.
Solution explanation: Normalize case and spaces, then compare sorted letters or count each character.
An anagram is a word or phrase formed by rearranging the letters of another.
"""


def is_anagram(str1, str2):
    """
    Check if two strings are anagrams.
    
    Args:
        str1 (str): First string
        str2 (str): Second string
    
    Returns:
        bool: True if anagrams, False otherwise
    """
    # Remove spaces and convert to lowercase
    str1 = str1.replace(" ", "").lower()
    str2 = str2.replace(" ", "").lower()
    
    # Check if lengths are equal
    if len(str1) != len(str2):
        return False
    
    # Sort and compare
    return sorted(str1) == sorted(str2)


def is_anagram_optimized(str1, str2):
    """
    Optimized anagram check using character frequency counting.
    
    Args:
        str1 (str): First string
        str2 (str): Second string
    
    Returns:
        bool: True if anagrams, False otherwise
    """
    # Remove spaces and convert to lowercase
    str1 = str1.replace(" ", "").lower()
    str2 = str2.replace(" ", "").lower()
    
    # Check if lengths are equal
    if len(str1) != len(str2):
        return False
    
    # Count character frequencies
    char_count = {}
    
    for char in str1:
        char_count[char] = char_count.get(char, 0) + 1
    
    for char in str2:
        if char not in char_count:
            return False
        char_count[char] -= 1
        if char_count[char] < 0:
            return False
    
    return True


if __name__ == "__main__":
    print("=" * 50)
    print("ANAGRAM CHECKER")
    print("=" * 50)
    
    test_cases = [
        ("listens", "silents"),
        # ("hello", "world"),
        # ("Astronomer", "Moon starrer"),
        # ("python", "typhon"),
        # ("abc", "def"),
        # ("The Eyes", "They See"),
    ]
    
    print("\nMethod 1: Sorting Approach")
    print("-" * 50)
    for str1, str2 in test_cases:
        result = is_anagram(str1, str2)
        print(f"'{str1}' and '{str2}': {result}")
    
    print("\n\nMethod 2: Frequency Counting (Optimized)")
    print("-" * 50)
    for str1, str2 in test_cases:
        result = is_anagram_optimized(str1, str2)
        print(f"'{str1}' and '{str2}': {result}")
