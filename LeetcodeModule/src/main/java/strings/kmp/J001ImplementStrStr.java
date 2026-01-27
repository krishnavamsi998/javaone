package strings.kmp;

/*
https://leetcode.com/problems/find-the-index-of-the-first-occurrence-in-a-string/description/
 */

public class J001ImplementStrStr {
    public static class Solution1 {
        public int strStr(String haystack, String needle) {
            if (needle.isEmpty()) return 0;

            int[] lps = buildLPS(needle);
            int i = 0, j = 0;

            while (i < haystack.length()) {
                if (haystack.charAt(i) == needle.charAt(j)) {
                    i++; j++;
                    if (j == needle.length()) return i - j;
                } else {
                    if (j > 0) j = lps[j - 1];
                    else i++;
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
                } else {
                    if (len > 0) len = lps[len - 1];
                    else lps[i++] = 0;
                }
            }
            return lps;
        }
    }
}
