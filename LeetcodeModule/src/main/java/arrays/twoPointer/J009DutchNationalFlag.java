package arrays.twoPointer;

/*
https://leetcode.com/problems/sort-colors/
*/
public class J009DutchNationalFlag {

    public static class Solution1 {
        public void sortColors(int[] nums) {
            int n = nums.length;
            int l = 0, r = n - 1, m = 0;
            while(m <= r) {
                if(nums[m] == 0) {
                    swap(nums, l, m);
                    l++; m++;
                } else if(nums[m] == 1)m++;
                else {
                    swap(nums, m, r);
                    r--;
                }
            }

        }

        private void swap(int[] arr, int a, int b) {
            int temp = arr[a];
            arr[a] = arr[b];
            arr[b] = temp;
        }
    }
}
