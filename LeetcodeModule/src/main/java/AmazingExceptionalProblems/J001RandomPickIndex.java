package AmazingExceptionalProblems;

import java.util.Random;

/*
https://leetcode.com/problems/random-pick-index/
 */

public class J001RandomPickIndex {
    public static class Solution {
        int[] nums;
        Random rand;
        public Solution(int[] nums) {
            this.nums = nums;
            rand = new Random();
        }

        public int pick(int target) {
            int count = 0, answer = -1;
            for(int i = 0; i<nums.length; i++) {
                if(nums[i] == target) {
                    count++;

                    if(rand.nextInt(count) == 0)answer = i;
                }
            }
            return answer;
        }
    }
}
