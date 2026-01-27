package cheatsheets.striver.arrays;

import java.util.HashMap;
import java.util.Map;


/*
https://leetcode.com/problems/subarray-sum-equals-k/
*/

public class J023SubarraySumEqualToK {
    public static class Solution1 {
        public int subarraySum(int[] nums, int k) {
            Map<Integer, Integer> mp = new HashMap<>();
            mp.put(0, 1);
            int sum = 0, answer = 0;
            for(int i : nums) {
                sum += i;
                if(mp.containsKey(sum - k))answer += mp.get(sum - k);
                mp.put(sum, mp.getOrDefault(sum, 0) + 1);
            }
            return answer;
        }
    }

}