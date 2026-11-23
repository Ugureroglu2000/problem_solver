export function factorial(n: number): number {
  if (n < 0) throw new RangeError("factorial is not defined for negative integers");

  let result = 1;
  for (let value = 2; value <= n; value += 1) result *= value;
  return result;
}
