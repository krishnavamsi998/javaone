package google.googleSDESheet;


/*
https://leetcode.com/problems/construct-quad-tree/description/
 */
class QuadTree {
    public Node construct(int[][] grid) {
        return dfs(grid, 0, 0, grid.length);
    }

    private Node dfs(int[][] grid, int x, int y, int len) {
        if(len == 1)return new Node(grid[x][y] == 1, true, null, null, null, null);
        Node ans = new Node();
        Node topLeft = dfs(grid, x, y, len/2);
        Node topRight = dfs(grid, x, y + len/2, len/2);
        Node bottomLeft = dfs(grid, x + len/2, y, len/2);
        Node bottomRight = dfs(grid, x + len/2, y + len/2, len/2);

        if(topLeft.isLeaf && topRight.isLeaf && bottomLeft.isLeaf && bottomRight.isLeaf &&
                topLeft.val == topRight.val && topRight.val == bottomLeft.val & bottomLeft.val == bottomRight.val) {
            ans.val = topLeft.val;
            ans.isLeaf = true;
        } else {
            ans.topLeft = topLeft;
            ans.topRight = topRight;
            ans.bottomLeft = bottomLeft;
            ans.bottomRight = bottomRight;
        }
        return ans;
    }
}

class Node {
    public boolean val;
    public boolean isLeaf;
    public Node topLeft;
    public Node topRight;
    public Node bottomLeft;
    public Node bottomRight;


    public Node() {
        this.val = false;
        this.isLeaf = false;
        this.topLeft = null;
        this.topRight = null;
        this.bottomLeft = null;
        this.bottomRight = null;
    }

    public Node(boolean val, boolean isLeaf) {
        this.val = val;
        this.isLeaf = isLeaf;
        this.topLeft = null;
        this.topRight = null;
        this.bottomLeft = null;
        this.bottomRight = null;
    }

    public Node(boolean val, boolean isLeaf, Node topLeft, Node topRight, Node bottomLeft, Node bottomRight) {
        this.val = val;
        this.isLeaf = isLeaf;
        this.topLeft = topLeft;
        this.topRight = topRight;
        this.bottomLeft = bottomLeft;
        this.bottomRight = bottomRight;
    }
}
