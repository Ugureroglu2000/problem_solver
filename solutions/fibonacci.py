"""
Fibonacci Sequence
Question: Generate Fibonacci numbers or return the value at position n.
Solution explanation: Compare a recursive definition with iterative rolling values and sequence building.
"""


def fibonacci_recursive(n):
    """
    Generate nth Fibonacci number using recursion.
    WARNING: Slow for large n due to exponential time complexity.
    
    Args:
        n (int): Position in Fibonacci sequence
    
    Returns:
        int: nth Fibonacci number
    """
    if n <= 0:
        return 0
    elif n == 1:
        return 1
    else:
        return fibonacci_recursive(n - 1) + fibonacci_recursive(n - 2)


def fibonacci_iterative(n):
    """
    Generate nth Fibonacci number using iteration.
    More efficient than recursion.
    
    Args:
        n (int): Position in Fibonacci sequence
    
    Returns:
        int: nth Fibonacci number
    """
    if n <= 0:
        return 0
    elif n == 1:
        return 1
    
    a, b = 0, 1
    for _ in range(2, n + 1):
        a, b = b, a + b
    
    return b


def fibonacci_sequence(n):
    """
    Generate first n Fibonacci numbers.
    
    Args:
        n (int): Number of Fibonacci numbers to generate
    
    Returns:
        list: List of first n Fibonacci numbers
    """
    if n <= 0:
        return []
    elif n == 1:
        return [0]
    
    sequence = [0, 1]
    for i in range(2, n):
        sequence.append(sequence[i-1] + sequence[i-2])
    
    return sequence


if __name__ == "__main__":
    print("=" * 50)
    print("FIBONACCI SEQUENCE")
    print("=" * 50)
    
    # Generate sequence
    print("\nFirst 10 Fibonacci Numbers:")
    print("-" * 50)
    fib_sequence = fibonacci_sequence(10)
    print(fib_sequence)
    
    # Iterative approach for larger numbers
    # print("\n\nFibonacci Numbers (Iterative - Efficient):")
    # print("-" * 50)
    # for i in range(1, 11):
    #     result = fibonacci_iterative(i)
    #     print(f"F({i}) = {result}")
    
    # Larger numbers
    print("\n\nLarger Fibonacci Numbers:")
    print("-" * 50)
    for i in [15, 20, 25, 30]:
        # result = fibonacci_iterative(i)
        result = fibonacci_recursive(i)
        print(f"F({i}) = {result}")
