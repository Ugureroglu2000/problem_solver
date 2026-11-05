"""
Prime Number Checker
Question: Check whether a number is prime and find primes in a range.
Solution explanation: Test divisors only through the square root; use the Sieve for many primes.
"""


def is_prime(n):
    """
    Check if a number is prime.
    
    Args:
        n (int): Number to check
    
    Returns:
        bool: True if prime, False otherwise
    """
    if n < 2:
        return False
    if n == 2:
        return True
    if n % 2 == 0:
        return False
    
    # Check odd divisors up to sqrt(n)
    for i in range(3, int(n**0.5) + 1, 2):
        if n % i == 0:
            return False
    
    return True


def find_primes(start, end):
    """
    Find all prime numbers in a range.
    
    Args:
        start (int): Starting number
        end (int): Ending number
    
    Returns:
        list: List of prime numbers
    """
    primes = []
    for num in range(start, end + 1):
        if is_prime(num):
            primes.append(num)
    return primes


def sieve_of_eratosthenes(n):
    """
    Find all primes up to n using Sieve of Eratosthenes.
    More efficient for finding multiple primes.
    
    Args:
        n (int): Upper limit
    
    Returns:
        list: List of prime numbers up to n
    """
    if n < 2:
        return []
    
    # Create a boolean array and mark all as prime initially
    is_prime_arr = [True] * (n + 1)
    is_prime_arr[0] = is_prime_arr[1] = False
    
    for i in range(2, int(n**0.5) + 1):
        if is_prime_arr[i]:
            # Mark all multiples as not prime
            for j in range(i*i, n + 1, i):
                is_prime_arr[j] = False
    
    # Collect all primes
    return [i for i in range(n + 1) if is_prime_arr[i]]


if __name__ == "__main__":
    print("=" * 50)
    print("PRIME NUMBER CHECKER")
    print("=" * 50)
    
    # Check individual numbers
    print("\nChecking Individual Numbers:")
    print("-" * 50)
    test_numbers = [2, 3, 4, 10, 17, 20, 29, 100]
    for num in test_numbers:
        result = is_prime(num)
        print(f"{num}: {'Prime' if result else 'Not Prime'}")
    
    # Find primes in range
    print("\n\nPrimes between 1 and 50:")
    print("-" * 50)
    primes = find_primes(1, 50)
    print(primes)
    
    # Sieve of Eratosthenes
    print("\n\nPrimes up to 100 (Sieve of Eratosthenes):")
    print("-" * 50)
    primes_sieve = sieve_of_eratosthenes(100)
    print(f"Count: {len(primes_sieve)}")
    print(primes_sieve)
