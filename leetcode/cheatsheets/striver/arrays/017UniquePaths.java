
/*
https://leetcode.com/problems/unique-paths/
*/

class Solution {
    public int uniquePaths(int m, int n) {
        int dp[][] = new int[m][n];
        return rec(dp, 0, 0);
    }

    private int rec(int dp[][], int i, int j) {
        if(i >= dp.length || j >= dp[0].length)return 0;
        if(i == dp.length - 1 || j == dp[0].length - 1)return 1;
        if(dp[i][j] != 0)return dp[i][j];
        return dp[i][j] += rec(dp, i + 1, j) + rec(dp, i, j + 1);
    }
}