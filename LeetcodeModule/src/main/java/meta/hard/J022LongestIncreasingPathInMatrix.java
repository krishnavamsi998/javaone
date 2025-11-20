package meta.hard;

import java.util.Arrays;

/*
https://leetcode.com/problems/longest-increasing-path-in-a-matrix/

Question:
Given an m x n integers matrix, return the length of the longest increasing path in matrix.
From each cell, you can either move in four directions: left, right, up, or down.
You may not move diagonally or move outside the boundary (i.e., wrap-around is not allowed).

 */
public class J022LongestIncreasingPathInMatrix {
    public static class Solution1 {
        public int longestIncreasingPath(int[][] matrix) {
            int m = matrix.length, n = matrix[0].length;
            int[][] dp = new int[m][n];
            for(int i = 0; i<m; i++) Arrays.fill(dp[i], -1);

            int answer = 1;
            for(int i =0 ; i<m; i++) {
                for(int j = 0; j<n; j++) {
                    if(dp[i][j] == -1) {
                        dp[i][j] = rec(matrix, i, j, -1, dp);
                        answer = Math.max(answer, dp[i][j]);
                    }
                }
            }
            return answer;
        }

        private int rec(int[][] mat, int i, int j, int prev, int[][] dp) {
            int m = mat.length, n = mat[0].length;
            if(i <0 || i >= m || j < 0 || j >= n || mat[i][j] <= prev)return 0;
            if(dp[i][j] != -1)return dp[i][j];

            int hold = mat[i][j];

            int up = rec(mat, i + 1, j, hold, dp);
            int down = rec(mat, i - 1, j, hold, dp);
            int right = rec(mat, i, j + 1, hold, dp);
            int left = rec(mat, i, j - 1, hold, dp);

            dp[i][j] = 1 + Math.max(Math.max(up, down), Math.max(left, right));

            return dp[i][j];
        }
    }
}
