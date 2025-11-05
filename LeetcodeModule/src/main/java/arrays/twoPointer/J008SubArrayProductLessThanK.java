package arrays.twoPointer;

public class J008SubArrayProductLessThanK {

    public static class Solution1 {
        public int numSubarrayProductLessThanK(int[] nums, int k) {
            if(k == 0 || k == 1)return 0;
            int n = nums.length;
            int l = 0, r = 0;
            int product = 1, count = 0;
            while(r < n) {
                product *= nums[r++];
                while(product >= k)product /= nums[l++];
                count += r - l;
            }
            return count;
        }
    }
}
