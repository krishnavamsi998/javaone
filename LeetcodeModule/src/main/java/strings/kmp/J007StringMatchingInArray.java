package strings.kmp;

import java.util.ArrayList;
import java.util.List;

/*
https://leetcode.com/problems/string-matching-in-an-array/description/

Question:
Given an array of string words, return all strings in words that are a substring of another word. You can return the answer in any order.

 */
public class J007StringMatchingInArray {
    public static class Solution1 {
        public List<String> stringMatching(String[] words) {
            List<String> res = new ArrayList<>();

            for (int i = 0; i < words.length; i++) {
                for (int j = 0; j < words.length; j++) {
                    if (i != j && kmp(words[j], words[i]) != -1) {
                        res.add(words[i]);
                        break;
                    }
                }
            }
            return res;
        }

        private int kmp(String text, String pat) {
            int[] lps = buildLPS(pat);
            int i = 0, j = 0;

            while (i < text.length()) {
                if (text.charAt(i) == pat.charAt(j)) {
                    i++; j++;
                    if (j == pat.length()) return i - j;
                } else if (j > 0) j = lps[j - 1];
                else i++;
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
