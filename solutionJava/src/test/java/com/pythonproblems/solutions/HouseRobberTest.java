package com.pythonproblems.solutions;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/**
 * Question: Choose non-adjacent house values to maximize the total amount.
 * Solution explanation: Keep rolling best totals for choices ending one and two houses back.
 */
public final class HouseRobberTest {
    public static long maximumAmount(int[] values) {
        long twoBack = 0;
        long oneBack = 0;
        for (int value : values) {
            long current = Math.max(oneBack, twoBack + value);
            twoBack = oneBack;
            oneBack = current;
        }
        return oneBack;
    }

    @Test
    void maximizesHouseRobberAmount() {
        long result = maximumAmount(new int[]{2, 7, 9, 3, 1});
        assertEquals(12, result);
        System.out.println("Maximum house-robber amount = " + result);

        long emptyResult = maximumAmount(new int[0]);
        assertEquals(0, emptyResult);
        System.out.println("Maximum house-robber amount for empty input = " + emptyResult);
    }

    public static void main(String[] args) {
        new HouseRobberTest().maximizesHouseRobberAmount();
    }
}