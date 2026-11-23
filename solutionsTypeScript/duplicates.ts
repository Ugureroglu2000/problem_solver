export function findDuplicates<T>(values: T[]): T[] {
  const seen = new Set<T>();
  const recorded = new Set<T>();
  const duplicates: T[] = [];

  for (const value of values) {
    if (seen.has(value) && !recorded.has(value)) {
      duplicates.push(value);
      recorded.add(value);
    }
    seen.add(value);
  }
  return duplicates;
}
