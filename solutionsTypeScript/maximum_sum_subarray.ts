export function maximumSumSubarray(numbers: number[]): number {
  if (numbers.length === 0) throw new RangeError("numbers must not be empty");

  let bestEndingHere = numbers[0];
  let bestOverall = numbers[0];
  for (const number of numbers.slice(1)) {
    bestEndingHere = Math.max(number, bestEndingHere + number);
    bestOverall = Math.max(bestOverall, bestEndingHere);
  }
  return bestOverall;
}
