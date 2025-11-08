package cheatsheets.striver.arrays;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class J019TwoSum {
    public static class Solution1 {
        public int[] twoSum(int[] nums, int target) {
            int n = nums.length;
            int[][] arr = new int[n][2];
            for(int i = 0; i<n; i++) arr[i] = new int[]{nums[i], i};

            Arrays.sort(arr, Comparator.comparingInt(a -> a[0]));

            int l = 0, r = n-1;
            while(l < r) {
                int a = arr[l][0], b = arr[r][0];
                if(a + b == target) return new int[]{arr[l][1], arr[r][1]};
                else if(a + b < target) l++;
                else r--;
            }
            return new int[]{-1, -1};
        }
    }

}
