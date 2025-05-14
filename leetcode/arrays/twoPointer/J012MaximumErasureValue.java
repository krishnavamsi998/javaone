package arrays.twoPointer;

import java.util.HashSet;
import java.util.Set;

/*
https://leetcode.com/problems/maximum-erasure-value/description/
 */
class MaximumErasureValue {
    public int maximumUniqueSubarray(int[] nums) {
        Set<Integer> set = new HashSet<>();
        int sum = 0;
        int answer = Integer.MIN_VALUE;
        int left = 0, right = 0;
        for(; right < nums.length; right++) {
            while(set.contains(nums[right])) {
                sum -= nums[left];
                set.remove(nums[left]);
                left++;
            }
            sum += nums[right];
            set.add(nums[right]);
            answer = Math.max(answer, sum);
        }
        return answer;
    }
}
