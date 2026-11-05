package com.pythonproblems.solutions;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Question: Determine whether a singly linked list contains a cycle.
 * Solution explanation: Floyd's slow and fast pointers meet if a cycle exists.
 */
public final class DetectCycleTest {
    public static boolean hasCycle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                return true;
            }
        }
        return false;
    }

    @Test
    void detectsCycles() {
        ListNode head = list(1, 2, 3);
        boolean noCycleResult = hasCycle(head);
        assertFalse(noCycleResult);
        System.out.println("Cycle in ordinary list = " + noCycleResult);

        head.next.next.next = head.next;
        boolean cycleResult = hasCycle(head);
        assertTrue(cycleResult);
        System.out.println("Cycle in linked list = " + cycleResult);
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
        new DetectCycleTest().detectsCycles();
    }
}