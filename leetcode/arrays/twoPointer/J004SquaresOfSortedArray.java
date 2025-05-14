package arrays.twoPointer;

/*
https://leetcode.com/problems/squares-of-a-sorted-array/
*/
class SquaresOfSortedArray {
    public int[] sortedSquares(int[] nums) {
        int n = nums.length;
        int[] answer = new int[n];
        int left = 0, right = n - 1;
        int i = n - 1;
        while(left <= right) {
            if(Math.abs(nums[left]) >= Math.abs(nums[right])) {
                answer[i--] = nums[left]*nums[left];
                left++;
            } else {
                answer[i--] = nums[right]*nums[right];
                right--;
            }
        }
        return answer;
    }
}
