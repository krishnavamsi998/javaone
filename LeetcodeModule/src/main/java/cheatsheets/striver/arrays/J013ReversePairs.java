

/*
https://leetcode.com/problems/reverse-pairs/description/
*/

public class J013ReversePairs {
    public static class Solution1 {
        public int reversePairs(int[] nums) {
            return mergeCount(nums, 0, nums.length - 1);
        }

        private int mergeCount(int[] nums, int l, int r) {
            if(l >= r) return 0;
            int mid = (l + r)/2;
            int reversePairs = 0;
            reversePairs = mergeCount(nums, l, mid);
            reversePairs += mergeCount(nums, mid + 1, r);
            reversePairs += merge(nums, l, mid, r);
            return reversePairs;
        }

        private int merge(int[] arr, int l, int mid, int r) {
            int leftSize = mid - l + 1;
            int rightSize = r - mid;
            int left[] = new int[leftSize], right[] = new int[rightSize];
            for(int i = 0; i<leftSize; i++) left[i] = arr[l + i];
            for(int i = 0; i<rightSize; i++) right[i] = arr[mid + 1 + i];

            int i = 0, j = 0, k = l;
            while(i < leftSize && j < rightSize) {
                if(left[i] <= right[j]) {
                    arr[k++] = left[i++];
                } else {
                    arr[k++] = right[j++];
                }
            }
            while(i < leftSize)arr[k++] = left[i++];
            while(j < rightSize)arr[k++] = right[j++];

            int reversePairs = 0;
            i = 0; j = 0;
            while(i < leftSize) {
                while(j < rightSize && left[i] > 2*(long)right[j]) j++;
                reversePairs += j;
                i++;
            }

            return reversePairs;
        }
    }
}
