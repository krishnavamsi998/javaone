package arrays.twoPointer;

/*
https://leetcode.com/problems/move-zeroes/
*/
public class J005MoveZeros {

    public static class Solution1 {
        public void moveZeroes(int[] nums) {
            int i = 0;

            for(int j = 0; j<nums.length; j++) {
                if(nums[j] != 0){
                    int temp = nums[j];
                    nums[j] = 0;
                    nums[i++] = temp;
                }
            }
        }
    }
}
