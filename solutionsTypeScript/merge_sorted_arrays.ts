export function mergeSortedArrays(first: number[], second: number[]): number[] {
  const merged: number[] = [];
  let firstIndex = 0;
  let secondIndex = 0;

  while (firstIndex < first.length && secondIndex < second.length) {
    if (first[firstIndex] <= second[secondIndex]) merged.push(first[firstIndex++]);
    else merged.push(second[secondIndex++]);
  }
  return merged.concat(first.slice(firstIndex), second.slice(secondIndex));
}
