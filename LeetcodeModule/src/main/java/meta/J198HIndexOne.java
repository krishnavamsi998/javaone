package meta;

import java.util.Arrays;

/*
https://leetcode.com/problems/h-index/
 */

public class J198HIndexOne {
    public static class Solution1 {
        public int hIndex(int[] citations) {
            Arrays.sort(citations);
            return bs(citations);
        }

        private int bs(int[] nums) {
            int l = 0, r = nums.length - 1;
            while(l <= r) {
                int mid = (l + r)/2;
                if(nums[mid] >= nums.length - mid)r = mid - 1;
                else l = mid + 1;
            }
            return nums.length - l;
        }
    }
}
