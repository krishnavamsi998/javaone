package meta;

/*
https://leetcode.com/problems/jump-game/description/
 */

public class J103JumpGameOne {
    public static class Solution1 {
        public boolean canJump(int[] nums) {
            int n = nums.length;
            boolean dp[] = new boolean[n];
            dp[n-1] = true;
            for(int i = n-2; i>=0; i--) {
                for(int j = Math.min(nums[i], n-1-i); j>=1; j--) {
                    if(dp[i + j]) {
                        dp[i] = true;
                        break;
                    }
                }
            }

            return dp[0];
        }
    }
}
