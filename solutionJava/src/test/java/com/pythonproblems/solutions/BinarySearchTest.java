package com.pythonproblems.solutions;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/**
 * Question: Find the first index of a target in a sorted array, or -1 if absent.
 * Solution explanation: Use a lower-bound binary search to shrink the candidate range in logarithmic time.
 */
public final class BinarySearchTest {
    public static int find(int[] sortedNumbers, int target) {
        int left = 0;
        int right = sortedNumbers.length;
        while (left < right) {
            int middle = left + (right - left) / 2;
            if (sortedNumbers[middle] < target) {
                left = middle + 1;
            } else {
                right = middle;
            }
        }
        return left < sortedNumbers.length && sortedNumbers[left] == target ? left : -1;
    }

    @Test
    void binarySearchReturnsFirstMatchOrMinusOne() {
        int result = find(new int[]{1, 2, 2, 4}, 2);
        assertEquals(1, result);
        System.out.println("Binary search index for 2 = " + result);

        int missingResult = find(new int[]{1, 2, 4}, 3);
        assertEquals(-1, missingResult);
        System.out.println("Binary search index for missing 3 = " + missingResult);
    }

    public static void main(String[] args) {
        new BinarySearchTest().binarySearchReturnsFirstMatchOrMinusOne();
    }
}