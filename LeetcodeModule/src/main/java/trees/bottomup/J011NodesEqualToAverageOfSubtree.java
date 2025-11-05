package trees.bottomup;

import datastructures.TreeNode;

public class J011NodesEqualToAverageOfSubtree {

    public static class Solution1 {
        private int answer;
        public int averageOfSubtree(TreeNode root) {
            rec(root);
            return answer;
        }

        private int[] rec(TreeNode root) {
            if(root == null) return new int[]{0, 0};

            int[] l = rec(root.left);
            int[] r = rec(root.right);
            if((l[0] + r[0] + root.val)/(l[1] + r[1] + 1) == root.val)answer++;
            return new int[]{l[0] + r[0] + root.val, l[1] + r[1] + 1};

        }
    }
}
