"""Question: Find the fewest coins needed to make an amount, or -1 if impossible.
Solution explanation: Dynamic programming stores the best coin count for every smaller amount.
"""


def coin_change(coins, amount):
    """Return the minimum coin count, or -1 if the amount cannot be made."""
    if amount < 0:
        raise ValueError("amount cannot be negative")
    if any(coin <= 0 for coin in coins):
        raise ValueError("coin values must be positive")

    best = [amount + 1] * (amount + 1)
    best[0] = 0
    for current_amount in range(1, amount + 1):
        for coin in coins:
            if coin <= current_amount:
                best[current_amount] = min(
                    best[current_amount], best[current_amount - coin] + 1
                )

    return best[amount] if best[amount] <= amount else -1


if __name__ == "__main__":
    assert coin_change([1, 2, 5], 11) == 3
    assert coin_change([2], 3) == -1
    assert coin_change([], 0) == 0
    print("Fewest coins for 11:", coin_change([1, 2, 5], 11))