export function missingNumber(numbers: number[]): number {
  const expectedTotal = (numbers.length * (numbers.length + 1)) / 2;
  return expectedTotal - numbers.reduce((total, number) => total + number, 0);
}
