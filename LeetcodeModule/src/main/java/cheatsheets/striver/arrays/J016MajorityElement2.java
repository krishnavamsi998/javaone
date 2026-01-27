package cheatsheets.striver.arrays;

import java.util.ArrayList;
import java.util.List;

/*
https://leetcode.com/problems/majority-element-ii/description/
 */
public class J016MajorityElement2 {
    public static class Solution1 {
        public List<Integer> majorityElement(int[] nums) {
            int c1 = 0, c2 = 0, e1 = Integer.MIN_VALUE, e2 = Integer.MIN_VALUE;
            for(int i : nums) {
                if(c1 == 0 && i != e2)e1 = i;
                if(c2 == 0 && i != e1)e2 = i;

                if(i == e1)c1++;
                else if(i == e2)c2++;
                else {
                    c1--; c2--;
                }
            }

            int nc1 = 0, nc2 = 0;
            for(int i : nums) {
                if (i == e1)nc1++;
                if (i == e2)nc2++;
            }

            List<Integer> answer = new ArrayList<>();
            int required = nums.length/3;
            if(nc1 > required) answer.add(e1);
            if(nc2 > required) answer.add(e2);
            return answer;
        }
    }
}
