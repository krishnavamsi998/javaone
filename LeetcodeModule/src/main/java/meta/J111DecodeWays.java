package meta;

import java.util.Arrays;

/*
https://leetcode.com/problems/decode-ways/
 */

public class J111DecodeWays {
    public static class Solution1 {
        int[] dp;
        public int numDecodings(String s) {
            int n = s.length();
            this.dp = new int[n];
            Arrays.fill(dp, -1);
            return rec(s, 0);
        }

        private int rec(String s, int i) {
            if(i == s.length())return 1;

            if(dp[i] != -1)return dp[i];
            char c= s.charAt(i);
            if(c == '0')return dp[i] = 0;

            dp[i] = rec(s, i + 1);
            if(canTakeTwo(s, i)) {
                dp[i] += rec(s, i + 2);
            }
            return dp[i];
        }

        private boolean canTakeTwo(String s, int i) {
            if(i == s.length() -1 )return false;
            char c1 = s.charAt(i), c2 = s.charAt(i + 1);
            if(c1 == '1')return true;
            else if(c1 == '2') {
                if(c2 >= '7')return false;
                else return true;
            }
            return false;
        }
    }
}
