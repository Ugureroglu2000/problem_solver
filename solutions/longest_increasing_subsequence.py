"""Question: Find the length of the longest strictly increasing subsequence.
Solution explanation: Maintain the smallest tail for each length and find its position with binary search.
"""

from bisect import bisect_left


def longest_increasing_subsequence(numbers):
    """Return the LIS length using an O(n log n) tails list."""
    tails = []
    for number in numbers:
        position = bisect_left(tails, number)
        if position == len(tails):
            tails.append(number)
        else:
            tails[position] = number
    return len(tails)


if __name__ == "__main__":
    assert longest_increasing_subsequence([10, 9, 2, 5, 3, 7, 101, 18]) == 4
    assert longest_increasing_subsequence([4, 4, 4]) == 1
    print("LIS length:", longest_increasing_subsequence([10, 9, 2, 5, 3, 7, 101, 18]))