package com.pythonproblems.solutions;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.junit.jupiter.api.Test;

/**
 * Question: Count case-insensitive word occurrences in a text.
 * Solution explanation: Normalize case, split on non-word separators, and accumulate counts in a map.
 */
public final class WordFrequenciesTest {
    public static Map<String, Integer> count(String text) {
        Map<String, Integer> frequencies = new HashMap<>();
        String normalized = text.toLowerCase(Locale.ROOT).trim();
        if (normalized.isEmpty()) {
            return frequencies;
        }
        for (String word : normalized.split("[^\\p{L}\\p{N}_]+")) {
            frequencies.put(word, frequencies.getOrDefault(word, 0) + 1);
        }
        return frequencies;
    }

    @Test
    void countsWordsIgnoringCaseAndPunctuation() {
        Map<String, Integer> result = count("Hello, hello Java!");
        assertEquals(Integer.valueOf(2), result.get("hello"));
        assertEquals(Integer.valueOf(1), result.get("java"));
        System.out.println("Word frequencies = " + result);

        Map<String, Integer> emptyResult = count("...");
        assertEquals(Collections.emptyMap(), emptyResult);
        System.out.println("Word frequencies for punctuation = " + emptyResult);
    }

    public static void main(String[] args) {
        new WordFrequenciesTest().countsWordsIgnoringCaseAndPunctuation();
    }
}