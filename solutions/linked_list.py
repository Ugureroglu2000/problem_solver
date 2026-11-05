"""Shared singly linked-list node and conversion helpers."""


class ListNode:
    """A node containing a value and a reference to the next node."""

    def __init__(self, value, next_node=None):
        self.value = value
        self.next = next_node


def make_linked_list(values):
    """Build a linked list from an iterable of values."""
    sentinel = ListNode(None)
    tail = sentinel
    for value in values:
        tail.next = ListNode(value)
        tail = tail.next
    return sentinel.next


def linked_list_values(head):
    """Return node values, stopping safely if the list contains a cycle."""
    values = []
    seen = set()
    while head is not None and id(head) not in seen:
        seen.add(id(head))
        values.append(head.value)
        head = head.next
    return values