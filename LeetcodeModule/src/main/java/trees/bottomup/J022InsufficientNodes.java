package trees.bottomup;

import datastructures.TreeNode;


/**
 * Very Very Very good question practice again.
 *  * Very Very Very good question practice again.
 *   * Very Very Very good question practice again.
 *    * Very Very Very good question practice again.
 *     * Very Very Very good question practice again.
 *      * Very Very Very good question practice again.
 */
public class J022InsufficientNodes {

    public static class Solution1 {
        public TreeNode sufficientSubset(TreeNode root, int limit) {
            return rec(root, 0, limit);
        }
        private TreeNode rec(TreeNode root, int sum, int limit) {
            if(root == null)return null;
            sum += root.val;
            if(root.left == null && root.right == null) {
                if(sum < limit)return null;
                return root;
            }

            root.left = rec(root.left, sum, limit);
            root.right = rec(root.right, sum, limit);

            if(root.left == null && root.right == null)return null;
            return root;
        }
    }
}
