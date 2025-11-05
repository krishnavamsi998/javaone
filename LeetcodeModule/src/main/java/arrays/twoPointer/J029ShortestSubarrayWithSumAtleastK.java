package arrays.twoPointer;


/*
https://leetcode.com/problems/shortest-subarray-with-sum-at-least-k/
 */

import java.util.ArrayDeque;
import java.util.Deque;

public class J029ShortestSubarrayWithSumAtleastK {
    public static class Solution1 {
        public int shortestSubarray(int[] nums, int k) {
            int n = nums.length;
            long[] prefixSum = new long[n + 1];
            for(int i = 0; i<n; i++)prefixSum[i+1] = prefixSum[i] + nums[i];
            Deque<Integer> dq = new ArrayDeque<>();
            int answer = n + 1;
            for(int i = 0; i<=n; i++) {
                while(!dq.isEmpty() && prefixSum[i] - prefixSum[dq.peekFirst()] >= k) {
                    answer = Math.min(answer, i - dq.peekFirst());
                    dq.pollFirst();
                }
                while(!dq.isEmpty() && prefixSum[i] <= prefixSum[dq.peekLast()]) {
                    dq.pollLast();
                }
                dq.add(i);
            }

            return answer == n+1? -1 : answer;
        }
    }
}
