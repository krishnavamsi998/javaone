package cheatsheets.striver.linkedList;

/*
https://leetcode.com/problems/linked-list-cycle-ii/
 */

import datastructures.ListNode;

public class J004LinkedListCycleDetectionTwo {
    public static class Solution1 {
        public ListNode detectCycle(ListNode head) {
            ListNode slow = head, fast = head;
            while(fast != null && fast.next != null) {
                slow = slow.next;
                fast = fast.next.next;
                if(slow == fast) break;
            }

            //Never do if(fast != slow)return null;
            if(fast == null || fast.next == null)return null;

            fast = head;
            while(slow != fast) {
                slow = slow.next;
                fast = fast.next;
            }

            return slow;
        }
    }
}
