package com.pythonproblems.solutions;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

/**
 * Question: Reverse a singly linked list and return its new head.
 * Solution explanation: Rewire each next pointer toward the previously visited node.
 */
public final class ReverseLinkedListTest {
    public static ListNode reverse(ListNode head) {
        ListNode previous = null;
        ListNode current = head;
        while (current != null) {
            ListNode next = current.next;
            current.next = previous;
            previous = current;
            current = next;
        }
        return previous;
    }

    @Test
    void reversesLinkedList() {
        int[] resultValues = values(reverse(list(1, 2, 3, 4)));
        assertArrayEquals(new int[]{4, 3, 2, 1}, resultValues);
        System.out.println("Reversed linked list = " + java.util.Arrays.toString(resultValues));

        ListNode emptyResult = reverse(null);
        assertNull(emptyResult);
        System.out.println("Reversed empty list = " + emptyResult);
    }

    private static ListNode list(int... values) {
        ListNode sentinel = new ListNode(0);
        ListNode tail = sentinel;
        for (int value : values) {
            tail.next = new ListNode(value);
            tail = tail.next;
        }
        return sentinel.next;
    }

    private static int[] values(ListNode head) {
        List<Integer> result = new ArrayList<>();
        while (head != null) {
            result.add(head.value);
            head = head.next;
        }
        int[] values = new int[result.size()];
        for (int index = 0; index < result.size(); index++) {
            values[index] = result.get(index);
        }
        return values;
    }

    public static void main(String[] args) {
        new ReverseLinkedListTest().reversesLinkedList();
    }
}