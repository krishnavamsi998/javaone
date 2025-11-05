package cheatsheets.striver.linkedList;

import datastructures.ListNode;

/*
https://leetcode.com/problems/reverse-nodes-in-k-group/
*/

public class J012ReverseLinkedListInKGroups {
    public static class Solution1 {
        public ListNode reverseKGroup(ListNode head, int k) {
            ListNode back = new ListNode(-1, head), answer = back;
            int steps = 0;
            ListNode front = head;
            while(front != null) {
                front = front.next;
                steps++;
                if(steps == k) {
                    ListNode startNode = reverse(back.next, front);
                    ListNode endNode = back.next;
                    endNode.next = front;
                    back.next = startNode;
                    back = endNode;
                    steps = 0;
                }
            }

            return answer.next;
        }

        private ListNode reverse(ListNode head, ListNode tail) {
            ListNode node = head, prev = null;
            while(node != tail) {
                ListNode temp = node.next;
                node.next = prev;
                prev = node;
                node = temp;
            }

            return prev;
        }
    }

}