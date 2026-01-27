package cheatsheets.striver.recursion;

import java.util.ArrayList;
import java.util.List;

/*
https://leetcode.com/problems/permutation-sequence/description/
*/

public class J007KthPermutation {

    public class Solution {
        public String getPermutation(int n, int k) {
            int nMinusOneFact = 1;
            List<Integer> arr = new ArrayList<>();
            for(int i = 1; i<n; i++) {
                nMinusOneFact *= i;
                arr.add(i);
            }
            arr.add(n);

            String answer = "";
            while(true) {
                int index = k/nMinusOneFact;
                if(k%nMinusOneFact == 0) {
                    index -= 1;
                }
                answer += Integer.toString(arr.get(index));
                arr.remove(index);
                if(arr.isEmpty())break;
                k = k - (index)*nMinusOneFact;
                nMinusOneFact /= arr.size();
            }
            return answer;
        }
    }

}