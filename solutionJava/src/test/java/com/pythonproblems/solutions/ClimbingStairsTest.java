package com.pythonproblems.solutions;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/**
 * Question: Count ways to climb n stairs using steps of one or two.
 * Solution explanation: Build the Fibonacci-style recurrence with two rolling values instead of a full table.
 */
public final class ClimbingStairsTest {
    public static long countWays(int stairs) {
        if (stairs < 0 || stairs > 91) {
            throw new IllegalArgumentException("stairs must be between 0 and 91");
        }
        long previous = 1;
        long current = 1;
        for (int step = 2; step <= stairs; step++) {
            long next = previous + current;
            previous = current;
            current = next;
        }
        return stairs == 0 ? 1 : current;
    }

    @Test
    void countsWaysToClimbStairs() {
        long result = countWays(4);
        assertEquals(5, result);
        System.out.println("Ways to climb 4 stairs = " + result);

        long zeroResult = countWays(0);
        assertEquals(1, zeroResult);
        System.out.println("Ways to climb 0 stairs = " + zeroResult);
    }

    public static void main(String[] args) {
        new ClimbingStairsTest().countsWaysToClimbStairs();
    }
}