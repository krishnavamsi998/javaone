package arrays.twoPointer;

public class J006LongestSubstringWithoutDuplicates {

    public static class Solution1 {
        public int lengthOfLongestSubstring(String s) {
            int[] arr = new int[256];
            int l = 0, r = 0;
            int answer = 0;
            while(r < s.length()) {
                while(arr[s.charAt(r)] == 1)arr[s.charAt(l++)]--;
                arr[s.charAt(r++)]++;
                answer = Math.max(r - l, answer);
            }
            return answer;
        }
    }
}
