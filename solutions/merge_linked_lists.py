"""Question: Merge two sorted singly linked lists into one sorted list.
Solution explanation: Repeatedly link the smaller current node after a sentinel head.
"""

from linked_list import ListNode, linked_list_values, make_linked_list


def merge_linked_lists(first, second):
    """Merge by relinking existing nodes and return the merged head."""
    sentinel = ListNode(None)
    tail = sentinel

    while first is not None and second is not None:
        if first.value <= second.value:
            tail.next = first
            first = first.next
        else:
            tail.next = second
            second = second.next
        tail = tail.next

    tail.next = first if first is not None else second
    return sentinel.next


if __name__ == "__main__":
    first_list = make_linked_list([1, 3, 5])
    second_list = make_linked_list([2, 4, 6])
    merged = merge_linked_lists(first_list, second_list)
    assert linked_list_values(merged) == [1, 2, 3, 4, 5, 6]
    assert merge_linked_lists(None, None) is None
    print("Merged list:", linked_list_values(merged))
