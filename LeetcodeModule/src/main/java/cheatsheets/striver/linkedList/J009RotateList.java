package cheatsheets.striver.linkedList;

/*
https://leetcode.com/problems/rotate-list/
 */

import datastructures.ListNode;

public class J009RotateList {
    public static class Solution1 {
        public ListNode rotateRight(ListNode head, int k) {
            if(head == null)return null;

            int size = getLinkedListSize(head);
            k = k%size;

            if(k == 0)return head;

            ListNode p1 = head, p2 = head;
            for(int i = 0; i<k; i++)p2 = p2.next;

            while(p2.next != null) {
                p1 = p1.next;
                p2 = p2.next;
            }

            ListNode newHead = p1.next;
            p1.next = null;
            p2.next = head;

            return newHead;
        }

        private int getLinkedListSize(ListNode head) {
            int size = 0;
            while(head != null){
                head = head.next;
                size++;
            }
            return size;
        }
    }
}
