"""Question: Find a target's first index in a sorted list, or -1 if absent.
Solution explanation: Use a lower-bound binary search to halve the candidate range each step.
"""


def binary_search(numbers, target):
    """Return the first matching index, or -1 when target is absent."""
    left = 0
    right = len(numbers)

    while left < right:
        middle = (left + right) // 2
        if numbers[middle] < target:
            left = middle + 1
        else:
            right = middle

    if left < len(numbers) and numbers[left] == target:
        return left
    return -1


if __name__ == "__main__":
    assert binary_search([1, 2, 2, 4, 7], 2) == 1
    assert binary_search([1, 2, 4, 7], 3) == -1
    print("Index of 7:", binary_search([1, 2, 4, 7], 7))