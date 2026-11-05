"""Question: Move zeros to the end while preserving the order of nonzero values.
Solution explanation: Compact nonzero values in place, then fill the remaining positions with zeros.
"""


def move_zeros(numbers):
    """Move zeros in place and return the same list."""
    write_index = 0
    for number in numbers:
        if number != 0:
            numbers[write_index] = number
            write_index += 1

    numbers[write_index:] = [0] * (len(numbers) - write_index)
    return numbers


if __name__ == "__main__":
    values = [0, 1, 0, 3, 12]
    assert move_zeros(values) == [1, 3, 12, 0, 0]
    print("After moving zeros:", values)