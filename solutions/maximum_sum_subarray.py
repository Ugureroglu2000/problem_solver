"""Question: Find the maximum sum among all non-empty contiguous subarrays.
Solution explanation: Kadane's algorithm tracks the best sum ending here and the overall maximum.
"""


def maximum_sum_subarray(numbers):
    """Return the maximum contiguous-subarray sum using Kadane's algorithm."""
    if not numbers:
        raise ValueError("numbers must not be empty")

    best_ending_here = best_overall = numbers[0]
    for number in numbers[1:]:
        best_ending_here = max(number, best_ending_here + number)
        best_overall = max(best_overall, best_ending_here)
    return best_overall


if __name__ == "__main__":
    assert maximum_sum_subarray([-2, 1, -3, 4, -1, 2, 1, -5, 4]) == 6
    assert maximum_sum_subarray([-5, -2, -8]) == -2
    print("Maximum subarray sum:", maximum_sum_subarray([-2, 1, -3, 4, -1, 2, 1, -5, 4]))