package arrays.twoPointer;


/*
https://leetcode.com/problems/minimum-window-substring/description/
 */

public class J010MinimumWindowSubstring {

    public static class Solution1 {

        public String minWindow(String s, String t) {
            int required = t.length();
            int[] need = new int[123];
            for(char c : t.toCharArray())need[c]++;

            int start = 0, minLen = Integer.MAX_VALUE, l = 0, r = 0;

            while(r < s.length()) {
                char rightChar = s.charAt(r);
                if(need[rightChar] > 0)required--;
                need[rightChar]--;
                r++;

                while(required == 0) {
                    if(minLen > r - l) {
                        minLen = r-l;
                        start = l;
                    }
                    char leftChar = s.charAt(l);
                    if(++need[leftChar] > 0)required++;
                    l++;
                }
            }

            return minLen == Integer.MAX_VALUE ? "" : s.substring(start, start + minLen);
        }
    }
}
