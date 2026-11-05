package com.pythonproblems.solutions;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

/**
 * Question: Find two array indexes whose values add to a target, or report no pair.
 * Solution explanation: Store visited values and indexes in a map to find each complement in constant time.
 */
public final class TwoSumTest {
    public static int[] find(int[] numbers, int target) {
        Map<Integer, Integer> indexByValue = new HashMap<>();
        for (int index = 0; index < numbers.length; index++) {
            int complement = target - numbers[index];
            if (indexByValue.containsKey(complement)) {
                return new int[]{indexByValue.get(complement), index};
            }
            indexByValue.put(numbers[index], index);
        }
        return null;
    }

    @Test
    void findsPairAndReportsWhenNoPairExists() {
        int[] result = find(new int[]{2, 7, 11}, 9);
        assertArrayEquals(new int[]{0, 1}, result);
        System.out.println("TwoSum indexes = " + Arrays.toString(result));

        int[] noMatch = find(new int[]{1, 2}, 8);
        assertNull(noMatch);
        System.out.println("TwoSum with no match = " + Arrays.toString(noMatch));
    }

    public static void main(String[] args) {
        new TwoSumTest().findsPairAndReportsWhenNoPairExists();
    }
}