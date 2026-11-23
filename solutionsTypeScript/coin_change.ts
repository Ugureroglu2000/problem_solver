export function coinChange(coins: number[], amount: number): number {
  if (amount < 0) throw new RangeError("amount cannot be negative");
  if (coins.some((coin) => coin <= 0)) {
    throw new RangeError("coin values must be positive");
  }

  const best = Array<number>(amount + 1).fill(amount + 1);
  best[0] = 0;
  for (let currentAmount = 1; currentAmount <= amount; currentAmount += 1) {
    for (const coin of coins) {
      if (coin <= currentAmount) {
        best[currentAmount] = Math.min(
          best[currentAmount],
          best[currentAmount - coin] + 1,
        );
      }
    }
  }
  return best[amount] <= amount ? best[amount] : -1;
}
