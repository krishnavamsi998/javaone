package strings;

/*
https://leetcode.com/problems/string-to-integer-atoi/
 */
public class J010StringATOI {
    public static class Solution1 {
        public int myAtoi(String s) {
            s = s.trim();
            if(s.length() == 0)return 0;
            int i = 0, sign = 1;
            if(s.charAt(0) == '+' || s.charAt(0) == '-') {
                if(s.charAt(0) == '+')sign = 1;
                else sign = -1;
                i++;
            }

            long result = 0;
            while(i < s.length() && Character.isDigit(s.charAt(i))) {
                char c = s.charAt(i);
                result = result*10 + (c - '0');
                i++;

                if(sign > 0 && result >= Integer.MAX_VALUE)return Integer.MAX_VALUE;
                if(sign < 0 && result >= -(long)Integer.MIN_VALUE)return Integer.MIN_VALUE;
            }

            return (int)(sign*result);

        }
    }
}
