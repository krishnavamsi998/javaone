package trees.bottomup;

import datastructures.TreeNode;

public class J017TreeToString {

    public static class Solution1 {

        private String base = "()";
        public String tree2str(TreeNode root) {
            if(root == null)return base;

            String left = tree2str(root.left);
            String right = tree2str(root.right);

            if(left == base && right == base)return Integer.toString(root.val);
            if(left == base) return Integer.toString(root.val) + base + "(" + right + ")";
            if(right == base) return Integer.toString(root.val) + "(" + left + ")";
            return Integer.toString(root.val) + "(" + left + ")" + "(" + right + ")";

        }
    }
}
