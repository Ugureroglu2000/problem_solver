"""Question: Merge two sorted arrays into one sorted array.
Solution explanation: Compare the next unused values, then append either remaining suffix.
"""


def merge_sorted_arrays(first, second):
    """Return a new sorted list containing both input lists."""
    merged = []
    first_index = 0
    second_index = 0

    while first_index < len(first) and second_index < len(second):
        if first[first_index] <= second[second_index]:
            merged.append(first[first_index])
            first_index += 1
        else:
            merged.append(second[second_index])
            second_index += 1

    merged.extend(first[first_index:])
    merged.extend(second[second_index:])
    return merged


if __name__ == "__main__":
    assert merge_sorted_arrays([1, 3, 5], [2, 4, 6]) == [1, 2, 3, 4, 5, 6]
    print("Merged:", merge_sorted_arrays([1, 3, 5], [2, 4, 6]))