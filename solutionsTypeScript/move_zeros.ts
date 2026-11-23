export function moveZeros(numbers: number[]): number[] {
  let writeIndex = 0;
  for (let readIndex = 0; readIndex < numbers.length; readIndex += 1) {
    if (numbers[readIndex] !== 0) numbers[writeIndex++] = numbers[readIndex];
  }
  numbers.fill(0, writeIndex);
  return numbers;
}
