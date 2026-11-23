export function minimumWindowSubstring(text: string, target: string): string {
  if (text.length === 0 || target.length === 0) return "";

  const characters = [...text];
  const needed = new Map<string, number>();
  for (const character of target) {
    needed.set(character, (needed.get(character) ?? 0) + 1);
  }

  let missing = [...target].length;
  let left = 0;
  let bestStart = 0;
  let bestLength = characters.length + 1;

  for (let right = 0; right < characters.length; right += 1) {
    const character = characters[right];
    const count = needed.get(character) ?? 0;
    if (count > 0) missing -= 1;
    needed.set(character, count - 1);

    if (missing === 0) {
      while ((needed.get(characters[left]) ?? 0) < 0) {
        const leftCharacter = characters[left];
        needed.set(leftCharacter, (needed.get(leftCharacter) ?? 0) + 1);
        left += 1;
      }
      const windowLength = right - left + 1;
      if (windowLength < bestLength) {
        bestStart = left;
        bestLength = windowLength;
      }
      const leftCharacter = characters[left];
      needed.set(leftCharacter, (needed.get(leftCharacter) ?? 0) + 1);
      missing += 1;
      left += 1;
    }
  }

  return bestLength > characters.length
    ? ""
    : characters.slice(bestStart, bestStart + bestLength).join("");
}
