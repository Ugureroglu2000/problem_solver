export function isPrime(n: number): boolean {
  if (n < 2) return false;
  if (n === 2) return true;
  if (n % 2 === 0) return false;
  for (let divisor = 3; divisor <= Math.sqrt(n); divisor += 2) {
    if (n % divisor === 0) return false;
  }
  return true;
}

export function findPrimes(start: number, end: number): number[] {
  const primes: number[] = [];
  for (let value = start; value <= end; value += 1) {
    if (isPrime(value)) primes.push(value);
  }
  return primes;
}

export function sieveOfEratosthenes(n: number): number[] {
  if (n < 2) return [];
  const isPrimeValue = Array<boolean>(n + 1).fill(true);
  isPrimeValue[0] = false;
  isPrimeValue[1] = false;

  for (let value = 2; value <= Math.sqrt(n); value += 1) {
    if (isPrimeValue[value]) {
      for (let multiple = value * value; multiple <= n; multiple += value) {
        isPrimeValue[multiple] = false;
      }
    }
  }
  return isPrimeValue.flatMap((prime, value) => (prime ? [value] : []));
}
