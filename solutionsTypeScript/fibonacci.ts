export function fibonacciRecursive(n: number): number {
  if (n <= 0) return 0;
  if (n === 1) return 1;
  return fibonacciRecursive(n - 1) + fibonacciRecursive(n - 2);
}

export function fibonacciIterative(n: number): number {
  if (n <= 0) return 0;
  if (n === 1) return 1;

  let previous = 0;
  let current = 1;
  for (let index = 2; index <= n; index += 1) {
    [previous, current] = [current, previous + current];
  }
  return current;
}

export function fibonacciSequence(n: number): number[] {
  if (n <= 0) return [];
  if (n === 1) return [0];

  const sequence = [0, 1];
  for (let index = 2; index < n; index += 1) {
    sequence.push(sequence[index - 1] + sequence[index - 2]);
  }
  return sequence;
}
