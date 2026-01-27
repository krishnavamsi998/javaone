package meta;

/*
https://leetcode.com/problems/permutations/
 */

import java.util.ArrayList;
import java.util.List;

public class J102Permutations {
    public static class Solution1 {
        public List<List<Integer>> permute(int[] nums) {
            List<List<Integer>> answer = new ArrayList<>();
            rec(nums, 0, answer);
            return answer;
        }

        private void rec(int[] nums, int i, List<List<Integer>> answer) {
            if(i == nums.length) {
                List<Integer> temp = new ArrayList<>();
                for(int each : nums)temp.add(each);
                answer.add(temp);
            }
            for(int j = i; j<nums.length; j++) {
                swap(nums, i, j);
                rec(nums, i + 1, answer);
                swap(nums, i, j);
            }
        }

        private void swap(int[] nums, int i, int j) {
            int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;
        }
    }
}
