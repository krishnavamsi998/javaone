package leetcode.cheatsheets.striver.arrays;

import java.util.List;
import java.util.Arrays;
import java.util.stream.Collectors;


public class J003NextPermutation {
    public void nextPermutation(int[] nums) {
        List<Integer> arr = Arrays.stream(nums).boxed().collect(Collectors.toList());
        int n = arr.size();

        int i = n-1;
        while(i>=1 && nums[i-1] >= nums[i])i--;

        if(i == 0){
            reverse(nums, 0, n-1);
            return;
        } else {
            reverse(nums, i, n-1);
            int nextIndex = bs(nums, nums[i-1], i, n-1);
            swap(nums, i-1, nextIndex);
            return;
        }
    }

    private void reverse(int[] arr, int i, int j) {
        while(i < j) {
            swap(arr, i++, j--);
        }
    }

    private int bs(int[] arr, int key, int i, int j) {
        if(i>j)return i;
        int mid = (i + j)/2;
        if(arr[mid] <= key) return bs(arr, key, mid + 1, j);
        else return bs(arr, key, i, mid -1);
    }

    private void swap(int[] arr, int a, int b) {
        int temp = arr[a];
        arr[a] = arr[b];
        arr[b] = temp;
    }
}
