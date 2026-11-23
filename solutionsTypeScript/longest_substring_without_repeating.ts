export function longestSubstringWithoutRepeating(text: string): number {
  const characters = [...text];
  const lastSeen = new Map<string, number>();
  let start = 0;
  let longest = 0;

  for (let index = 0; index < characters.length; index += 1) {
    const character = characters[index];
    const previousIndex = lastSeen.get(character);
    if (previousIndex !== undefined && previousIndex >= start) {
      start = previousIndex + 1;
    }
    lastSeen.set(character, index);
    longest = Math.max(longest, index - start + 1);
  }
  return longest;
}
