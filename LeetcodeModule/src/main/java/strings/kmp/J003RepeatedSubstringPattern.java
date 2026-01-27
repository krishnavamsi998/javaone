package strings.kmp;

/*

https://leetcode.com/problems/repeated-substring-pattern/description/

Question:
Given a string s, check if it can be constructed by taking a substring of it and appending multiple copies of the substring together.

Hint: If we consider string to be made of n blocks, then the lps for the whole string would be n-1 blocks.
Hint: if strLen - lps can divide the total length, then the answer is true.
 */
public class J003RepeatedSubstringPattern {
    public static class Solution1 {
        public boolean repeatedSubstringPattern(String s) {
            int[] lps = buildLPS(s);
            int len = lps[s.length() - 1];
            return len > 0 && s.length() % (s.length() - len) == 0;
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
