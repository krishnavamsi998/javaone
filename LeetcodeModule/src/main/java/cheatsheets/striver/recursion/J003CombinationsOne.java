package cheatsheets.striver.recursion;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
/*
https://leetcode.com/problems/combination-sum/
*/


public class J003CombinationsOne {
    public static class Solution1 {
        public List<List<Integer>> combinationSum(int[] candidates, int target) {
            List<List<Integer>> answer = new ArrayList<>();
            List<Integer> temp = new ArrayList<>();
            Arrays.sort(candidates);
            rec(candidates, 0, target, temp, answer);
            return answer;
        }

        private void rec(int[] nums, int ind, int target, List<Integer> temp, List<List<Integer>> answer) {
            if(target == 0) {
                answer.add(new ArrayList<>(temp));
                return;
            }
            for(int i = ind; i<nums.length; i++) {
                if(nums[i] > target)break;
                temp.add(nums[i]);
                rec(nums, i, target - nums[i], temp, answer);
                temp.removeLast();
            }
        }
    }

    public static class Solution2 {
        public List<List<Integer>> combinationSum(int[] candidates, int target) {
            List<List<Integer>> answer = new ArrayList<>();
            List<Integer> temp = new ArrayList<>();
            rec(candidates, 0, target, temp, answer);
            return answer;
        }

        private void rec(int[] nums, int i, int target, List<Integer> temp, List<List<Integer>> answer) {
            if(i == nums.length)return;
            if(target == 0) {
                answer.add(new ArrayList<>(temp));
                return;
            }
            if(nums[i] <= target) {
                temp.add(nums[i]);
                rec(nums, i, target - nums[i], temp, answer);
                temp.removeLast();

            }
            rec(nums, i + 1, target, temp, answer);
        }
    }
}
