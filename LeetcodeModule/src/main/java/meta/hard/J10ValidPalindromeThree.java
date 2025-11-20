package meta.hard;

/*
https://leetcode.ca/all/1216.html

Given a string s and an integer k, find out if the given string is a K-Palindrome or not.
A string is K-Palindrome if it can be transformed into a palindrome by removing at most k characters from it.
 */
public class J10ValidPalindromeThree {
    public static class Solution1 {
        public boolean isValidPalindrome(String s, int k) {
            int n = s.length();
            int[][] dp = new int[n][n];

            // dp[i][j] = longest palindromic subsequence in s[i..j]
            for (int i = n - 1; i >= 0; i--) {
                dp[i][i] = 1;
                for (int j = i + 1; j < n; j++) {
                    if (s.charAt(i) == s.charAt(j)) {
                        dp[i][j] = dp[i + 1][j - 1] + 2;
                    } else {
                        dp[i][j] = Math.max(dp[i + 1][j], dp[i][j - 1]);
                    }
                }
            }

            int lps = dp[0][n - 1];
            return n - lps <= k;
        }
    }
}
