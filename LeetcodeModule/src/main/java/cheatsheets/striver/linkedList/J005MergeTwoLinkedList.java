package cheatsheets.striver.linkedList;

/*
https://leetcode.com/problems/merge-two-sorted-lists/description/
 */

import datastructures.ListNode;

public class J005MergeTwoLinkedList {
    public static class Solution1 {
        public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
            if(list1 == null)return list2;
            if(list2 == null)return list1;
            if(list1.val > list2.val)return mergeTwoLists(list2, list1);
            list1.next = mergeTwoLists(list1.next, list2);
            return list1;
        }
    }

    public static class Solution2 {
        public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
            if(list1 == null)return list2;
            if(list2 == null)return list1;
            if(list1.val > list2.val)return mergeTwoLists(list2, list1);
            ListNode p1 = list1, p2 = list2;
            while(p2 != null) {
                if(p1.next == null || p1.next.val > p2.val) {
                    ListNode temp = p1.next;
                    p1.next = p2;
                    p2 = temp;
                }
                p1 = p1.next;
            }

            return list1;
        }
    }
}
