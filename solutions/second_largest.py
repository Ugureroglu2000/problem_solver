"""Question: Find the second-largest distinct value in a sequence.
Solution explanation: Track the largest and second-largest distinct values in one pass.
"""


def second_largest(numbers):
    """Return the second-largest distinct number or raise ValueError."""
    largest = None
    second = None

    for number in numbers:
        if largest is None or number > largest:
            second = largest
            largest = number
        elif number < largest and (second is None or number > second):
            second = number

    if second is None:
        raise ValueError("at least two distinct numbers are required")
    return second


if __name__ == "__main__":
    assert second_largest([10, 5, 8, 10, 3]) == 8
    print("Second largest:", second_largest([10, 5, 8, 10, 3]))