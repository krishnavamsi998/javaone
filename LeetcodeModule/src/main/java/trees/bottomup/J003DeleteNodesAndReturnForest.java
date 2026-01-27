package trees.bottomup;

import datastructures.TreeNode;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class J003DeleteNodesAndReturnForest {

    public static class Solution1 {
        public List<TreeNode> delNodes(TreeNode root, int[] to_delete) {
            Set<Integer> set = new HashSet<>();
            for(int i : to_delete)set.add(i);
            List<TreeNode> answer = new ArrayList<>();

            root = rec(root, set, answer);
            if(root != null)answer.add(root);

            return answer;
        }

        private TreeNode rec(TreeNode root, Set<Integer> toDelete, List<TreeNode> answer) {
            if(root == null)return null;

            root.left = rec(root.left, toDelete, answer);
            root.right = rec(root.right, toDelete, answer);

            if(toDelete.contains(root.val)) {
                if(root.left != null)answer.add(root.left);
                if(root.right != null)answer.add(root.right);
                return null;
            }

            return root;
        }
    }
}
