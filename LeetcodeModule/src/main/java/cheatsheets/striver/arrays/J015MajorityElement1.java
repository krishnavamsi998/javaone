package cheatsheets.striver.arrays;


/*
https://leetcode.com/problems/majority-element/
 */
public class J015MajorityElement1 {
    public static class Solution1 {
        public int majorityElement(int[] nums) {
            int count = 0, element = -1;
            for(int i : nums) {
                if(count == 0)element = i;
                if(element == i)count++;
                else count--;
            }

            return element;
        }
    }
}
