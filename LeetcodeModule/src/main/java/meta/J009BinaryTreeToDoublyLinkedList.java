package meta;

import datastructures.TreeNode;

/*
https://www.geeksforgeeks.org/dsa/convert-binary-tree-to-doubly-linked-list-by-keeping-track-of-visited-node/
 */

public class J009BinaryTreeToDoublyLinkedList {
    public static class Solution1 {
        TreeNode prev = null;
        TreeNode head = null;

        TreeNode bToDLL(TreeNode root) {
            if (root == null) return null;

            inorder(root);
            return head;
        }

        void inorder(TreeNode node) {
            if (node == null) return;

            inorder(node.left);

            // process current node
            if (prev == null) {
                head = node;           // first node
            } else {
                prev.right = node;     // link previous
                node.left = prev;      // link back
            }

            prev = node;               // move previous

            inorder(node.right);
        }
    }
}
