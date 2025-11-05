package cheatsheets.striver.recursion;

import java.util.ArrayList;
import java.util.List;


/*
https://leetcode.com/problems/palindrome-partitioning/
*/


public class J006PalindromePartitioning {
    public static class Solution1 {
        public List<List<String>> partition(String s) {
            List<List<String>> answer = new ArrayList<>();
            List<String> temp = new ArrayList<>();
            rec(s, 0, temp, answer);
            return answer;
        }

        private void rec(String s, int i, List<String> temp, List<List<String>> answer) {
            if(i == s.length()) {
                answer.add(new ArrayList<>(temp));
                return;
            }

            for(int j = i; j<s.length(); j++) {
                if(isPalindrome(s, i, j)) {
                    temp.add(s.substring(i, j + 1));
                    rec(s, j + 1, temp, answer);
                    temp.removeLast();
                }
            }
        }

        private boolean isPalindrome(String s, int i, int j) {
            while(i<j) {
                if(s.charAt(i++) != s.charAt(j--))return false;
            }
            return true;
        }
    }


    public static class Solution2 {
        public List<List<String>> partition(String s) {
            int n = s.length();
            boolean[][] dp = new boolean[n][n];
            for(int i = 0; i<n; i++) dp[i][i] = true;
            for(int i = 0; i<n-1; i++) dp[i][i+1] = (s.charAt(i) == s.charAt(i + 1));
            for(int i = n-3; i>=0; i--) {
                for(int j = n-1; j>=i+2; j--) {
                    dp[i][j] = (s.charAt(i) == s.charAt(j)) && dp[i+1][j-1];
                }
            }

            List<List<String>> answer = new ArrayList<>();
            List<String> temp = new ArrayList<>();
            rec(s, 0 , temp, answer, dp);
            return answer;
        }

        private void rec(String s, int ind, List<String> temp, List<List<String>> answer, boolean[][] dp) {
            if(ind == s.length()) {
                answer.add(new ArrayList<>(temp));
                return;
            }

            for(int i = ind; i<s.length(); i++) {
                if(dp[ind][i]) {
                    temp.add(s.substring(ind, i + 1));
                    rec(s, i + 1, temp, answer, dp);
                    temp.removeLast();
                }
            }
        }
    }
}
