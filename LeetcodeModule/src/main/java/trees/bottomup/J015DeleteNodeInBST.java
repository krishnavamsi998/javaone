package trees.bottomup;

import datastructures.TreeNode;

public class J015DeleteNodeInBST {

    public static class Solution1 {
        public TreeNode deleteNode(TreeNode root, int key) {
            if(root == null)return root;
            else if(root.val < key) root.right = deleteNode(root.right, key); // don't do return root.right = ...;
            else if(root.val > key) root.left = deleteNode(root.left, key);
            else {
                if(root.left == null && root.right == null) return null;
                else if(root.left == null) return root.right; // don't forget these
                else if(root.right == null)return root.left; // don't forget these
                else {
                    int min = findMin(root.right);
                    root.val = min;
                    root.right = deleteNode(root.right, min);
                    return root;
                }
            }

            return root;

        }

        private int findMin(TreeNode root) {
            if(root.left == null)return root.val;
            return findMin(root.left);
        }
    }
}
