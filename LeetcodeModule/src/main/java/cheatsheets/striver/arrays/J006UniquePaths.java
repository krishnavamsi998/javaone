package cheatsheets.striver.arrays;

import java.util.Arrays;

public class J006UniquePaths {
    public static class Solution1 {
        public int uniquePaths(int m, int n) {
            int[][] dp = new int[m][n];
            for(int i = 0; i<m; i++) Arrays.fill(dp[i], -1);
            return rec(dp, 0, 0);
        }

        private int rec(int[][] dp, int i, int j) {
            if(i >= dp.length || j >= dp[0].length)return 0;
            if(i == dp.length - 1 && j == dp[0].length - 1)return 1;
            if(dp[i][j] != -1)return dp[i][j];
            return dp[i][j] = rec(dp, i + 1, j) + rec(dp, i, j + 1);
        }
    }
}
