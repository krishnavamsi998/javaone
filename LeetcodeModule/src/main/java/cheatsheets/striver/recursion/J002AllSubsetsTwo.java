package cheatsheets.striver.recursion;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/*
https://leetcode.com/problems/subsets-ii/description/
*/

public class J002AllSubsetsTwo {
    public static class Solution1 {
        public List<List<Integer>> subsetsWithDup(int[] nums) {
            List<List<Integer>> answer = new ArrayList<>();
            Arrays.sort(nums);
            List<Integer> temp = new ArrayList<>();
            rec(nums, 0, temp, answer);
            return answer;
        }

        private void rec(int[] nums, int ind, List<Integer> temp, List<List<Integer>> answer) {
            answer.add(new ArrayList<>(temp));
            for(int i = ind; i<nums.length; i++) {
                if(i != ind && nums[i] == nums[i-1])continue;
                temp.add(nums[i]);
                rec(nums, i + 1, temp, answer);
                temp.removeLast();
            }
        }
    }

    public static class Solution2 {
        public List<List<Integer>> subsetsWithDup(int[] nums) {
            List<List<Integer>> answer = new ArrayList<>();
            Arrays.sort(nums);
            boolean boolArr[] = new boolean[nums.length];
            rec(nums, 0, boolArr, answer);
            return answer;
        }

        private void rec(int[] nums, int ind, boolean[] boolArr, List<List<Integer>> answer) {
            List<Integer> temp = new ArrayList<>();
            for(int i = 0; i < nums.length; i++) {
                if(boolArr[i])temp.add(nums[i]);
            }
            answer.add(temp);
            for(int i = ind; i<nums.length; i++) {
                if(i != ind && nums[i] == nums[i-1])continue;
                boolArr[i] = true;
                rec(nums, i + 1, boolArr, answer);
                boolArr[i] = false;
            }
        }
    }
}
