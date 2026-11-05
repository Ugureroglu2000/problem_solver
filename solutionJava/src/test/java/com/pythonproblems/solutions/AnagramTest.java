package com.pythonproblems.solutions;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import org.junit.jupiter.api.Test;

/**
 * Question: Check whether strings are anagrams and find all anagram-substring start indexes.
 * Solution explanation: Compare normalized character counts; use a fixed-size sliding window for substring matches.
 */
class AnagramTest {
    @Test
    void detectsAnagramsIgnoringSpacesAndCase() {
        boolean dormitoryResult = areAnagrams("Dormitory", "Dirty room");
        boolean listenResult = areAnagrams("listen", "silent");
        assertTrue(dormitoryResult);
        assertTrue(listenResult);
        System.out.println("Anagrams: Dormitory / Dirty room = " + dormitoryResult);
        System.out.println("Anagrams: listen / silent = " + listenResult);
    }

    @Test
    void rejectsStringsWithDifferentCharacterCounts() {
        boolean helloResult = areAnagrams("hello", "world");
        boolean repeatedLetterResult = areAnagrams("aab", "abb");
        assertFalse(helloResult);
        assertFalse(repeatedLetterResult);
        System.out.println("Anagrams: hello / world = " + helloResult);
        System.out.println("Anagrams: aab / abb = " + repeatedLetterResult);
    }

    @Test
    void findsAllAnagramStartingIndexes() {
        List<Integer> result = findAnagrams("cbaebabacd", "abc");
        assertEquals(java.util.Arrays.asList(0, 6), result);
        System.out.println("Anagram substring indexes = " + result);

        List<Integer> overlappingResult = findAnagrams("abab", "ab");
        assertEquals(java.util.Arrays.asList(0, 1, 2), overlappingResult);
        System.out.println("Overlapping anagram substring indexes = " + overlappingResult);

        List<Integer> noMatchResult = findAnagrams("abcdef", "xyz");
        assertEquals(java.util.Collections.emptyList(), noMatchResult);
        System.out.println("Anagram substring indexes with no match = " + noMatchResult);
    }

    public static boolean areAnagrams(String first, String second) {
        String normalizedFirst = normalize(first);
        String normalizedSecond = normalize(second);
        if (normalizedFirst.length() != normalizedSecond.length()) {
            return false;
        }

        Map<Character, Integer> counts = new HashMap<>();
        for (char character : normalizedFirst.toCharArray()) {
            counts.put(character, counts.getOrDefault(character, 0) + 1);
        }
        for (char character : normalizedSecond.toCharArray()) {
            int count = counts.getOrDefault(character, 0);
            if (count == 0) {
                return false;
            }
            if (count == 1) {
                counts.remove(character);
            } else {
                counts.put(character, count - 1);
            }
        }
        return true;
    }

    public static List<Integer> findAnagrams(String text, String pattern) {
        List<Integer> indexes = new ArrayList<>();
        if (pattern.isEmpty() || text.length() < pattern.length()) {
            return indexes;
        }

        Map<Character, Integer> needed = new HashMap<>();
        for (char character : pattern.toCharArray()) {
            needed.put(character, needed.getOrDefault(character, 0) + 1);
        }

        int left = 0;
        int unmatched = pattern.length();
        for (int right = 0; right < text.length(); right++) {
            char incoming = text.charAt(right);
            int incomingCount = needed.getOrDefault(incoming, 0);
            if (incomingCount > 0) {
                unmatched--;
            }
            needed.put(incoming, incomingCount - 1);

            if (right - left + 1 > pattern.length()) {
                char outgoing = text.charAt(left++);
                int outgoingCount = needed.get(outgoing) + 1;
                if (outgoingCount > 0) {
                    unmatched++;
                }
                needed.put(outgoing, outgoingCount);
            }

            if (unmatched == 0) {
                indexes.add(left);
            }
        }
        return indexes;
    }

    private static String normalize(String text) {
        return text.replace(" ", "").toLowerCase(Locale.ROOT);
    }

    public static void main(String[] args) {
        String first = args.length > 0 ? args[0] : "listen";
        String second = args.length > 1 ? args[1] : "silent";
        System.out.println("Anagram check: " + areAnagrams(first, second));
        System.out.println("Anagram substring indexes: " + findAnagrams("cbaebabacd", "abc"));
    }
}