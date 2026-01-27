package cheatsheets.striver.arrays;
/*
https://leetcode.com/problems/trapping-rain-water/
*/

public class J027TrappingRainWater {
    public static class Solution1 {
        public int trap(int[] height) {
            int n = height.length;
            int left[] = new int[n], right[] = new int[n];
            left[0] = height[0];
            right[n-1] = height[n-1];
            for(int i = 1; i<n; i++) left[i] = Integer.max(height[i], left[i-1]);
            for(int i = n-2; i>=0; i--) right[i] = Integer.max(height[i], right[i + 1]);
            int answer = 0;
            for(int i = 0; i<n; i++) {
                answer += Integer.min(left[i], right[i]) - height[i];
            }
            return answer;
        }
    }

}