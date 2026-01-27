package trees.bottomup;

import datastructures.TreeNode;

/**
 * Very Very Very good question practice again.
 *  * Very Very Very good question practice again.
 *   * Very Very Very good question practice again.
 *    * Very Very Very good question practice again.
 *     * Very Very Very good question practice again.
 *      * Very Very Very good question practice again.
 *
 *
 *      Reverse a string = new StringBuilder("string").reverse().toString()
 *      repeat a char n times = "c".repeat(n)
 *      String is passed by value not by reference.
 */


public class J028DirectionsFromOneToAnotherNodeInBinaryTree {

    public static class Solution1 {
        public String getDirections(TreeNode root, int startValue, int destValue) {
            StringBuilder sb = new StringBuilder();

            String startPath, destPath;

            find(root, startValue, sb);
            startPath = sb.reverse().toString();

            sb.delete(0, sb.length());

            find(root, destValue, sb);
            destPath = sb.reverse().toString();

            int i = 0, j = 0;
            while(i < startPath.length() && j < destPath.length() && startPath.charAt(i) == destPath.charAt(j)) {
                i++;j++;
            }

            return "U".repeat(startPath.length() - i) + destPath.substring(j);
        }

        private boolean find(TreeNode root, int x, StringBuilder stringBuilder) {
            if(root == null) return false;

            if(root.val == x) {
                return true;
            }

            if(find(root.left, x, stringBuilder)){
                stringBuilder.append("L");
                return true;
            }

            else if(find(root.right, x, stringBuilder)) {
                stringBuilder.append("R");
                return true;
            }

            return false;
        }
    }
}
