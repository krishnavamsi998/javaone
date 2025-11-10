package meta;

/*
https://www.geeksforgeeks.org/dsa/sorted-insert-for-circular-linked-list/
 */
public class J018InsertIntoCircularSortedLinkedList {
    public static class Solution1 {
        public Node insert(Node head, int insertVal) {
            // Case: empty list
            if (head == null) {
                Node node = new Node(insertVal);
                node.next = node;
                return node;
            }

            Node curr = head;
            Node next = head.next;

            while (true) {
                // Case 1: insertVal fits between curr and next
                if (curr.val <= insertVal && insertVal <= next.val) {
                    break;
                }

                // Case 2: wrap-around point
                if (curr.val > next.val) {
                    if (insertVal >= curr.val || insertVal <= next.val) {
                        break;
                    }
                }

                curr = next;
                next = next.next;

                // Case 3: we wrapped the whole circle with no break
                if (curr == head) break;
            }

            // Insert node
            Node node = new Node(insertVal);
            curr.next = node;
            node.next = next;

            return head;
        }
    }


    static class Node {
        public int val;
        public Node next;

        public Node(int _val) {
            val = _val;
            next = null;
        }
    }
}
