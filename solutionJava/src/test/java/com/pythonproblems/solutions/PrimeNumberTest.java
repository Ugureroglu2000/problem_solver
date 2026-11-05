package com.pythonproblems.solutions;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Question: Determine whether an integer is prime.
 * Solution explanation: Handle small and even values first, then test odd divisors through the square root.
 */
public final class PrimeNumberTest {
    public static boolean isPrime(int number) {
        if (number < 2) {
            return false;
        }
        if (number == 2) {
            return true;
        }
        if (number % 2 == 0) {
            return false;
        }
        for (int divisor = 3; divisor <= number / divisor; divisor += 2) {
            if (number % divisor == 0) {
                return false;
            }
        }
        return true;
    }

    @Test
    void checksPrimeNumbers() {
        boolean primeResult = isPrime(29);
        assertTrue(primeResult);
        System.out.println("Prime 29 = " + primeResult);

        boolean compositeResult = isPrime(100);
        assertFalse(compositeResult);
        System.out.println("Prime 100 = " + compositeResult);
    }

    public static void main(String[] args) {
        new PrimeNumberTest().checksPrimeNumbers();
    }
}