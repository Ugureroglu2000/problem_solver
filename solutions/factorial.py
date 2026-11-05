"""Question: Calculate n! for a non-negative integer.
Solution explanation: Multiply the integers from two through n using one accumulator.
"""


def factorial(n):
    """Return n!; raise ValueError when n is negative."""
    if n < 0:
        raise ValueError("factorial is not defined for negative integers")

    result = 1
    for number in range(2, n + 1):
        result *= number
    return result


if __name__ == "__main__":
    assert factorial(0) == 1
    assert factorial(5) == 120
    print("5! =", factorial(5))