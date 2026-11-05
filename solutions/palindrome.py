"""
Palindrome Checker
Question: Check whether text reads the same in both directions, ignoring punctuation and case.
Solution explanation: Compare alphanumeric characters from both ends while skipping other characters.
"""


def is_palindrome(text):
    """
    Check if a string is a palindrome.
    
    Args:
        text (str): Input string
    
    Returns:
        bool: True if palindrome, False otherwise
    """
    # Remove spaces and special characters, convert to lowercase
    cleaned = ''.join(char.lower() for char in text if char.isalnum())
    
    # Compare with reverse
    return cleaned == cleaned[::-1]


def is_palindrome_two_pointer(text):
    """
    Check palindrome using two-pointer approach.
    
    Args:
        text (str): Input string
    
    Returns:
        bool: True if palindrome, False otherwise
    """
    cleaned = ''.join(char.lower() for char in text if char.isalnum())
    
    left, right = 0, len(cleaned) - 1
    
    while left < right:
        if cleaned[left] != cleaned[right]:
            return False
        left += 1
        right -= 1
    
    return True


if __name__ == "__main__":
    print("=" * 50)
    print("PALINDROME CHECKER")
    print("=" * 50)
    
    test_cases = [
        "racecar",
        "A man, a plan, a canal: Panama",
        "hello",
        "Madam",
        "12321",
        "Was it a car or a cat I saw?",
        "python",
    ]
    
    print("\nMethod 1: String Reversal")
    print("-" * 50)
    for text in test_cases:
        result = is_palindrome(text)
        print(f"'{text}': {result}")
    
    print("\n\nMethod 2: Two-Pointer Approach")
    print("-" * 50)
    for text in test_cases:
        result = is_palindrome_two_pointer(text)
        print(f"'{text}': {result}")
