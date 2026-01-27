package cheatsheets.striver.dp;

/*
https://www.geeksforgeeks.org/problems/maximum-sum-increasing-subsequence4749/1
 */
public class J006MaxSumIncreasingSequence {

    public class Solution1 {
        public int maxSumIS(int arr[]) {
            int n = arr.length;
            int[] dp = new int[n];
            int answer = Integer.MIN_VALUE;
            for(int i = 0 ;i<n; i++) {
                dp[i] = arr[i];
                answer = Math.max(answer, dp[i]);
            }
            for(int i = 0; i<n; i++) {
                for(int j = 0; j<i; j++) {
                    if(arr[i] > arr[j]) {
                        dp[i] = Math.max(dp[i], arr[i] + dp[j]);
                        answer = Math.max(answer, dp[i]);
                    }
                }
            }
            return answer;
        }
    }

}
