"""Question: Find two indexes whose values add up to a target, or return None.
Solution explanation: Store visited values and indexes in a dictionary to look up each complement.
"""


def two_sum(numbers, target):
    """Return a pair of indices, or None when no pair sums to target."""
    indexes_by_value = {}
    for index, number in enumerate(numbers):
        complement = target - number
        if complement in indexes_by_value:
            return indexes_by_value[complement], index
        indexes_by_value[number] = index
    return None


if __name__ == "__main__":
    assert two_sum([2, 7, 11, 15], 9) == (0, 1)
    assert two_sum([1, 2, 3], 10) is None
    print("Matching indices:", two_sum([2, 7, 11, 15], 9))