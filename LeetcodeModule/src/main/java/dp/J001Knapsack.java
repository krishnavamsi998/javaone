package dp;

import java.util.*;

/*
https://www.geeksforgeeks.org/problems/0-1-knapsack-problem0945/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card
 */
public class J001Knapsack {

    public static class Solution1 {
        static int knapsack(int W, int val[], int wt[]) {
            int n = val.length;
            int[][] dp = new int[n + 1][W + 1];
            for(int i =0; i<=n; i++)java.util.Arrays.fill(dp[i], -1);
            return rec(val, wt, n, W, dp);
        }

        private static int rec(int[] val, int[] wt, int ind, int cap, int[][] dp) {
            if(ind == 0)return 0;
            if(cap == 0)return 0;
            if(dp[ind][cap] != -1)return dp[ind][cap];
            if(wt[ind - 1] <= cap) {
                return dp[ind][cap] = Math.max(val[ind-1] + rec(val, wt, ind - 1, cap - wt[ind - 1], dp), rec(val, wt, ind - 1, cap, dp));

            }
            return dp[ind][cap] = rec(val, wt, ind - 1, cap, dp);
        }
    }

    public static class Solution2 {
        static int knapsack(int W, int val[], int wt[]) {
            int n = val.length;
            int[][] dp = new int[n + 1][W + 1];

            for(int i = 1; i<=n; i++) {
                for(int j = 1; j<=W; j++) {
                    if(wt[i - 1] <= j) {
                        dp[i][j] = Math.max(val[i-1] + dp[i-1][j-wt[i-1]], dp[i-1][j]);
                    } else {
                        dp[i][j] = dp[i-1][j];
                    }
                }
            }

            return dp[n][W];
        }
    }
}


