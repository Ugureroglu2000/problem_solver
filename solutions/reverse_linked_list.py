"""Question: Reverse a singly linked list and return its new head.
Solution explanation: Rewire each next pointer to the previously visited node.
"""

from linked_list import linked_list_values, make_linked_list


def reverse_linked_list(head):
    """Reverse the links and return the new head."""
    previous = None
    current = head

    while current is not None:
        next_node = current.next
        current.next = previous
        previous = current
        current = next_node

    return previous


if __name__ == "__main__":
    head = make_linked_list([1, 2, 3, 4])
    reversed_head = reverse_linked_list(head)
    assert linked_list_values(reversed_head) == [4, 3, 2, 1]
    print("Reversed list:", linked_list_values(reversed_head))