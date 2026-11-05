package com.pythonproblems.solutions;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

/**
 * Question: Calculate n! for a non-negative n that fits in a long.
 * Solution explanation: Multiply the integers from two through n, using one accumulator.
 */
public final class FactorialTest {
    public static long calculate(int n) {
        if (n < 0 || n > 20) {
            throw new IllegalArgumentException("n must be between 0 and 20");
        }
        long result = 1;
        for (int value = 2; value <= n; value++) {
            result *= value;
        }
        return result;
    }

    @Test
    void calculatesFactorial() {
        long result = calculate(5);
        assertEquals(120, result);
        System.out.println("Factorial 5 = " + result);

        long zeroResult = calculate(0);
        assertEquals(1, zeroResult);
        System.out.println("Factorial 0 = " + zeroResult);

        assertThrows(IllegalArgumentException.class, () -> calculate(-1));
        System.out.println("Factorial negative input rejected = true");
    }

    public static void main(String[] args) {
        new FactorialTest().calculatesFactorial();
    }
}