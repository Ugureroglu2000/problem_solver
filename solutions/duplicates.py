"""Question: Return each repeated value once, in the order it first repeats.
Solution explanation: Track visited values and already-reported duplicates with sets.
"""


def find_duplicates(numbers):
    """Return each duplicated value once, in the order it repeats."""
    seen = set()
    duplicates = []
    recorded = set()

    for number in numbers:
        if number in seen and number not in recorded:
            duplicates.append(number)
            recorded.add(number)
        seen.add(number)

    return duplicates


if __name__ == "__main__":
    assert find_duplicates([1, 2, 3, 2, 4, 1, 1]) == [2, 1]
    print("Duplicates:", find_duplicates([1, 2, 3, 2, 4, 1, 1]))