package cheatsheets.striver.arrays;
/*
https://leetcode.com/problems/remove-duplicates-from-sorted-array
*/

public class J025RemoveDuplicatesFromSortedArray {
    public static class Solution1 {
        public int removeDuplicates(int[] nums) {
            int i = 0;
            for(int j = 1; j<nums.length; j++) {
                if(nums[i] != nums[j])nums[++i] = nums[j];
            }
            return i + 1;
        }
    }

}