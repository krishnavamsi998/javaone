package datastructures;

public class TreeNode {
    public TreeNode left, right;
    public int val;
    public TreeNode() {
        left = null; right = null; val = 0;
    }
    public TreeNode(int val) {
        this.val = val;
        left = null; right = null;
    }
    public TreeNode(int val, TreeNode left, TreeNode right) {
        this.left = left; this.right = right;
        this.val = val;
    }
}