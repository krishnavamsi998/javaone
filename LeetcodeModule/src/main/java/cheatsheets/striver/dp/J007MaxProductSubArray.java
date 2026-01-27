package cheatsheets.striver.dp;


/*
https://leetcode.com/problems/maximum-product-subarray/
 */
public class J007MaxProductSubArray {
    public class Solution1 {
        public int maxProduct(int[] nums) {
            int mx = 1, mn = 1, answer = Integer.MIN_VALUE;
            for(int i : nums) {
                int temp = Math.max(i, Math.max(mx*i, mn*i));
                mn = Math.min(i, Math.min(mx*i, mn*i));
                mx = temp;
                answer = Math.max(answer, mx);
            }

            return answer;
        }
    }
}
