package com.pythonproblems.solutions;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Question: Check whether text is a palindrome while ignoring punctuation and letter case.
 * Solution explanation: Compare alphanumeric characters from both ends, skipping non-alphanumeric ones.
 */
public final class PalindromeTest {
    public static boolean isPalindrome(String text) {
        int left = 0;
        int right = text.length() - 1;
        while (left < right) {
            while (left < right && !Character.isLetterOrDigit(text.charAt(left))) {
                left++;
            }
            while (left < right && !Character.isLetterOrDigit(text.charAt(right))) {
                right--;
            }
            if (Character.toLowerCase(text.charAt(left))
                    != Character.toLowerCase(text.charAt(right))) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    @Test
    void checksPalindromeIgnoringPunctuationAndCase() {
        boolean phraseResult = isPalindrome("A man, a plan, a canal: Panama");
        assertTrue(phraseResult);
        System.out.println("Palindrome: Panama phrase = " + phraseResult);

        boolean wordResult = isPalindrome("hello");
        assertFalse(wordResult);
        System.out.println("Palindrome: hello = " + wordResult);
    }

    public static void main(String[] args) {
        new PalindromeTest().checksPalindromeIgnoringPunctuationAndCase();
    }
}