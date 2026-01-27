package arrays.twoPointer;


/*
https://leetcode.com/problems/trapping-rain-water/description/
*/



public class J004TrappingRainWater {

    public static class Solution1 {
        public int trap(int[] height) {
            int n = height.length;
            int l = 0, r = n - 1;

            int answer = 0, maxLeft = 0, maxRight = 0;
            while(l<r) {
                if(height[l] < height[r]) {
                    if(maxLeft < height[l])maxLeft = height[l];
                    else answer += maxLeft - height[l];
                    l++;
                } else {
                    if(maxRight < height[r])maxRight = height[r];
                    else answer  += maxRight - height[r];
                    r--;
                }
            }

            return answer;
        }
    }
}
