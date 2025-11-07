package cheatsheets.striver.arrays;

/*
https://leetcode.com/problems/longest-substring-without-repeating-characters/
*/
public class J024LongestSubstringWithoutRepeatingCharacters {

    public static class Solution1 {
        public int lengthOfLongestSubstring(String s) {
            int arr[] = new int[128];
            int i = 0, j = 0, answer =0 ;
            while(j < s.length()) {
                while(arr[(char)s.charAt(j)] == 1)arr[(char)s.charAt(i++)]--;
                arr[(char)s.charAt(j++)]++;
                answer = Integer.max(answer, j - i);
            }
            return answer;
        }
    }
}