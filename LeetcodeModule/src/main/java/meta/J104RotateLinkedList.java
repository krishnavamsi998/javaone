package meta;

/*
https://leetcode.com/problems/rotate-list/
 */

import datastructures.ListNode;

public class J104RotateLinkedList {
    public static class Solution1 {
        public ListNode rotateRight(ListNode head, int k) {
            if(head == null)return null;

            ListNode tail = head;
            int size = 1;
            while(tail.next != null) {
                tail = tail.next;
                size++;
            }

            k = k%size;
            if(k == 0)return head;
            int jumpsRequired = size - k - 1;
            ListNode p = head;
            for(int i = 0; i<jumpsRequired; i++) p = p.next;

            ListNode answer = p.next;
            p.next = null;
            tail.next = head;
            return answer;
        }
    }
}
