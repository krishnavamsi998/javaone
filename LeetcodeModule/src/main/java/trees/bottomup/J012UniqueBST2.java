package trees.bottomup;

import datastructures.TreeNode;

import java.util.*;

public class J012UniqueBST2 {

    public static class Solution1 {

        public List<TreeNode> generateTrees(int n) {
            Map<String, List<TreeNode>> dp = new HashMap<>();
            return rec(1, n, dp);
        }

        private List<TreeNode> rec(int l, int r, Map<String, List<TreeNode>> dp) {
            if(l > r)return Arrays.asList((TreeNode)null); // List.of(null) will compile but throws error at runtime. Also casting is required.
            String key = l + "+" + r;
            if(dp.containsKey(key))return dp.get(key);

            List<TreeNode> answer = new ArrayList<>();

            for(int i = l; i<= r; i++) {
                List<TreeNode> left = rec(l, i-1, dp);
                List<TreeNode> right = rec(i + 1, r, dp);
                for(TreeNode lNode : left) {
                    for(TreeNode rNode : right) {
                        TreeNode node = new TreeNode(i);
                        node.left = lNode;
                        node.right = rNode;
                        answer.add(node);
                    }
                }
            }

            dp.put(key, answer);
            return answer;
        }

    }
}
