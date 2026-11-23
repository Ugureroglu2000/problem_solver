export function secondLargest(numbers: number[]): number {
  let largest: number | undefined;
  let second: number | undefined;

  for (const number of numbers) {
    if (largest === undefined || number > largest) {
      second = largest;
      largest = number;
    } else if (number < largest && (second === undefined || number > second)) {
      second = number;
    }
  }
  if (second === undefined) {
    throw new RangeError("at least two distinct numbers are required");
  }
  return second;
}
