package arrays.twoPointer;

/*
https://leetcode.com/problems/minimum-swaps-to-group-all-1s-together-ii/
*/

public class J030MinSwapsToGroupAllOnesTogetherInCircularArray {
    public int minSwaps(int[] nums) {
        int windowSize = 0;
        for(int i : nums)windowSize += i;

        int n = nums.length, oneCount = 0, maxOneCount = 0;
        int left = 0, right = 0;
        for(; right < n + windowSize - 1; right++) {
            oneCount += nums[right%n];
            if(right >= windowSize)oneCount -= nums[left++];
            if(right >= windowSize - 1) maxOneCount = Math.max(maxOneCount, oneCount);
        }

        return windowSize - maxOneCount;
    }
}
