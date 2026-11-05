"""Question: Replace multiples of three and five with Fizz and Buzz from one through n.
Solution explanation: Check multiples of 15 first, then 3 and 5, and otherwise keep the number.
"""


def fizzbuzz(n):
    """Return FizzBuzz values from 1 through n."""
    result = []
    for number in range(1, n + 1):
        if number % 15 == 0:
            result.append("FizzBuzz")
        elif number % 3 == 0:
            result.append("Fizz")
        elif number % 5 == 0:
            result.append("Buzz")
        else:
            result.append(str(number))
    return result


if __name__ == "__main__":
    result = fizzbuzz(15)
    assert result[2] == "Fizz"
    assert result[4] == "Buzz"
    assert result[14] == "FizzBuzz"
    print(result)