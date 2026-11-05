package com.pythonproblems.solutions;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;

/**
 * Question: Return the middle node of a singly linked list; choose the second middle when even-sized.
 * Solution explanation: Move a slow pointer once and a fast pointer twice per iteration.
 */
public final class FindMiddleNodeTest {
    public static ListNode find(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    @Test
    void findsSecondMiddleForEvenLengthList() {
        ListNode result = find(list(1, 2, 3, 4));
        assertEquals(3, result.value);
        System.out.println("Middle node value = " + result.value);

        ListNode emptyResult = find(null);
        assertNull(emptyResult);
        System.out.println("Middle node of empty list = " + emptyResult);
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

    public static void main(String[] args) {
        new FindMiddleNodeTest().findsSecondMiddleForEvenLengthList();
    }
}