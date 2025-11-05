package arrays.twoPointer;


/*
https://leetcode.com/problems/squares-of-a-sorted-array/description/
 */

public class J007SquaresOfASortedArray {

    public static class Solution1 {
        public int[] sortedSquares(int[] nums) {
            int n = nums.length;
            int[] answer = new int[n];

            int l = 0, r = n-1, k = n-1;
            while(l<=r) {
                if(Math.abs(nums[l]) > Math.abs(nums[r])) {
                    answer[k--] = nums[l]*nums[l];
                    l++;
                } else {
                    answer[k--] = nums[r]*nums[r];
                    r--;
                }
            }

            return answer;

        }
    }
}
