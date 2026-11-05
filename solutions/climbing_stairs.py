"""Question: Count ways to climb n stairs using steps of one or two.
Solution explanation: Use the Fibonacci recurrence and retain only the previous two counts.
"""


def climbing_stairs(n):
    """Return the number of ways to reach step n; raise for negative n."""
    if n < 0:
        raise ValueError("number of stairs cannot be negative")

    previous, current = 1, 1
    for _ in range(n):
        previous, current = current, previous + current
    return previous


if __name__ == "__main__":
    assert climbing_stairs(0) == 1
    assert climbing_stairs(4) == 5
    print("Ways to climb 5 stairs:", climbing_stairs(5))