
/*
https://leetcode.com/problems/max-consecutive-ones/description/
*/

class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int count = 0, answer = 0;
        for(int i : nums) {
            if(i == 1) {
                count++;
                answer = Integer.max(answer, count);
            } else {
                count = 0;
            }
        }
        return answer;
    }
}