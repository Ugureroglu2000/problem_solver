package com.pythonproblems.solutions;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.Test;

/**
 * Question: Return each repeated array value once, in the order it first repeats.
 * Solution explanation: Track seen and already-reported values with hash sets.
 */
public final class DuplicatesTest {
    public static List<Integer> find(int[] numbers) {
        Set<Integer> seen = new HashSet<>();
        Set<Integer> recorded = new HashSet<>();
        List<Integer> duplicates = new ArrayList<>();
        for (int number : numbers) {
            if (!seen.add(number) && recorded.add(number)) {
                duplicates.add(number);
            }
        }
        return duplicates;
    }

    @Test
    void findsDuplicatesOnceInEncounterOrder() {
        List<Integer> result = find(new int[]{1, 2, 3, 2, 4, 1, 1});
        assertEquals(Arrays.asList(2, 1), result);
        System.out.println("Duplicates = " + result);

        List<Integer> emptyResult = find(new int[0]);
        assertEquals(java.util.Collections.emptyList(), emptyResult);
        System.out.println("Duplicates in empty array = " + emptyResult);
    }

    public static void main(String[] args) {
        new DuplicatesTest().findsDuplicatesOnceInEncounterOrder();
    }
}