package trees.bottomup;

import datastructures.TreeNode;

public class J013LCAofBST {

    public static class Solution1 {
        public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
            if(root.val > p.val && root.val > q.val)return lowestCommonAncestor(root.left, p, q);
            else if(root.val < p.val && root.val < q.val)return lowestCommonAncestor(root.right, p, q);
            return root;

            // The below fails because the tree can be 1 -> 2 and p = 1 and q = 2. The lca can be one of the node itself.

            // if(root.val > p.val && root.val < q.val)return root;
            // if(root.val > p.val && root.val > q.val)return lowestCommonAncestor(root.left, p, q);
            // return lowestCommonAncestor(root.right, p, q);
        }
    }
}
