export function reverseStringSimple(text: string): string {
  return [...text].reverse().join("");
}

export function reverseStringLoop(text: string): string {
  let reversed = "";
  for (const character of text) reversed = character + reversed;
  return reversed;
}

export function reverseStringRecursion(text: string): string {
  const characters = [...text];
  if (characters.length === 0) return text;
  return reverseStringRecursion(characters.slice(1).join("")) + characters[0];
}

export function reverseWords(text: string): string {
  const trimmed = text.trim();
  return trimmed === "" ? "" : trimmed.split(/\s+/u).reverse().join(" ");
}
