package leetcode.cheatsheets.striver.arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
/*
 
Given an array nums of n integers, return an array of all the unique quadruplets [nums[a], nums[b], nums[c], nums[d]] such that:

0 <= a, b, c, d < n
a, b, c, and d are distinct.
nums[a] + nums[b] + nums[c] + nums[d] == target
You may return the answer in any order.

Example 1:

Input: nums = [1,0,-1,0,-2,2], target = 0
Output: [[-2,-1,1,2],[-2,0,0,2],[-1,0,0,1]]
Example 2:

Input: nums = [2,2,2,2,2], target = 8
Output: [[2,2,2,2]]
 
 */


public class J021FourSum {
    public static class Solution1 {
        public List<List<Integer>> fourSum(int[] nums, int target) {
            Arrays.sort(nums);
            List<List<Integer>> answer = new ArrayList<>();
            for(int i = 0; i < nums.length - 3; i++) {
                for(int j = i + 1; j<nums.length - 2; j++) {
                    int l = j + 1, r = nums.length - 1;
                    while (l < r) {
                        int total = nums[i] + nums[j] + nums[l] + nums[r];
                        if(total < target)l++;
                        else if(total > target)r--;
                        else {
                            List<Integer> tempAnswer = new ArrayList<>();
                            tempAnswer.add(nums[i]);
                            tempAnswer.add(nums[j]);
                            tempAnswer.add(nums[l]);
                            tempAnswer.add(nums[r]);
                            answer.add(tempAnswer);
                            while(l < r && nums[l] == nums[l+1])l++;
                            while(l < r && nums[r] == nums[r+1])r--;
                        }
                    }
                    while(j < nums.length - 2 && nums[j] == nums[j + 1])j++;

                }
                while(i < nums.length - 3 && nums[i] == nums[i+ 1])i++;
            }
            return answer;
        }
    }
}