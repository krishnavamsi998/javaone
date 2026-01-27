package cheatsheets.striver.linkedList;

/*
https://leetcode.com/problems/remove-nth-node-from-end-of-list/description/

 */


import datastructures.ListNode;

public class J007DeleteNthNodeFromBackOfTheList {
    public static class Solution1 {
        public ListNode removeNthFromEnd(ListNode head, int n) {
            ListNode p1 = head, p2 = head;
            for(int i = 0; i<n; i++)p2 = p2.next;

            if(p2 == null)return p1.next;
            while(p2.next != null) {
                p2 = p2.next;
                p1 = p1.next;
            }

            p1.next = p1.next.next;
            return head;
        }
    }
}
