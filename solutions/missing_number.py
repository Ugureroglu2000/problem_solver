"""Question: Find the one missing value from distinct numbers in the range 0 through n.
Solution explanation: Subtract the input sum from the expected range sum.
"""


def missing_number(numbers):
    """Return the missing number from the inclusive range 0..len(numbers)."""
    expected_total = len(numbers) * (len(numbers) + 1) // 2
    return expected_total - sum(numbers)


if __name__ == "__main__":
    assert missing_number([3, 0, 1]) == 2
    assert missing_number([9, 6, 4, 2, 3, 5, 7, 0, 1]) == 8
    print("Missing value:", missing_number([3, 0, 1]))