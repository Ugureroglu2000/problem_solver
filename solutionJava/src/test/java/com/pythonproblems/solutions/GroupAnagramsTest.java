package com.pythonproblems.solutions;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

/**
 * Question: Group words that contain the same characters.
 * Solution explanation: Sort each word's characters to form a shared map key for its anagram group.
 */
public final class GroupAnagramsTest {
    public static List<List<String>> group(List<String> words) {
        Map<String, List<String>> groups = new LinkedHashMap<>();
        for (String word : words) {
            char[] letters = word.toCharArray();
            Arrays.sort(letters);
            String key = new String(letters);
            groups.computeIfAbsent(key, ignored -> new ArrayList<>()).add(word);
        }
        return new ArrayList<>(groups.values());
    }

    @Test
    void groupsAnagrams() {
        List<List<String>> result = group(Arrays.asList("eat", "tea", "tan", "ate", "nat", "bat"));
        List<List<String>> expected = Arrays.asList(
                Arrays.asList("eat", "tea", "ate"),
                Arrays.asList("tan", "nat"),
                java.util.Collections.singletonList("bat"));
        assertEquals(expected, result);
        System.out.println("Anagram groups = " + result);
    }

    public static void main(String[] args) {
        new GroupAnagramsTest().groupsAnagrams();
    }
}