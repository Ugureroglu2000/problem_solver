export function longestIncreasingSubsequence(numbers: number[]): number {
  const tails: number[] = [];
  for (const number of numbers) {
    let left = 0;
    let right = tails.length;
    while (left < right) {
      const middle = Math.floor((left + right) / 2);
      if (tails[middle] < number) left = middle + 1;
      else right = middle;
    }
    if (left === tails.length) tails.push(number);
    else tails[left] = number;
  }
  return tails.length;
}
