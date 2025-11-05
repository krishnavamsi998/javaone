

import java.util.ArrayList;
import java.util.List;
/*
https://leetcode.com/problems/majority-element-ii/description/
*/

class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int e1 = Integer.MIN_VALUE, e2 = Integer.MIN_VALUE, c1 = 0, c2 = 0;
        for(int i : nums) {
            if(c1 == 0 && i != e2)e1 = i;
            if(c2 == 0 && i != e1)e2 = i;
            if(i == e1)c1++;
            else if(i == e2)c2++;
            else {
                c1--;c2--;
            }
        }

        int threshold = (nums.length/3) + 1;
        c1 = 0; c2 = 0;
        for(int i : nums) {
            if(i == e1)c1++;
            if(i == e2)c2++;
        }

        List<Integer> answer = new ArrayList<>();
        if(c1 >= threshold) answer.add(e1);
        if(c2 >= threshold) answer.add(e2);
        return answer;
    }
}
