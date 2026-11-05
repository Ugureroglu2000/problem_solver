"""Question: Find the middle node, choosing the second middle for an even-sized list.
Solution explanation: Advance slow and fast pointers at one and two nodes per step.
"""

from linked_list import linked_list_values, make_linked_list


def find_middle_node(head):
    """Return the middle node; for even lengths, return the second middle."""
    slow = head
    fast = head

    while fast is not None and fast.next is not None:
        slow = slow.next
        fast = fast.next.next

    return slow


if __name__ == "__main__":
    middle = find_middle_node(make_linked_list([1, 2, 3, 4, 5]))
    assert middle.value == 3
    print("Middle value:", middle.value)