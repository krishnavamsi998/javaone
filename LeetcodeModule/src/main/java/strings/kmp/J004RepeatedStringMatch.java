package strings.kmp;

/*
https://leetcode.com/problems/repeated-string-match/description/

Given two strings a and b, return the minimum number of times you should repeat string a so that string b is a substring of it.
If it is impossible for b to be a substring of a after repeating it, return -1.

Hint: repeat a until it is bigger than b.
Hint: if we consider the new string to be blocks of string a, then b might not be found in our new string
because the search might not include the end letters of the original string a.
 */

public class J004RepeatedStringMatch {
    public static class Solution1 {
        public int repeatedStringMatch(String a, String b) {
            StringBuilder sb = new StringBuilder();
            int count = 0;

            while (sb.length() < b.length()) {
                sb.append(a);
                count++;
            }

            if (kmp(sb.toString(), b) != -1) return count;

            sb.append(a);
            if (kmp(sb.toString(), b) != -1) return count + 1;

            return -1;
        }

        private int kmp(String text, String pat) {
            int[] lps = buildLPS(pat);
            int i = 0, j = 0;

            while (i < text.length()) {
                if (text.charAt(i) == pat.charAt(j)) {
                    i++; j++;
                    if (j == pat.length()) return i - j;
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
                } else if (len > 0) len = lps[len - 1];
                else i++;
            }
            return lps;
        }
    }
}
