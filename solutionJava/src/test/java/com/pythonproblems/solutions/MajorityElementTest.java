package com.pythonproblems.solutions;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;

/**
 * Question: Find a value occurring more than half the time, or return null if none exists.
 * Solution explanation: Use Boyer-Moore voting to find a candidate, then verify its frequency.
 */
public final class MajorityElementTest {
    public static Integer find(int[] numbers) {
        Integer candidate = null;
        int balance = 0;
        for (int number : numbers) {
            if (balance == 0) {
                candidate = number;
            }
            balance += number == candidate ? 1 : -1;
        }
        if (candidate == null) {
            return null;
        }
        int occurrences = 0;
        for (int number : numbers) {
            if (number == candidate) {
                occurrences++;
            }
        }
        return occurrences > numbers.length / 2 ? candidate : null;
    }

    @Test
    void returnsMajorityOnlyWhenItExceedsHalf() {
        Integer result = find(new int[]{2, 2, 1, 2, 3, 2, 2});
        assertEquals(Integer.valueOf(2), result);
        System.out.println("Majority element = " + result);

        Integer noMajority = find(new int[]{1, 2, 3});
        assertNull(noMajority);
        System.out.println("Majority element without a majority = " + noMajority);
    }

    public static void main(String[] args) {
        new MajorityElementTest().returnsMajorityOnlyWhenItExceedsHalf();
    }
}