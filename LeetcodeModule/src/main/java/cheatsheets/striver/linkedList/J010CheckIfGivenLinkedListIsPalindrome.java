package cheatsheets.striver.linkedList;

/*
https://leetcode.com/problems/palindrome-linked-list/description/
 */

import datastructures.ListNode;

public class J010CheckIfGivenLinkedListIsPalindrome {
    public static class Solution1 {
        public boolean isPalindrome(ListNode head) {
            ListNode slow = head, fast = head;
            while(fast != null && fast.next != null) {
                slow = slow.next;
                fast = fast.next.next;
            }

            if(fast != null) slow = reverse(slow.next);
            else slow = reverse(slow);

            while(slow != null) {
                if(head.val != slow.val) return false;
                slow = slow.next;
                head = head.next;
            }

            return true;
        }

        private ListNode reverse(ListNode node) {
            ListNode prev = null;
            while(node != null) {
                ListNode temp = node.next;
                node.next = prev;
                prev = node;
                node = temp;
            }

            return prev;
        }
    }
}
