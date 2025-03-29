package leetcode.cheatsheets.striver.arrays;
import java.util.ArrayList;
import java.util.List;


/*
https://leetcode.com/problems/majority-element/description/
*/

class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int e1 = 0, e2 = 0, c1 = 0, c2 = 0;
        for(int i : nums) {
            if(c1 == 0 && i != e2)e1 = i;
            else if(c2 == 0 && i != e1)e2 = i;

            if(i == e1)c1++;
            else if(i == e2)c2++;
            else {
                c1--;c2--;
            }
        }

        int mini = (int)(nums.length/3) + 1;
        c1 = 0; c2 = 0;
        for(int i : nums) 
            if(i == e1)c1++;
            else if(i==e2)c2++;

        List<Integer> answer = new ArrayList<>();
        if(c1 >= mini)answer.add(e1);
        if(c2 >= mini)answer.add(e2);
        return answer;
    }
}