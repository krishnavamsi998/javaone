package strings.kmp;

/*
https://leetcode.com/problems/rotate-string/description/

Question:
Given two strings s and goal, return true if and only if s can become goal after some number of shifts on s.
A shift on s consists of moving the leftmost character of s to the rightmost position.
 */

public class J006RotateString {
    public static class Solution1 {
        public boolean rotateString(String s, String goal) {
            if (s.length() != goal.length()) return false;
            return kmp(s + s, goal) != -1;
        }

        private int kmp(String text, String pat) {
            int[] lps = buildLPS(pat);
            int i = 0, j = 0;

            while (i < text.length()) {
                if (text.charAt(i) == pat.charAt(j)) {
                    i++; j++;
                    if (j == pat.length()) return i - j;
                } else if (j > 0) {
                    j = lps[j - 1];
                } else {
                    i++;
                }
            }
            return -1;
        }

        private int[] buildLPS(String s) {
            int[] lps = new int[s.length()];
            int i = 1, len = 0;
            while (i < s.length()) {
                if (s.charAt(i) == s.charAt(len)) {
                    lps[i++] = ++len;
                } else if (len > 0) len = lps[len - 1];
                else i++;
            }
            return lps;
        }
    }
}
