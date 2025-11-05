package cheatsheets.striver.recursion;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/*
https://leetcode.com/problems/combination-sum-ii/
*/


public class J004CombinationsTwo {
    public static class Solution1 {
        public List<List<Integer>> combinationSum2(int[] candidates, int target) {
            List<List<Integer>> answer = new ArrayList<>();
            Arrays.sort(candidates);
            List<Integer> temp = new ArrayList<>();
            rec(candidates, 0, target, temp, answer);
            return answer;
        }

        private void rec(int[] nums, int ind, int target, List<Integer> temp, List<List<Integer>> answer) {
            if(target == 0) {
                answer.add(new ArrayList<>(temp));
                return;
            }

            for(int i = ind; i<nums.length; i++) {
                if(i != ind && nums[i] == nums[i-1])continue;
                if(nums[i] > target)break;
                temp.add(nums[i]);
                rec(nums, i + 1, target - nums[i], temp, answer);
                temp.removeLast();
            }
        }
    }
}
