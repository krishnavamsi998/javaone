package cheatsheets.striver.arrays;
/*
https://leetcode.com/problems/max-consecutive-ones/description/
*/

public class J026MaxConsecutiveOnes {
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