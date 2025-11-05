package cheatsheets.striver.linkedList;

/*
https://leetcode.com/problems/intersection-of-two-linked-lists/description/
 */

import datastructures.ListNode;

public class J014IntersectionOfTwoLinkedList {
    public static class Solution1 {
        public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
            ListNode p1 = headA, p2 = headB;
            while(true) {
                if(p1 == p2)return p1;

                p1 = p1.next;
                p2 = p2.next;

                if(p1 == p2)return p1;

                if(p1 == null)p1 = headB;
                if(p2 == null)p2 = headA;
            }
        }
    }
}
