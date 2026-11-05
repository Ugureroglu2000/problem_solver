"""
Reverse String
Question: Reverse a string and optionally reverse the order of its words.
Solution explanation: Show slicing, loop, and recursive character reversal plus reversed word order.
"""


def reverse_string_simple(text):
    """
    Reverse a string using slicing.
    
    Args:
        text (str): Input string
    
    Returns:
        str: Reversed string
    """
    return text[::-1]


def reverse_string_loop(text):
    """
    Reverse a string using a loop.
    
    Args:
        text (str): Input string
    
    Returns:
        str: Reversed string
    """
    reversed_str = ""
    for char in text:
        reversed_str = char + reversed_str
    return reversed_str


def reverse_string_recursion(text):
    """
    Reverse a string using recursion.
    
    Args:
        text (str): Input string
    
    Returns:
        str: Reversed string
    """
    if len(text) == 0:
        return text
    return reverse_string_recursion(text[1:]) + text[0]


def reverse_words(text):
    """
    Reverse the order of words in a string.
    
    Args:
        text (str): Input string
    
    Returns:
        str: String with words reversed
    """
    words = text.split()
    return ' '.join(reversed(words))


if __name__ == "__main__":
    print("=" * 50)
    print("REVERSE STRING")
    print("=" * 50)
    
    test_strings = [
        "hello",
        "Python",
        "12345",
        "Race car",
        "Hello World!",
    ]
    
    print("\nMethod 1: Slicing (Most Pythonic)")
    print("-" * 50)
    for text in test_strings:
        result = reverse_string_simple(text)
        print(f"'{text}' → '{result}'")
    
    print("\n\nMethod 2: Loop")
    print("-" * 50)
    for text in test_strings:
        result = reverse_string_loop(text)
        print(f"'{text}' → '{result}'")
    
    print("\n\nMethod 3: Recursion")
    print("-" * 50)
    for text in test_strings:
        result = reverse_string_recursion(text)
        print(f"'{text}' → '{result}'")
    
    print("\n\nBonus: Reverse Words Order")
    print("-" * 50)
    test_phrases = [
        "Hello World",
        "Python is awesome",
        "I love coding",
    ]
    for phrase in test_phrases:
        result = reverse_words(phrase)
        print(f"'{phrase}' → '{result}'")
