package cheatsheets.striver.recursionandbacktracking.java;

import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.stream.Collectors;
/*
https://leetcode.com/problems/permutations/description/
*/

public class J001Permutations {
    public class Solution {
        public List<List<Integer>> permute(int[] nums) {
            List<List<Integer>> answer = new ArrayList<>();
            rec(nums, 0, answer);
            return answer;
        }

        private void rec(int[] nums, int ind, List<List<Integer>> answer) {
            if(ind == nums.length) {
                answer.add(Arrays.stream(nums).boxed().collect(Collectors.toList()));
                return;
            }
            for(int i = ind; i<nums.length; i++) {
                swap(nums, ind, i);
                rec(nums, ind + 1, answer);
                swap(nums, ind, i);
            }
        }

        private void swap(int[] nums, int i, int j) {
            int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;
        }
    }
}