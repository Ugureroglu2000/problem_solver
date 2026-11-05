package com.pythonproblems.solutions;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/**
 * Question: Find the longest substring that contains no repeated characters.
 * Solution explanation: Slide a window forward and use each character's last-seen index to move its start.
 */
public final class LongestSubstringWithoutRepeatingTest {
    public static int length(String text) {
        java.util.Map<Character, Integer> lastSeen = new java.util.HashMap<>();
        int start = 0;
        int longest = 0;
        for (int index = 0; index < text.length(); index++) {
            char character = text.charAt(index);
            Integer previous = lastSeen.get(character);
            if (previous != null && previous >= start) {
                start = previous + 1;
            }
            lastSeen.put(character, index);
            longest = Math.max(longest, index - start + 1);
        }
        return longest;
    }

    @Test
    void findsLongestSubstringWithoutRepeatingCharacters() {
        int result = length("abcabcbb");
        assertEquals(3, result);
        System.out.println("Longest non-repeating substring length = " + result);

        int emptyResult = length("");
        assertEquals(0, emptyResult);
        System.out.println("Longest non-repeating substring length for empty input = " + emptyResult);
    }

    public static void main(String[] args) {
        new LongestSubstringWithoutRepeatingTest()
                .findsLongestSubstringWithoutRepeatingCharacters();
    }
}