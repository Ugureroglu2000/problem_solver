package com.pythonproblems.solutions;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Arrays;
import org.junit.jupiter.api.Test;

/**
 * Question: Find the fewest supplied coins that make an amount, or return -1 if impossible.
 * Solution explanation: Dynamic programming stores the best coin count for each amount up to the target.
 */
public final class CoinChangeTest {
    public static int minimumCoins(int[] coins, int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("amount cannot be negative");
        }
        for (int coin : coins) {
            if (coin <= 0) {
                throw new IllegalArgumentException("coin values must be positive");
            }
        }
        int[] best = new int[amount + 1];
        Arrays.fill(best, amount + 1);
        best[0] = 0;
        for (int currentAmount = 1; currentAmount <= amount; currentAmount++) {
            for (int coin : coins) {
                if (coin <= currentAmount) {
                    best[currentAmount] = Math.min(
                            best[currentAmount], best[currentAmount - coin] + 1);
                }
            }
        }
        return best[amount] > amount ? -1 : best[amount];
    }

    @Test
    void findsMinimumCoinCountOrReportsImpossibleAmount() {
        int result = minimumCoins(new int[]{1, 2, 5}, 11);
        assertEquals(3, result);
        System.out.println("Minimum coins for 11 = " + result);

        int impossibleResult = minimumCoins(new int[]{2}, 3);
        assertEquals(-1, impossibleResult);
        System.out.println("Minimum coins for impossible amount 3 = " + impossibleResult);
    }

    public static void main(String[] args) {
        new CoinChangeTest().findsMinimumCoinCountOrReportsImpossibleAmount();
    }
}