package com.pythonproblems.solutions;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

/**
 * Question: Find the shortest substring containing every target character with its required count.
 * Solution explanation: Expand a character-count window until valid, then shrink it while it stays valid.
 */
public final class MinimumWindowSubstringTest {
    public static String find(String text, String target) {
        if (text.isEmpty() || target.isEmpty()) {
            return "";
        }
        Map<Character, Integer> needed = new HashMap<>();
        for (char character : target.toCharArray()) {
            needed.put(character, needed.getOrDefault(character, 0) + 1);
        }
        int missing = target.length();
        int left = 0;
        int bestStart = 0;
        int bestLength = text.length() + 1;
        for (int right = 0; right < text.length(); right++) {
            char character = text.charAt(right);
            int count = needed.getOrDefault(character, 0);
            if (count > 0) {
                missing--;
            }
            needed.put(character, count - 1);
            if (missing == 0) {
                while (needed.get(text.charAt(left)) < 0) {
                    char leftCharacter = text.charAt(left++);
                    needed.put(leftCharacter, needed.get(leftCharacter) + 1);
                }
                int windowLength = right - left + 1;
                if (windowLength < bestLength) {
                    bestStart = left;
                    bestLength = windowLength;
                }
                char leftCharacter = text.charAt(left++);
                needed.put(leftCharacter, needed.get(leftCharacter) + 1);
                missing++;
            }
        }
        return bestLength > text.length()
                ? ""
                : text.substring(bestStart, bestStart + bestLength);
    }

    @Test
    void findsMinimumWindowSubstring() {
        String result = find("ADOBECODEBANC", "ABC");
        assertEquals("BANC", result);
        System.out.println("Minimum window = " + result);

        String noWindowResult = find("a", "aa");
        assertEquals("", noWindowResult);
        System.out.println("Minimum window when no match exists = '" + noWindowResult + "'");
    }

    public static void main(String[] args) {
        new MinimumWindowSubstringTest().findsMinimumWindowSubstring();
    }
}