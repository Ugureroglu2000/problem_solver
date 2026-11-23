function isAlphaNumeric(character: string): boolean {
  return /[\p{L}\p{N}]/u.test(character);
}

function normalizedCharacters(text: string): string[] {
  return [...text.toLowerCase()].filter(isAlphaNumeric);
}

export function isPalindrome(text: string): boolean {
  const characters = normalizedCharacters(text);
  return characters.join("") === [...characters].reverse().join("");
}

export function isPalindromeTwoPointer(text: string): boolean {
  const characters = normalizedCharacters(text);
  let left = 0;
  let right = characters.length - 1;
  while (left < right) {
    if (characters[left] !== characters[right]) return false;
    left += 1;
    right -= 1;
  }
  return true;
}
