package cheatsheets.striver.linkedList;

/*
https://leetcode.com/problems/flatten-a-multilevel-doubly-linked-list/
 */

class Node {
    public int val;
    public Node prev;
    public Node next;
    public Node child;
};

public class J011FlattenMultiLevelLinkedList {
    public static class Solution1 {
        private class InsertionList {
            Node head, tail;
            InsertionList(){}
            InsertionList(Node head, Node tail) {
                this.head = head;
                this.tail = tail;
            }
        }

        public Node flatten(Node head) {
            if(head == null)return null;
            return recursion(head).head;
        }

        private InsertionList recursion(Node head) {
            InsertionList answer = new InsertionList();
            answer.head = head;

            Node p = head;
            while(true) {
                if(p.child != null) {
                    InsertionList insertionList = recursion(p.child);

                    Node nextNode = p.next;
                    p.next = insertionList.head;
                    insertionList.head.prev = p;
                    insertionList.tail.next = nextNode;
                    if(nextNode != null)nextNode.prev = insertionList.tail;

                    p.child = null;
                    p = insertionList.tail;
                }

                if(p.next == null)break;
                else p = p.next;
            }

            answer.tail = p;
            return answer;
        }
    }
}
