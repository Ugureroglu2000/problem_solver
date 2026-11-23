export function wordFrequencies(text: string): Record<string, number> {
  const frequencies: Record<string, number> = Object.create(null) as Record<string, number>;
  const words = text.toLowerCase().match(/[\p{L}\p{N}_]+/gu) ?? [];
  for (const word of words) frequencies[word] = (frequencies[word] ?? 0) + 1;
  return frequencies;
}
