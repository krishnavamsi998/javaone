package cheatsheets.striver.recursion;

import java.util.ArrayList;
import java.util.List;

/*
https://leetcode.com/problems/subsets/
*/

public class J001AllSubsetsOne {

    public static class Solution1 {
        public List<List<Integer>> subsets(int[] nums) {
            List<List<Integer>> answer = new ArrayList<>();
            List<Integer> temp = new ArrayList<>();
            rec(nums, 0, temp, answer);
            return answer;
        }

        private void rec(int[] nums, int ind, List<Integer> temp, List<List<Integer>> answer) {
            answer.add(new ArrayList<>(temp));
            for(int i = ind; i<nums.length; i++) {
                temp.add(nums[i]);
                rec(nums, i + 1, temp, answer);
                temp.removeLast();
            }
        }
    }

    public static class Solution2 {
        public List<List<Integer>> subsets(int[] nums) {
            List<List<Integer>> answer = new ArrayList<>();
            List<Integer> temp = new ArrayList<>();
            rec(nums, 0, temp, answer);
            return answer;
        }

        private void rec(int[] nums, int ind, List<Integer> temp, List<List<Integer>> answer) {
            if(ind == nums.length) {
                answer.add(new ArrayList<>(temp));
                return;
            }
            rec(nums, ind + 1, temp, answer);
            temp.add(nums[ind]);
            rec(nums, ind + 1, temp, answer);
            temp.removeLast();
            return;
        }
    }
}
