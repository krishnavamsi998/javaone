package trees.bottomup;

import datastructures.TreeNode;

public class J020LongestZigZagPath {

    public static class Solution1 {

        private int longestPath = 0;
        public int longestZigZag(TreeNode root) {
            rec(root);
            return longestPath;
        }

        private int[] rec(TreeNode root) {
            if(root == null)return new int[]{0,0};
            int[] left = rec(root.left);
            int[] right = rec(root.right);

            int[] answer = new int[]{0,0};

            if(root.left != null) answer[0] = left[1] + 1;
            if(root.right != null) answer[1] = right[0] + 1;
            this.longestPath = Math.max(this.longestPath, Math.max(answer[0], answer[1]));
            return answer;
        }
    }
}
