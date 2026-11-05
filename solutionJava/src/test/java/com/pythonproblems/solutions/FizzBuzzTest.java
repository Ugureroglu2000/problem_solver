package com.pythonproblems.solutions;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;

/**
 * Question: Produce values from one to n, replacing multiples of three and five with Fizz and Buzz.
 * Solution explanation: Check divisibility by 15 first, then by three and five, otherwise use the number.
 */
public final class FizzBuzzTest {
    public static List<String> generate(int n) {
        List<String> result = new java.util.ArrayList<>();
        for (int number = 1; number <= n; number++) {
            if (number % 15 == 0) {
                result.add("FizzBuzz");
            } else if (number % 3 == 0) {
                result.add("Fizz");
            } else if (number % 5 == 0) {
                result.add("Buzz");
            } else {
                result.add(Integer.toString(number));
            }
        }
        return result;
    }

    @Test
    void generatesFizzBuzzValues() {
        List<String> result = generate(6);
        assertEquals(Arrays.asList("1", "2", "Fizz", "4", "Buzz", "Fizz"), result);
        System.out.println("FizzBuzz through 6 = " + result);
    }

    public static void main(String[] args) {
        new FizzBuzzTest().generatesFizzBuzzValues();
    }
}