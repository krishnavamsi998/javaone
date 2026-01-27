package meta;

import java.util.Arrays;

/*
https://leetcode.com/problems/unique-paths-ii/
 */

public class J105UniquePathsTwo {
    public static class Solution1 {
        public int uniquePathsWithObstacles(int[][] obstacleGrid) {
            int m = obstacleGrid.length, n = obstacleGrid[0].length;
            int[][] dp = new int[m][n];
            for(int i = 0; i<m; i++) Arrays.fill(dp[i], -1);
            return rec(obstacleGrid, 0, 0, dp);
        }

        private int rec(int[][] mat, int i, int j, int[][] dp) {
            int m = mat.length, n = mat[0].length;
            if(i>=m || i < 0 || j >= n || j < 0 || mat[i][j] == 1)return 0;
            if(i == m-1 && j == n-1)return 1;
            if(dp[i][j] != -1)return dp[i][j];
            mat[i][j] = 1;
            int ways = 0;
            ways += rec(mat, i + 1, j, dp);
            ways += rec(mat, i, j + 1, dp);
            dp[i][j] = ways;

            mat[i][j] = 0;

            return dp[i][j];
        }
    }
}
