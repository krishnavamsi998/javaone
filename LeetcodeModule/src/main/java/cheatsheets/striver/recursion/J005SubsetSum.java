package cheatsheets.striver.recursion;

import java.util.ArrayList;
import java.util.List;


/*
https://www.geeksforgeeks.org/problems/subset-sums2234/1
 */

public class J005SubsetSum {
    public static class Solution1 {
        public ArrayList<Integer> subsetSums(int[] arr) {
            List<Integer> answer = new ArrayList<>();
            rec(arr, 0, 0, answer);
            return new ArrayList<>(answer);
        }

        private void rec(int[] arr, int ind, int sum, List<Integer> answer) {
            answer.add(sum);
            for(int i = ind; i<arr.length; i++) {
                rec(arr, i + 1, sum + arr[i], answer);
            }
        }
    }
}
