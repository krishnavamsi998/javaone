package arrays.twoPointer;

/*
https://leetcode.com/problems/longest-repeating-character-replacement/description/
 */
public class J022LongestRepeatingCharacterReplacement {

    public static class Solution1 {
        public int characterReplacement(String s, int k) {
            int[] freq = new int[123];
            int l = 0, r = 0;
            int answer = 0, maxChar = 0;
            while(r < s.length()) {
                char rightChar = s.charAt(r++);
                maxChar = Math.max(maxChar, ++freq[rightChar]);
                while(r - l - maxChar > k) { // if also works and it is more intuitive
                    char leftChar = s.charAt(l++);
                    freq[leftChar]--;
                }
                answer = Math.max(answer, r - l);
            }

            return answer;
        }
    }
}
