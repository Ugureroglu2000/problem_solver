function normalize(text: string): string {
  return text.replaceAll(" ", "").toLowerCase();
}

export function isAnagram(first: string, second: string): boolean {
  const left = [...normalize(first)];
  const right = [...normalize(second)];
  return left.length === right.length && left.sort().join("") === right.sort().join("");
}

export function isAnagramOptimized(first: string, second: string): boolean {
  const left = [...normalize(first)];
  const right = [...normalize(second)];
  if (left.length !== right.length) return false;

  const counts = new Map<string, number>();
  for (const character of left) {
    counts.set(character, (counts.get(character) ?? 0) + 1);
  }
  for (const character of right) {
    const count = counts.get(character);
    if (count === undefined || count === 0) return false;
    counts.set(character, count - 1);
  }
  return true;
}
