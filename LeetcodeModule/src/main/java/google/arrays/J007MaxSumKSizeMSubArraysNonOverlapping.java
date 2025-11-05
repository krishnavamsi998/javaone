package google.arrays;


/*
https://www.geeksforgeeks.org/max-sum-of-m-non-overlapping-subarrays-of-size-k/
 */

import java.util.Arrays;
import java.util.List;

class MaxSumKSizeMSubArraysNonOverlapping {

    private int rec(int[] sumArr, int ind, int m, int k, int[][] dp) {
        if(m == 0)return 0;
        if(ind > sumArr.length - m*k)return Integer.MIN_VALUE;
        if(dp[ind][m] != -1)return dp[ind][m];

        int answer = Integer.MIN_VALUE;
        for(int i = ind; i<= sumArr.length - m*k; i++) {
            int sum = sumArr[i + k -1] - (i > 0? sumArr[i-1]: 0) ;
            int next = rec(sumArr, i + k, m - 1, k, dp);
            if(next != Integer.MIN_VALUE) {
                answer = Math.max(answer, sum + next);
            }
        }
        return dp[ind][m] = answer;
    }
    public int maxSumMSubarrays(int[] arr, int n, int m, int k) {
        int[][] dp = new int[n][m+1];
        for(int i = 0; i<n; i++) Arrays.fill(dp[i], -1);
        int[] sumArr = new int[n];
        sumArr[0] = arr[0];
        for(int i = 1; i<n; i++)sumArr[i] = sumArr[i-1] + arr[i];

        return rec(sumArr, 0, m, k, dp);
    }
}
