export class ListNode<T> {
  constructor(
    public value: T,
    public next: ListNode<T> | null = null,
  ) {}
}

export function makeLinkedList<T>(values: Iterable<T>): ListNode<T> | null {
  let head: ListNode<T> | null = null;
  let tail: ListNode<T> | null = null;
  for (const value of values) {
    const node = new ListNode(value);
    if (tail === null) head = node;
    else tail.next = node;
    tail = node;
  }
  return head;
}

export function linkedListValues<T>(head: ListNode<T> | null): T[] {
  const values: T[] = [];
  const seen = new Set<ListNode<T>>();
  while (head !== null && !seen.has(head)) {
    seen.add(head);
    values.push(head.value);
    head = head.next;
  }
  return values;
}
