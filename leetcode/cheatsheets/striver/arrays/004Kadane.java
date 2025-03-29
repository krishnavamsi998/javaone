package leetcode.cheatsheets.striver.arrays;

/*
https://leetcode.com/problems/maximum-subarray

1. If the current element is included, then we need to find the length of next consecutive elements
that give the max value
2. Essentially nums[i] + maxSubarray(i+1, nums.size() -1) with i+1 included.
*/


//tle tle tle tle tle tle tle tle
class Solution {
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


class Solution2 {
    public int maxSubArray(int[] nums) {
        int currMax = 0, allMax = (int)-1e5;
        for(int i : nums) {
            currMax = Integer.max(i + currMax, i); //Second argument should not be 0
            allMax = Integer.max(allMax, currMax);
        }
        return allMax;
    }
}

class Solution3 {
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
class Solution4 {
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
