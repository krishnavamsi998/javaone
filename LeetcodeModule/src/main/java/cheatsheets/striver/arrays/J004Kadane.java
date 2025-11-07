package leetcode.cheatsheets.striver.arrays;

/*
https://leetcode.com/problems/maximum-subarray

1. If the current element is included, then we need to find the length of next consecutive elements
that give the max value
2. Essentially nums[i] + maxSubarray(i+1, nums.size() -1) with i+1 included.
*/


//tle tle tle tle tle tle tle tle

public class J00Kadane {
    public class Solution1 {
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

    public class Solution2 {
        public int maxSubArray(int[] nums) {
            int answer = nums[0];
            for(int i = 1; i<nums.length; i++) {
                nums[i] = Math.max(nums[i], nums[i] + nums[i-1]);
                answer = Math.max(nums[i], answer);
            }
            return answer;
        }
    }

    public class Solution3 {
        public int maxSubArray(int[] nums){
            int[] dp = new int[nums.length];
            for(int i= 0; i<nums.length; i++) dp[i] = Integer.MIN_VALUE;
            return rec(nums, dp, 0, false);
        }

        public int rec(int[] nums, int[] dp, int i, boolean mustInclude) {
            if(i == nums.length) {
                if(mustInclude)return 0;
                else return Integer.MIN_VALUE;
            }

            if(dp[i] != Integer.MIN_VALUE)return dp[i];

            int val = 0;
            if(mustInclude) {
                val = nums[i] + rec(nums, dp, i + 1, true);
            } else {
                val = Math.max(nums[i] + rec(nums, dp, i + 1, true), rec(nums, dp, i + 1, false));
            }

            dp[i] = val;
            return Math.max(val, 0);
        }
    }
}
class Kadane1 {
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


class Kadane2 {
    public int maxSubArray(int[] nums) {
        int currMax = 0, allMax = (int)-1e5;
        for(int i : nums) {
            currMax = Integer.max(i + currMax, i); //Second argument should not be 0
            allMax = Integer.max(allMax, currMax);
        }
        return allMax;
    }
}

class Kadane3 {
    public int maxSubArray(int[] nums) {
        int answer = nums[0]; //not Integer.MIN_VALUE or 0 or (int)-1e5;
        for(int i = 1; i<nums.length; i++) {
            nums[i] = Integer.max(nums[i], nums[i] + nums[i-1]);
            answer = Integer.max(answer, nums[i]);
        }
        return answer;
    }
}



//Minimum subarray size is k
class Kadane4 {
    public int maxSubArray(int[] nums) {
        int k = 1;
        int ksum = 0;
        for(int i = 0; i<k; i++) {
            ksum += nums[i];
        }
        int currMax = ksum, answer = ksum;

        for(int i = k; i<nums.length; i++) {
            ksum = ksum - nums[i-k] + nums[i];
            currMax = Integer.max(ksum, currMax + nums[i]);
            answer = Integer.max(answer, currMax);
        }
        return answer;
    }
}
