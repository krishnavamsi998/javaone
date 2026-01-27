package binarySearch;

/*
https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/
 */
public class J002FirstAndLastPositionOfElementInSortedArray {
    public static class Solution1 {
        public int[] searchRange(int[] nums, int target) {
            if(nums.length == 0)return new int[]{-1, -1};
            int start = bsStart(nums, target), end = bsEnd(nums, target);
            if(start > end)return new int[]{-1, -1};
            return new int[]{start, end};
        }

        private int bsStart(int[] nums, int target) {
            int l = 0, r = nums.length - 1;
            while(l <= r) {
                int mid = (l + r)/2;
                if(nums[mid] >= target) r = mid - 1;
                else l = mid + 1;
            }
            return l;
        }

        private int bsEnd(int[] nums, int target) {
            int l = 0, r = nums.length - 1;
            while(l <= r) {
                int mid = (l + r)/2;
                if(nums[mid] <= target)l = mid + 1;
                else r = mid - 1;
            }
            return r;
        }
    }
}
