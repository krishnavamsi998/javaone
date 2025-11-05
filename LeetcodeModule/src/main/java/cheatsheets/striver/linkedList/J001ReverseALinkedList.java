package cheatsheets.striver.linkedList;


/*
https://leetcode.com/problems/reverse-linked-list/
*/

import datastructures.ListNode;

public class J001ReverseALinkedList {
    public static class Solution1 {
        public ListNode reverseList(ListNode head) {
            ListNode prev = null;
            while(head != null) {
                ListNode temp = head.next;
                head.next = prev;
                prev = head;
                head = temp;
            }
            return prev;
        }
    }
}
