package sorting;

import java.util.Random;

public class J001QuickSort {
    public class Solution {
        Random rand = new Random();
        public int[] sortArray(int[] nums) {
            quickSort(nums, 0, nums.length - 1);
            return nums;
        }

        private void quickSort(int[] nums, int l, int r) {
            if(l >= r)return;
            int pivot = randomPartition(nums, l, r);
            quickSort(nums, l, pivot - 1);
            quickSort(nums, pivot + 1, r);
        }

        private int randomPartition(int[] nums, int l, int r) {
            int swapIndex = l + rand.nextInt(r - l + 1);
            swap(nums, swapIndex, r);
            return partition(nums, l, r);
        }

        private int partition(int[] nums, int l, int r) {
            int pivot = nums[r];
            int i = l-1;
            for(int j = l; j<r; j++) {
                if(nums[j] <= pivot) {
                    i++;
                    swap(nums, i, j);
                }

            }
            swap(nums, i + 1, r);
            return i + 1;
        }

        private void swap(int[] nums, int x, int y) {
            int temp = nums[x];
            nums[x] = nums[y];
            nums[y] = temp;
        }

    }
}
