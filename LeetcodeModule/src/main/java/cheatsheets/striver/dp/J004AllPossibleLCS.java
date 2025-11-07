package cheatsheets.striver.dp;

import java.util.*;

/*
https://www.geeksforgeeks.org/problems/print-all-lcs-sequences3413/0
 */
public class J004AllPossibleLCS {

    public class Solution {
        public List<String> allLCS(String s1, String s2) {
            int m = s1.length(), n = s2.length();
            int[][] dp = new int[m+1][n+1];
            for(int i = 1; i<=m; i++) {
                for(int j = 1; j<=n; j++) {
                    if(s1.charAt(i-1) == s2.charAt(j-1)) {
                        dp[i][j] = 1 + dp[i-1][j-1];
                    } else {
                        dp[i][j] = Math.max(dp[i-1][j], dp[i][j-1]);
                    }
                }
            }

            Set<String> answer = new HashSet<>();
            Set<String> visited = new HashSet<>();
            rec(dp, m, n, visited, answer, s1, s2, new StringBuilder());
            List<String> answerList = new ArrayList<>(answer);
            Collections.sort(answerList);
            return answerList;
        }

        private void rec(int[][] dp, int i, int j, Set<String> visited, Set<String> answer, String s1, String s2, StringBuilder sb) {
            if(dp[i][j] == 0) {
                answer.add(sb.reverse().toString());
                sb.reverse();
                return;
            }
            String key = i + "+" + j + "+" + sb.toString();
            if(visited.contains(key))return;
            visited.add(key);
            if(s1.charAt(i-1) == s2.charAt(j-1)) {
                sb.append(s1.charAt(i-1));
                rec(dp, i-1, j-1, visited, answer, s1, s2, sb);
                sb.deleteCharAt(sb.length() -1 );
            } else {
                if(dp[i][j-1] == dp[i][j])
                    rec(dp, i, j-1, visited, answer, s1, s2, sb);
                if(dp[i-1][j] == dp[i][j]) {
                    rec(dp, i-1, j, visited, answer, s1, s2, sb);
                }
            }
        }
    }

}
