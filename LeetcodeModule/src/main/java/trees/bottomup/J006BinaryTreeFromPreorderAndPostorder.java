package trees.bottomup;

import datastructures.TreeNode;

public class J006BinaryTreeFromPreorderAndPostorder {

    public static class Solution1 {
        private int pre, post;
        public TreeNode constructFromPrePost(int[] preorder, int[] postorder) {
            return rec(preorder, postorder);
        }

        private TreeNode rec(int[] preorder, int[] postorder) {
            TreeNode root = new TreeNode(preorder[pre++]);
            if(root.val != postorder[post]) root.left = rec(preorder, postorder);
            if(root.val != postorder[post]) root.right = rec(preorder, postorder);
            post++;
            return root;
        }
    }
}
