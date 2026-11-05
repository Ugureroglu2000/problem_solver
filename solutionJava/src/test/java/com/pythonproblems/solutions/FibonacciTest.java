package com.pythonproblems.solutions;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/**
 * Question: Return the Fibonacci number at index n.
 * Solution explanation: Advance two previous values iteratively to compute the result in linear time.
 */
public final class FibonacciTest {
    public static long nth(int n) {
        if (n < 0 || n > 92) {
            throw new IllegalArgumentException("n must be between 0 and 92");
        }
        long previous = 0;
        long current = 1;
        for (int index = 0; index < n; index++) {
            long next = previous + current;
            previous = current;
            current = next;
        }
        return previous;
    }

    @Test
    void calculatesFibonacciNumber() {
        long result = nth(10);
        assertEquals(55, result);
        System.out.println("Fibonacci 10 = " + result);
    }

    public static void main(String[] args) {
        new FibonacciTest().calculatesFibonacciNumber();
    }
}