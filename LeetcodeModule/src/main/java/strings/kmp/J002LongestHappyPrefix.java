package strings.kmp;

/*
https://leetcode.com/problems/longest-happy-prefix/

Question:
A string is called a happy prefix if is a non-empty prefix which is also a suffix (excluding itself).
Given a string s, return the longest happy prefix of s. Return an empty string "" if no such prefix exists.



Hint:The last value of lps (longest prefix which is also a suffix for the complete string) doesn't need to be the largest among
all the lps values.
 */
public class J002LongestHappyPrefix {
    public static class Solution1 {
        private int[] buildLPS(String s) {
            int n = s.length();
            int[] lps = new int[n];
            int i = 1, len = 0;
            while(i < s.length()) {
                if(s.charAt(i) == s.charAt(len)) {
                    len++;
                    lps[i] = len; i++;
                } else {
                    if(len > 0) {
                        len = lps[len - 1];
                    } else {
                        i++;
                    }
                }
            }

            return lps;
        }
        public String longestPrefix(String s) {
            int[] lps = buildLPS(s);
            return s.substring(0, lps[lps.length - 1]);
        }
    }
}
