package trees.bottomup;

import datastructures.TreeNode;

public class J019LongestUnivaluePath {

    public static class Solution1 {

        private int answer;

        public int longestUnivaluePath(TreeNode root) {
            this.answer =0 ;
            rec(root);
            return answer;
        }

        private int rec(TreeNode root) {
            if(root == null)return 0;
            int l = rec(root.left);
            int r = rec(root.right);

            int leftChain = 0, rightChain = 0;
            if(root.left != null && root.left.val == root.val) leftChain += l + 1;
            if(root.right != null && root.right.val == root.val) rightChain += r + 1;
            answer = Math.max(answer, leftChain + rightChain);

            return Math.max(leftChain, rightChain);
        }

    }
}
