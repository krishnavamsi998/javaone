package google;
import java.util.*;

class Solution {
    public int countMaxOrSubsets(int[] nums) {
        int n = nums.length;
        int maxOrValue = 0;
        // Calculate the maximum OR value
        for (int num : nums) {
            maxOrValue |= num;
        }
        Integer[][] memo = new Integer[n][maxOrValue + 1];
        return countSubsetsRecursive(nums, 0, 0, maxOrValue, memo);
    }

    private int countSubsetsRecursive(int[] nums, int index, int currentOr, int targetOr, Integer[][] memo) {
        // Base case: reached the end of the array
        if (index == nums.length) {
            return (currentOr == targetOr) ? 1 : 0;
        }

        // Check if the result for this state is already memoized
        if (memo[index][currentOr] != null) {
            return memo[index][currentOr];
        }

        // Don't include the current number
        int countWithout = countSubsetsRecursive(nums, index + 1, currentOr, targetOr, memo);

        // Include the current number
        int countWith = countSubsetsRecursive(nums, index + 1, currentOr | nums[index], targetOr, memo);

        // Memoize and return the result
        return memo[index][currentOr] = countWithout + countWith;
    }
}

class Solution2 {

    public int countMaxOrSubsets(int[] nums) {
        // Calculate the maximum possible OR value
        int maxOrValue = 0;
        for (int num : nums) {
            maxOrValue |= num;
        }

        int totalSubsets = 1 << nums.length; // 2^n subsets
        int subsetsWithMaxOr = 0;

        // Iterate through all possible subsets
        for (int subsetMask = 0; subsetMask < totalSubsets; subsetMask++) {
            int currentOrValue = 0;

            // Calculate OR value for the current subset
            for (int i = 0; i < nums.length; i++) {
                if (((subsetMask) & (1 << i)) == 1) {
                    currentOrValue |= nums[i];
                }
            }

            // If current subset's OR equals maxOrValue, increment count
            if (currentOrValue == maxOrValue) {
                subsetsWithMaxOr++;
            }
        }

        return subsetsWithMaxOr;
    }
}