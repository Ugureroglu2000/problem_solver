package com.pythonproblems.solutions;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

/**
 * Question: Find the second-largest distinct value in an integer array.
 * Solution explanation: Track the largest and second-largest distinct values in one pass.
 */
public final class SecondLargestTest {
    public static int find(int[] numbers) {
        Integer largest = null;
        Integer second = null;
        for (int number : numbers) {
            if (largest == null || number > largest) {
                second = largest;
                largest = number;
            } else if (number < largest && (second == null || number > second)) {
                second = number;
            }
        }
        if (second == null) {
            throw new IllegalArgumentException("at least two distinct values are required");
        }
        return second;
    }

    @Test
    void findsSecondLargestDistinctValue() {
        int result = find(new int[]{10, 5, 8, 10, 3});
        assertEquals(8, result);
        System.out.println("Second largest = " + result);
        assertThrows(IllegalArgumentException.class, () -> find(new int[]{4, 4}));
        System.out.println("Missing second distinct value rejected = true");
    }

    public static void main(String[] args) {
        new SecondLargestTest().findsSecondLargestDistinctValue();
    }
}