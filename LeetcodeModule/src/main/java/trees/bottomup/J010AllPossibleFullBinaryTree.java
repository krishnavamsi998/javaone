package trees.bottomup;

import datastructures.TreeNode;

import java.util.*;

public class J010AllPossibleFullBinaryTree {

    public static class Solution1 {

        public List<TreeNode> allPossibleFBT(int n) {
            if(n%2 == 0)return List.of();
            Map<Integer, List<TreeNode>> dp = new HashMap<>();
            return rec(n, dp);
        }

        private List<TreeNode> rec(int n, Map<Integer, List<TreeNode>> dp) {
            if(n == 0)return Arrays.asList((TreeNode)null); // List.of(null) compile but throws error at runtime. Also casting is required
            if(n == 1)return List.of(new TreeNode(0));

            if(dp.containsKey(n))return dp.get(n);

            List<TreeNode> answer = new ArrayList<>();
            for(int i = 1; i<n; i+=2) {
                List<TreeNode> left = rec(i, dp);
                List<TreeNode> right = rec(n - i - 1, dp);
                for(TreeNode l : left) {
                    for(TreeNode r : right) {
                        TreeNode root = new TreeNode(0);
                        root.left = l;
                        root.right = r;
                        answer.add(root);
                    }
                }
            }

            dp.put(n, answer);
            return answer;
        }
    }
}
