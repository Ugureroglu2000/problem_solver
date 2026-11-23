import { ListNode } from "./linked_list.js";

export function mergeLinkedLists(
  first: ListNode<number> | null,
  second: ListNode<number> | null,
): ListNode<number> | null {
  let head: ListNode<number> | null = null;
  let tail: ListNode<number> | null = null;

  while (first !== null && second !== null) {
    let next: ListNode<number>;
    if (first.value <= second.value) {
      next = first;
      first = first.next;
    } else {
      next = second;
      second = second.next;
    }
    if (tail === null) head = next;
    else tail.next = next;
    tail = next;
  }

  const remaining = first ?? second;
  if (tail === null) return remaining;
  tail.next = remaining;
  return head;
}
