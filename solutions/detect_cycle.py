"""Question: Determine whether a singly linked list contains a cycle.
Solution explanation: Floyd's slow and fast pointers meet if a cycle exists.
"""

from linked_list import ListNode, make_linked_list


def has_cycle(head):
    """Return True if following next references eventually repeats a node."""
    slow = head
    fast = head

    while fast is not None and fast.next is not None:
        slow = slow.next
        fast = fast.next.next
        if slow is fast:
            return True
    return False


if __name__ == "__main__":
    head = make_linked_list([1, 2, 3])
    assert not has_cycle(head)
    head.next.next.next = head.next
    assert has_cycle(head)
    print("Cycle detected:", has_cycle(head))