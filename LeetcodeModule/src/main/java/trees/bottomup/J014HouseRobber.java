package trees.bottomup;

import datastructures.TreeNode;

import java.util.HashMap;
import java.util.Map;

public class J014HouseRobber {

    public static class Solution1 {

        Map<TreeNode, Integer> dp = new HashMap<>();

        public int rob(TreeNode root) {
            if(root == null)return 0;
            if(dp.containsKey(root))return dp.get(root);
            int left = rob(root.left);
            int right = rob(root.right);

            int ll = 0, lr = 0, rr = 0, rl = 0;
            if(root.left != null){
                ll = rob(root.left.left);
                lr = rob(root.left.right);
            }
            if(root.right != null) {
                rr = rob(root.right.right);
                rl = rob(root.right.left);
            }

            dp.put(root, Math.max(right + left, root.val + ll + lr + rl + rr));
            return dp.get(root);
        }
    }
}
