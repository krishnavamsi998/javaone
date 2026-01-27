package arrays.twoPointer;

/*
https://leetcode.com/problems/container-with-most-water/description/
 */
public class J002ContainerWithMostWater {

    public static class Solution1 {
        public int maxArea(int[] height) {
            int n = height.length;
            int l = 0, r = n - 1;

            int answer = 0;
            while(l < r) {
                answer = Math.max((r - l)*Math.min(height[l], height[r]), answer);
                if(height[l] < height[r])l++;
                else r--;
            }

            return answer;
        }
    }
}
