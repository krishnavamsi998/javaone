package trees.bottomup;

import datastructures.TreeNode;

public class J008AmountOfTimeForBinaryTreeToBeInfected {

    public class Solution1 {

        private int answer;

        public int amountOfTime(TreeNode root, int start) {
            rec(root, start);
            return answer;
        }

        private int rec(TreeNode root, int start) {
            if(root == null)return 0;

            int left = rec(root.left, start);
            int right = rec(root.right, start);

            if(root.val == start) {
                answer = Math.max(left, right);
                return -1;
            }
            if(left >=0 && right >= 0) return Math.max(left, right) + 1;
            else {
                int distance = Math.abs(left) + Math.abs(right);
                answer = Math.max(answer, distance);
                return Math.min(left, right) - 1;
            }

        }
    }
}
