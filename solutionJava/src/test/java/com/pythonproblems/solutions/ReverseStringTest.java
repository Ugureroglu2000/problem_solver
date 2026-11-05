package com.pythonproblems.solutions;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/**
 * Question: Return the characters of a string in reverse order.
 * Solution explanation: Use StringBuilder's reverse operation to create the reversed string.
 */
public final class ReverseStringTest {
    public static String reverse(String text) {
        return new StringBuilder(text).reverse().toString();
    }

    @Test
    void reversesString() {
        String result = reverse("hello");
        assertEquals("olleh", result);
        System.out.println("ReverseString: hello = " + result);
    }

    public static void main(String[] args) {
        new ReverseStringTest().reversesString();
    }
}