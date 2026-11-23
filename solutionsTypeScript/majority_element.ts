export function majorityElement<T>(values: T[]): T | null {
  let candidate: T | null = null;
  let count = 0;

  for (const value of values) {
    if (count === 0) candidate = value;
    count += value === candidate ? 1 : -1;
  }

  if (candidate !== null && values.filter((value) => value === candidate).length > values.length / 2) {
    return candidate;
  }
  return null;
}
