package arrays.twoPointer;

import java.util.Arrays;

/*
https://leetcode.com/problems/frequency-of-the-most-frequent-element/
 */

public class J031FrequencyOfMostFrequentArray {

    public static class Solution1 {
        public int maxFrequency(int[] nums, int k) {
            int l = 0, r = 0, n = nums.length;
            Arrays.sort(nums);
            long windowSum = 0;
            int answer = -1;
            while(r < n) {
                windowSum += nums[r];
                while((long)nums[r]*(r-l+1) - windowSum > k) {
                    windowSum -= nums[l++];
                }

                answer = Math.max(answer, (r-l+1));
                r++;
            }
            return answer;
        }
    }
}
