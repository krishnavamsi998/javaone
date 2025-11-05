package cheatsheets.striver.linkedList;

/*
https://leetcode.com/problems/copy-list-with-random-pointer
*/

import datastructures.Node;
import java.util.HashMap;
import java.util.Map;

public class J013CloneListWithRandomPointers {
    public static class Solution1 {
        public Node copyRandomList(Node head) {
            Map<Node, Node> map = new HashMap<>();

            //create and store new nodes
            Node node = head;
            while(node != null) {
                map.put(node, new Node(node.val));
                node = node.next;
            }

            //populate next and random pointers
            node = head;
            while(node != null) {
                map.get(node).next = map.get(node.next);
                map.get(node).random = map.get(node.random);
                node = node.next;
            }

            //return the new head
            return map.get(head);
        }
    }


    public static class Solution2 {
        public Node copyRandomList(Node head) {
            if(head == null)return null;
            //inserting new nodes in-between.
            Node node = head;
            while(node != null) {
                Node newNode = new Node(node.val);
                newNode.next = node.next;
                node.next = newNode;
                node = node.next.next;
            }

            //populating the next pointers.
            node = head;
            while(node != null) {
                if(node.random != null) {
                    node.next.random = node.random.next;
                }
                node = node.next.next;
            }

            //de-tangling the linked lists.
            node = head;
            Node newHead = node.next;
            Node newNode = node.next;

            while(node != null) {
                node.next = node.next.next;
                newNode.next = newNode.next != null? newNode.next.next : null;
                node = node.next;
                newNode = newNode.next;
            }

            return newHead;
        }
    }
}
