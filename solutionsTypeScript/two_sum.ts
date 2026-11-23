export function twoSum(numbers: number[], target: number): [number, number] | null {
  const indexesByValue = new Map<number, number>();
  for (let index = 0; index < numbers.length; index += 1) {
    const number = numbers[index];
    const complement = target - number;
    const complementIndex = indexesByValue.get(complement);
    if (complementIndex !== undefined) return [complementIndex, index];
    indexesByValue.set(number, index);
  }
  return null;
}
