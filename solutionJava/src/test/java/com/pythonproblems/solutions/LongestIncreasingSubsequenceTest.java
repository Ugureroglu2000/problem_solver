package com.pythonproblems.solutions;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/**
 * Question: Find the length of the longest strictly increasing subsequence.
 * Solution explanation: Maintain the smallest tail for each subsequence length using binary search.
 */
public final class LongestIncreasingSubsequenceTest {
    public static int length(int[] numbers) {
        int[] tails = new int[numbers.length];
        int size = 0;
        for (int number : numbers) {
            int left = 0;
            int right = size;
            while (left < right) {
                int middle = left + (right - left) / 2;
                if (tails[middle] < number) {
                    left = middle + 1;
                } else {
                    right = middle;
                }
            }
            tails[left] = number;
            if (left == size) {
                size++;
            }
        }
        return size;
    }

    @Test
    void findsLongestStrictlyIncreasingSubsequenceLength() {
        int result = length(new int[]{10, 9, 2, 5, 3, 7, 101, 18});
        assertEquals(4, result);
        System.out.println("Longest increasing subsequence length = " + result);

        int repeatedValuesResult = length(new int[]{4, 4, 4});
        assertEquals(1, repeatedValuesResult);
        System.out.println("Longest increasing subsequence length for repeated values = "
                + repeatedValuesResult);
    }

    public static void main(String[] args) {
        new LongestIncreasingSubsequenceTest()
                .findsLongestStrictlyIncreasingSubsequenceLength();
    }
}