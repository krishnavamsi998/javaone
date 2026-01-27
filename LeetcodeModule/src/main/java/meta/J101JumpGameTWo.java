package meta;

import java.util.Arrays;

/*
https://leetcode.com/problems/jump-game-ii/
 */

public class J101JumpGameTWo {
    public static class Solution1 {
        public int jump(int[] nums) {
            int n = nums.length;
            int[] dp = new int[n];
            Arrays.fill(dp, Integer.MAX_VALUE/2);
            dp[n-1] = 0;
            for(int i = n-2; i>=0 ; i--) {
                for(int j = Math.min(nums[i], n-1-i); j>=1; j--) {
                    dp[i] = Math.min(dp[i], 1 + dp[i + j]);
                }
            }

            return dp[0];
        }
    }
}
