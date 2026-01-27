package cheatsheets.striver.linkedList;

/*
https://leetcode.com/problems/linked-list-cycle/description/
 */

import datastructures.ListNode;

public class J003LinkedListCycleDetection {
    public static class Solution1 {
        public boolean hasCycle(ListNode head) {
            ListNode slow = head, fast = head;
            while(fast != null && fast.next != null) {
                slow = slow.next;
                fast = fast.next.next;
                if(fast == slow)return true; // never put this in while loop
            }

            return false;
        }
    }
}
