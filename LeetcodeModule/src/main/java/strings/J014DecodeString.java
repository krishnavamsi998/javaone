package strings;

/*
https://leetcode.com/problems/decode-string/
 */

public class J014DecodeString {
    public static class Solution1 {
        public String decodeString(String s) {
            return rec(s, new int[]{0});
        }

        private String rec(String s, int[] idx) {
            StringBuilder sb = new StringBuilder();
            int num = 0;
            while(idx[0] < s.length()) {
                char c = s.charAt(idx[0]);

                if(Character.isAlphabetic(c)) {
                    sb.append(c);
                    idx[0]++;
                }
                else if(Character.isDigit(c)) {
                    num = num*10 + (c - '0');
                    idx[0]++;
                }
                else if(c == '[') {
                    idx[0]++;
                    String temp = rec(s, idx);
                    while(num > 0){
                        sb.append(temp);
                        num--;
                    }
                }
                else if(c == ']') {
                    idx[0]++;
                    break;
                }
            }

            return sb.toString();
        }
    }
}
