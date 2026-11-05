package com.pythonproblems.solutions;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import java.util.Arrays;
import org.junit.jupiter.api.Test;

/**
 * Question: Move all zeros to the end while preserving the order of nonzero values.
 * Solution explanation: Compact nonzero values in place, then fill the remaining slots with zeros.
 */
public final class MoveZerosTest {
    public static void move(int[] numbers) {
        int writeIndex = 0;
        for (int number : numbers) {
            if (number != 0) {
                numbers[writeIndex++] = number;
            }
        }
        while (writeIndex < numbers.length) {
            numbers[writeIndex++] = 0;
        }
    }

    @Test
    void movesZerosToTheEndStably() {
        int[] result = {0, 1, 0, 3, 12};
        move(result);
        assertArrayEquals(new int[]{1, 3, 12, 0, 0}, result);
        System.out.println("Array after moving zeros = " + Arrays.toString(result));
    }

    public static void main(String[] args) {
        new MoveZerosTest().movesZerosToTheEndStably();
    }
}