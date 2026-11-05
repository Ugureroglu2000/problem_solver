"""Question: Choose non-adjacent house values to maximize the total.
Solution explanation: Keep rolling best totals for choices one and two houses back.
"""


def house_robber(values):
    """Return the greatest total from non-adjacent values; empty choice is 0."""
    two_back = 0
    one_back = 0
    for value in values:
        two_back, one_back = one_back, max(one_back, two_back + value)
    return one_back


if __name__ == "__main__":
    assert house_robber([1, 2, 3, 1]) == 4
    assert house_robber([2, 7, 9, 3, 1]) == 12
    print("Maximum amount:", house_robber([2, 7, 9, 3, 1]))