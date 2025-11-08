package AmazingQuestions;

import java.util.Random;

/*
https://leetcode.com/problems/random-pick-with-weight/
 */

public class J006RandomPickWithWeight {
    public static class Solution {
        int[] prefixSum;
        int totalSum;
        Random rand;
        public Solution(int[] w) {
            int n = w.length;
            prefixSum = new int[n];
            prefixSum[0] = w[0];
            for(int i = 1; i<n; i++) {
                prefixSum[i] = w[i] + prefixSum[i-1];
            }
            totalSum = prefixSum[n-1];
            rand = new Random();
        }

        public int pickIndex() {
            int pick = rand.nextInt(totalSum) + 1;
            int l = 0, r = prefixSum.length - 1;
            while(l <= r) {
                int mid = (l + r)/2;
                if(prefixSum[mid] < pick)l = mid + 1;
                else r = mid - 1;
            }
            return l;
        }
    }
}
