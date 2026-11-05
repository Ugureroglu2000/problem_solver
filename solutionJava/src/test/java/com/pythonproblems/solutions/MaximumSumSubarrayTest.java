package com.pythonproblems.solutions;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

/**
 * Question: Find the largest sum among all non-empty contiguous subarrays.
 * Solution explanation: Kadane's algorithm tracks the best sum ending at each position and the overall best.
 */
public final class MaximumSumSubarrayTest {
    public static long find(int[] numbers) {
        if (numbers.length == 0) {
            throw new IllegalArgumentException("numbers must not be empty");
        }
        long bestEndingHere = numbers[0];
        long bestOverall = numbers[0];
        for (int index = 1; index < numbers.length; index++) {
            bestEndingHere = Math.max(numbers[index], bestEndingHere + numbers[index]);
            bestOverall = Math.max(bestOverall, bestEndingHere);
        }
        return bestOverall;
    }

    @Test
    void findsMaximumContiguousSubarraySum() {
        long result = find(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4});
        assertEquals(6, result);
        System.out.println("Maximum subarray sum = " + result);

        long allNegativeResult = find(new int[]{-5, -2, -8});
        assertEquals(-2, allNegativeResult);
        System.out.println("Maximum subarray sum for all-negative input = " + allNegativeResult);
        assertThrows(IllegalArgumentException.class, () -> find(new int[0]));
        System.out.println("Empty subarray input rejected = true");
    }

    public static void main(String[] args) {
        new MaximumSumSubarrayTest().findsMaximumContiguousSubarraySum();
    }
}