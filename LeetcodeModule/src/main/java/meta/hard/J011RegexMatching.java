package meta.hard;

/*
https://leetcode.com/problems/regular-expression-matching/description/

Question:
Given an input string s and a pattern p, implement regular expression matching with support for '.' and '*' where:
'.' Matches any single character.
'*' Matches zero or more of the preceding element.
The matching should cover the entire input string (not partial).

Hint: i and j are indexes on s and p respectively and solve it as if the question was about s.substring(i) and p.substring(j)
Hint: only charAt(i) == charAt(j) || charAt(j) == '.' would be legit match
Hint: else charAt(j + 1) == '*', which skips the current character in the pattern and the start
Hint: If not the above two cases, then the current selection is a definite false.
Hint: If first case is true, even then charAt(j + 1) could be '*'. rec(i, j + 2) || rec(i + 1, j).
Hint: Never do rec(i + 1, j + 2, dp). That case would be automatically handled when first case if false and second becomes true.
Hint: when i == n, we need to check if p == 'a*b*c*' and all other combinations which could match the "" pattern.
 */

import java.util.Arrays;

public class J011RegexMatching {

    public static class Solution1 {
        public boolean isMatch(String s, String p) {
            int n = s.length(), m = p.length();
            int[][] dp = new int[n + 1][m + 1];
            for(int i = 0; i<n; i++) Arrays.fill(dp[i], -1);
            rec(s, p, 0, 0, dp);


            return dp[0][0] > 0;
        }

        private int rec(String s, String p, int i, int j, int[][] dp) {
            if(i == s.length()) {
                while(j < p.length() - 1 && p.charAt(j +1) == '*') j += 2;
                if(j == p.length())return 1;
                else return 0;
            }
            if(j == p.length()) return 0;

            if(dp[i][j] != -1)return dp[i][j];

            char ic = s.charAt(i), jc = p.charAt(j);

            if( (ic == jc) || (jc == '.')) {
                if( (j + 1) < p.length() && p.charAt(j + 1) == '*') {
                    return dp[i][j] = rec(s, p, i, j + 2, dp) + rec(s, p, i + 1, j, dp);
                } else {
                    return dp[i][j] = rec(s, p, i + 1, j + 1, dp);
                }
            } else if( (j + 1 < p.length()) && p.charAt(j + 1) == '*') {
                return dp[i][j] = rec(s, p, i, j + 2, dp);
            } else {
                return dp[i][j] = 0;
            }
        }
    }

    public static class Solution2 {
        public boolean isMatch(String s, String p) {
            int n = s.length(), m = p.length();
            boolean[][] dp = new boolean[n + 1][m + 1];
            dp[n][m] = true;

            for (int i = n; i >= 0; i--) {
                for (int j = m - 1; j >= 0; j--) {
                    boolean firstMatch = (i < n) && (s.charAt(i) == p.charAt(j) || p.charAt(j) == '.');
                    if (j < m - 1 && p.charAt(j + 1) == '*') {
                        dp[i][j] = dp[i][j + 2] || (firstMatch && dp[i + 1][j]);
                    } else {
                        dp[i][j] = firstMatch && dp[i + 1][j + 1];
                    }
                }
            }

            return dp[0][0];
        }
    }
}
