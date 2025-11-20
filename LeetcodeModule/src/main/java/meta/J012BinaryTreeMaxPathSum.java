package meta;

import datastructures.TreeNode;

/*
https://leetcode.com/problems/binary-tree-maximum-path-sum/
 */

public class J012BinaryTreeMaxPathSum {
    public static class Solution1 {
        int answer;
        public int maxPathSum(TreeNode root) {
            answer = Integer.MIN_VALUE;
            rec(root);
            return answer;
        }

        private int rec(TreeNode root) {
            if(root == null)return 0;

            int left = rec(root.left);
            int right = rec(root.right);

            int toSend =  Math.max(Math.max(left + root.val, right + root.val), Math.max(root.val, 0));
            int curr = Math.max(left, 0) + Math.max(right, 0) + root.val;
            answer = Math.max(answer, curr);
            return toSend;
        }
    }
}
