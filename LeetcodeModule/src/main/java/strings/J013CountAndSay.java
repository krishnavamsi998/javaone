package strings;
/*
https://leetcode.com/problems/count-and-say/
 */
public class J013CountAndSay {
    public static class Solution1 {
        public String countAndSay(int n) {
            if(n == 1)return "1";
            return RLE(countAndSay(n-1));
        }

        private String RLE(String s) {
            int count = 1, i = 1;
            StringBuilder sb = new StringBuilder();
            while(i < s.length()) {
                if(s.charAt(i) == s.charAt(i-1)) count++;
                else {
                    sb.append(Integer.toString(count)).append(s.charAt(i-1));
                    count = 1;
                }
                i++;
            }

            sb.append(Integer.toString(count)).append(s.charAt(i-1));
            return sb.toString();
        }
    }
}
