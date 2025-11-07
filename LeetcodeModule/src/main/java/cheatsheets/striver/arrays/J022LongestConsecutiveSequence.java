package leetcode.cheatsheets.striver.arrays;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
/*
https://leetcode.com/problems/longest-consecutive-sequence
*/

//TLE TLE TLE TLE TLE

public class J022LongestConsecutiveSequence {
    public static class Solution1 {
        public int longestConsecutive(int[] nums) {
            Set<Integer> set = new HashSet<>();
            int answer = 0;
            for(int i : nums) set.add(i);
            for(int i : nums) {
                if(!set.contains(i-1)) {
                    int len = 1;
                    int x = i + 1;
                    while(set.contains(x)) {
                        len++; x++;
                    }
                    answer = Integer.max(answer, len);
                }
            }
            return answer;
        }
    }
    public static class Solution2 {
        public int longestConsecutive(int[] nums) {
            if(nums.length == 0)return 0; //imp imp imp imp imp imp
            Arrays.sort(nums);
            int answer = 1, len = 1;
            for(int i = 1; i<nums.length; i++) {
                if(nums[i] == nums[i-1])continue;
                if(nums[i] == nums[i-1] + 1) {
                    len++;
                    answer = Integer.max(answer, len);
                } else {
                    len = 1;
                }
            }
            return answer;
        }
    }

    public static class Solution3 {
        public int longestConsecutive(int[] nums) {
            Map<Integer, Integer> mp = new HashMap<>();
            int answer = 0;
            for(int i : nums) {
                mp.put(i, mp.get(i-1) + mp.get(i+1) + 1);
                mp.put(i - mp.get(i-1), mp.get(i));
                mp.put(i + mp.get(i + 1), mp.get(i));
                answer = Integer.max(answer, mp.get(i));
            }
            return answer;
        }
    }
}
