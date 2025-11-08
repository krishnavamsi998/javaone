package cheatsheets.striver.arrays;

/*
https://leetcode.com/problems/maximum-subarray

1. If the current element is included, then we need to find the length of next consecutive elements
that give the max value
2. Essentially nums[i] + maxSubarray(i+1, nums.size() -1) with i+1 included.
*/


//tle tle tle tle tle tle tle tle

public class J004Kadane {
    public static class Solution1 {
        public int maxSubArray(int[] nums) {
            int l = 0, r = 0, sum = 0;
            int answer = Integer.MIN_VALUE;
            while(r < nums.length) {
                sum += nums[r];
                answer = Math.max(answer, sum);
                while (sum < 0) {
                    sum -= nums[l];
                    l++;
                }
                r++;
            }
            return answer;
        }
    }

    public static class Solution2 {
        public int maxSubArray(int[] nums) {
            int answer = nums[0];
            for(int i = 1; i<nums.length; i++) {
                nums[i] = Math.max(nums[i], nums[i] + nums[i-1]);
                answer = Math.max(nums[i], answer);
            }
            return answer;
        }
    }

    public static class Solution3 {
        public int maxSubArray(int[] nums) {
            return rec(nums, 0, false);
        }

        private static int rec(int[] nums, int i, boolean shouldTake) {
            if(i == nums.length) { //imp imp imp imp imp imp imp imp imp imp imp
                if(shouldTake) return 0;
                else return (int)(-1e5); //edge case [-10]
            }

            if(shouldTake) {
                return Integer.max(0, nums[i] + rec(nums, i + 1, true));
            }
            return Integer.max(rec(nums, i + 1, false), nums[i] + rec(nums, i + 1, true));
        }
    }
}


