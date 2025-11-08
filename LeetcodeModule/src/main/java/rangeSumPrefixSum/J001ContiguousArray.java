package rangeSumPrefixSum;

import java.util.HashMap;
import java.util.Map;

/*
https://leetcode.com/problems/contiguous-array/description/
 */
public class J001ContiguousArray {
    public static class Solution1 {
        public int findMaxLength(int[] nums) {
            int prefixSum = 0, maxLen = 0;
            Map<Integer, Integer> map = new HashMap<>();
            map.put(0, -1);
            for(int i = 0; i<nums.length; i++){
                prefixSum += nums[i] == 1? 1 : -1;
                if(map.containsKey(prefixSum)) {
                    maxLen = Math.max(maxLen, i - map.get(prefixSum));
                } else {
                    map.put(prefixSum, i);
                }
            }

            return maxLen;
        }
    }
}
