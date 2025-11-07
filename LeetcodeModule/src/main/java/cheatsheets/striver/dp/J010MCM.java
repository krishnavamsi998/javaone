package cheatsheets.striver.dp;

import java.util.Arrays;

/*
https://www.geeksforgeeks.org/problems/matrix-chain-multiplication0303/1
 */
public class J010MCM {
    public class Solution1 {
        static int matrixMultiplication(int arr[]) {
            int n = arr.length;
            int[][] dp = new int[n][n];
            for(int i =0; i<n; i++) Arrays.fill(dp[i], -1);
            return rec(arr, 0, arr.length -1, dp);

        }

        static private int rec(int[] arr, int i, int j, int[][] dp) {
            if(j-i == 1)return 0;
            if(dp[i][j] != -1)return dp[i][j];
            int answer = Integer.MAX_VALUE;
            for(int k = i + 1; k<j; k++) {
                answer = Math.min(answer, rec(arr, i, k, dp) + arr[i]*arr[k]*arr[j] + rec(arr, k, j, dp));
            }
            return dp[i][j] = answer;
        }
    }
}
