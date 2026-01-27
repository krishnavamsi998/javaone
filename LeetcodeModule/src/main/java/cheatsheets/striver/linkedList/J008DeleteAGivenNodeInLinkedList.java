package cheatsheets.striver.linkedList;

/*
https://leetcode.com/problems/delete-node-in-a-linked-list/
 */

import datastructures.ListNode;

public class J008DeleteAGivenNodeInLinkedList {
    public static class Solution1 {
        public void deleteNode(ListNode node) {
            ListNode prev = node;
            while(node.next != null) {
                node.val = node.next.val;
                prev = node;
                node = node.next;
            }
            prev.next = null;
        }
    }
}
