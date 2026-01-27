package arrays.twoPointer;

import java.util.HashSet;
import java.util.Set;

/*
https://leetcode.com/problems/maximum-erasure-value/description/
 */
public class J026MaximumErasureValue {

    public static class Solution1 {
        public int maximumUniqueSubarray(int[] nums) {
            Set<Integer> set = new HashSet<>();
            int l = 0, r = 0, sum = 0, answer = 0;
            while(r < nums.length) {
                while(set.contains(nums[r])) {
                    set.remove(nums[l]);
                    sum -= nums[l];
                    l++;
                }
                set.add(nums[r]);
                sum += nums[r];
                r++;
                answer = Math.max(answer, sum);
            }

            return answer;

        }
    }
}
