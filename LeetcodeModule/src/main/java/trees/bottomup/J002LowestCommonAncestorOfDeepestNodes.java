package trees.bottomup;

import datastructures.TreeNode;

import java.util.AbstractMap.SimpleEntry;
import java.util.Map.Entry;

public class J002LowestCommonAncestorOfDeepestNodes {

    public static class Solution1 {
        public TreeNode lcaDeepestLeaves(TreeNode root) {
            return rec(root).getKey();
        }

        private Entry<TreeNode, Integer> rec(TreeNode root) {
            if(root == null)return new SimpleEntry<>(root, 0);
            Entry<TreeNode, Integer> left = rec(root.left);
            Entry<TreeNode, Integer> right = rec(root.right);

            if(left.getValue() == right.getValue())return new SimpleEntry<>(root, left.getValue() + 1);
            else if(left.getValue() > right.getValue()) {
                left.setValue(left.getValue() + 1);
                return left;
            }
            else {
                right.setValue(right.getValue() + 1);
                return right;
            }
        }
    }

    public static class Solution2 {
        private int maxHeight;
        private TreeNode answer;
        public TreeNode lcaDeepestLeaves(TreeNode root) {
            this.maxHeight = 0;
            rec(root, 0);
            return answer;
        }

        private int rec(TreeNode root, int h) {
            this.maxHeight = Math.max(maxHeight, h);
            if(root == null)return h;
            int left = rec(root.left, h + 1);
            int right = rec(root.right, h + 1);

            if(left == maxHeight && right == maxHeight) {
                answer = root;
            }
            return Math.max(left, right);
        }
    }
}
