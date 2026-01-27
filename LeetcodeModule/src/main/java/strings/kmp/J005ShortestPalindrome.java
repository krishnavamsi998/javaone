package strings.kmp;

/*
https://leetcode.com/problems/shortest-palindrome/description/

Question:
You are given a string s. You can convert s to a palindrome by adding characters in front of it.
Return the shortest palindrome you can find by performing this transformation.

 */

public class J005ShortestPalindrome {
    public static class Solution1 {
        public String shortestPalindrome(String s) {
            String rev = new StringBuilder(s).reverse().toString();
            String combined = s + "#" + rev;

            int[] lps = buildLPS(combined);
            int len = lps[combined.length() - 1];

            return rev.substring(0, rev.length() - len) + s;
        }

        private int[] buildLPS(String str) {
            int[] lps = new int[str.length()];
            int i = 1, len = 0;

            while (i < str.length()) {
                if (str.charAt(i) == str.charAt(len)) {
                    lps[i++] = ++len;
                } else if (len > 0) len = lps[len - 1];
                else i++;
            }
            return lps;
        }
    }
}
