import java.util.ArrayList;
import java.util.List;

/*
https://leetcode.com/problems/subsets/
*/

class Solution {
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