package com.pythonproblems.solutions;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

/**
 * Question: Merge two sorted singly linked lists into one sorted list.
 * Solution explanation: Repeatedly link the smaller current node using a sentinel head.
 */
public final class MergeLinkedListsTest {
    public static ListNode merge(ListNode first, ListNode second) {
        ListNode sentinel = new ListNode(0);
        ListNode tail = sentinel;
        while (first != null && second != null) {
            if (first.value <= second.value) {
                tail.next = first;
                first = first.next;
            } else {
                tail.next = second;
                second = second.next;
            }
            tail = tail.next;
        }
        tail.next = first != null ? first : second;
        return sentinel.next;
    }

    @Test
    void mergesSortedLinkedLists() {
        int[] resultValues = values(merge(list(1, 3, 5), list(2, 4, 6)));
        assertArrayEquals(new int[]{1, 2, 3, 4, 5, 6}, resultValues);
        System.out.println("Merged linked list = " + java.util.Arrays.toString(resultValues));

        ListNode emptyResult = merge(null, null);
        assertNull(emptyResult);
        System.out.println("Merged empty lists = " + emptyResult);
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
        new MergeLinkedListsTest().mergesSortedLinkedLists();
    }
}