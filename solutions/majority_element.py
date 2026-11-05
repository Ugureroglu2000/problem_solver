"""Question: Find a value occurring more than half the time, or return None.
Solution explanation: Use Boyer-Moore voting to choose a candidate, then verify its count.
"""


def majority_element(numbers):
    """Return the majority value, or None if no majority exists."""
    candidate = None
    count = 0

    for number in numbers:
        if count == 0:
            candidate = number
        count += 1 if number == candidate else -1

    if candidate is not None and numbers.count(candidate) > len(numbers) // 2:
        return candidate
    return None


if __name__ == "__main__":
    assert majority_element([2, 2, 1, 2, 3, 2, 2]) == 2
    assert majority_element([1, 2, 3]) is None
    print("Majority:", majority_element([2, 2, 1, 2, 3, 2, 2]))