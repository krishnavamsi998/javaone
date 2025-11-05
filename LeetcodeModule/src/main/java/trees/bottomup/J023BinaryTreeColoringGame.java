package trees.bottomup;

import datastructures.TreeNode;

public class J023BinaryTreeColoringGame {

    public static class Solution1 {
        private int leftCount = 0, rightCount =0;

        public boolean btreeGameWinningMove(TreeNode root, int n, int x) {
            rec(root, x);
            int remainingCount = n - leftCount - rightCount - 1;
            int mx = Math.max(remainingCount, Math.max(leftCount, rightCount));
            return mx > (leftCount + rightCount + remainingCount + 1 - mx);
        }

        private int rec(TreeNode root, int x) {
            if(root == null)return 0;
            int l = rec(root.left, x), r= rec(root.right, x);

            if(root.val == x) {
                this.leftCount = l;
                this.rightCount = r;
            }

            return l + r + 1;
        }
    }
}
