package cheatsheets.striver.dp;

/*
https://www.geeksforgeeks.org/problems/0-1-knapsack-problem0945/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card
*/

public class J004LongestIncreasingSubsequence {
    public class Solution1 {
        public int lengthOfLIS(int[] nums) {
            int n = nums.length;
            int[] end = new int[n];
            int size = 0, answer = 0;
            for(int i : nums) {
                int index = bs(end, i, 0, size - 1);
                if(index >= size)size++;
                end[index] = i;
                answer = Integer.max(answer, size);
            }
            return answer;
        }

        private int bs(int[] end, int find, int l, int r) {
            while (l <= r) {
                int mid = (l + r) /2;
                if(end[mid] < find) l = mid + 1;
                else r = mid - 1;
            }
            return l;
        }
    }
}