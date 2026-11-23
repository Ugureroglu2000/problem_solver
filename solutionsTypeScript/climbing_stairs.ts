export function climbingStairs(n: number): number {
  if (n < 0) throw new RangeError("number of stairs cannot be negative");

  let previous = 1;
  let current = 1;
  for (let step = 0; step < n; step += 1) {
    [previous, current] = [current, previous + current];
  }
  return previous;
}
