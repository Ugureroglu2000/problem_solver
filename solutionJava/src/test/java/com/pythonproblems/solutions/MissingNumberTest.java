package com.pythonproblems.solutions;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/**
 * Question: Find the one missing value from distinct numbers in the range zero through n.
 * Solution explanation: XOR the expected range and input values so matching values cancel out.
 */
public final class MissingNumberTest {
    public static int find(int[] numbers) {
        int missing = numbers.length;
        for (int index = 0; index < numbers.length; index++) {
            missing ^= index ^ numbers[index];
        }
        return missing;
    }

    @Test
    void findsMissingNumber() {
        int result = find(new int[]{3, 0, 1});
        assertEquals(2, result);
        System.out.println("Missing number = " + result);
    }

    public static void main(String[] args) {
        new MissingNumberTest().findsMissingNumber();
    }
}