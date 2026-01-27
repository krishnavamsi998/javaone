package sorting;

import java.util.Random;


/*
https://leetcode.com/problems/sort-even-and-odd-indices-independently/
 */
public class J002OddEvenSort {
    public class Solution {
        Random rand = new Random();
        public int[] sortEvenOdd(int[] nums) {
            if(nums.length%2 == 0) {
                quickSort(nums, 0, nums.length - 2, true);
                quickSort(nums, 1, nums.length - 1, false);
            } else {
                quickSort(nums, 0, nums.length - 1, true);
                quickSort(nums, 1, nums.length - 2, false);
            }

            return nums;

        }

        private void quickSort(int[] nums, int l, int r, boolean flag) {
            if(r-l <= 1)return;
            int pivot = randomPartition(nums, l, r, flag);
            quickSort(nums, l, pivot - 2, flag);
            quickSort(nums, pivot + 2, r, flag);
        }

        private int randomPartition(int[] nums, int l, int r, boolean flag) {
            int swapIndex = l + 2*rand.nextInt( (r-l+1)/2 + 1);
            swap(nums, swapIndex, r);
            return partition(nums, l, r, flag);
        }

        private int partition(int[] nums, int l, int r, boolean flag) {
            int pivot = nums[r];
            int i = l;
            for(int j = l; j<r; j+= 2) {
                if(flag) {
                    if(nums[j] <= pivot) {
                        swap(nums, i, j);
                        i+=2;}
                } else {
                    if(nums[j] > pivot) {
                        swap(nums, i, j);
                        i+=2;
                    }
                }


            }
            swap(nums, i, r);
            return i;
        }

        private void swap(int[] nums, int x, int y) {
            int temp = nums[x];
            nums[x] = nums[y];
            nums[y] = temp;
        }
    }
}
