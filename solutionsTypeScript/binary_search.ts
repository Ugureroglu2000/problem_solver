export function binarySearch(numbers: number[], target: number): number {
  let left = 0;
  let right = numbers.length;

  while (left < right) {
    const middle = Math.floor((left + right) / 2);
    if (numbers[middle] < target) left = middle + 1;
    else right = middle;
  }

  return left < numbers.length && numbers[left] === target ? left : -1;
}
