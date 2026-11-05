package com.pythonproblems.solutions;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import java.util.Arrays;
import org.junit.jupiter.api.Test;

/**
 * Question: Merge two sorted arrays into one sorted array.
 * Solution explanation: Compare the next unused values from each input, then append either remainder.
 */
public final class MergeSortedArraysTest {
    public static int[] merge(int[] first, int[] second) {
        int[] merged = new int[first.length + second.length];
        int firstIndex = 0;
        int secondIndex = 0;
        int outputIndex = 0;
        while (firstIndex < first.length && secondIndex < second.length) {
            if (first[firstIndex] <= second[secondIndex]) {
                merged[outputIndex++] = first[firstIndex++];
            } else {
                merged[outputIndex++] = second[secondIndex++];
            }
        }
        while (firstIndex < first.length) {
            merged[outputIndex++] = first[firstIndex++];
        }
        while (secondIndex < second.length) {
            merged[outputIndex++] = second[secondIndex++];
        }
        return merged;
    }

    @Test
    void mergesSortedArrays() {
        int[] result = merge(new int[]{1, 3, 5}, new int[]{2, 4, 6});
        assertArrayEquals(new int[]{1, 2, 3, 4, 5, 6}, result);
        System.out.println("Merged array = " + Arrays.toString(result));
    }

    public static void main(String[] args) {
        new MergeSortedArraysTest().mergesSortedArrays();
    }
}