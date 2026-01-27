package strings;

/*
https://leetcode.com/problems/valid-palindrome/
 */
public class J006ValidPalidrome {
    public static class Solution1 {
        public boolean isPalindrome(String s) {
            s = s.toLowerCase();
            int l = 0, r = s.length() - 1;
            while(l < r) {
                char lc = s.charAt(l);
                char rc = s.charAt(r);
                if(!isAlphaNumeric(lc)) {
                    l++;
                } else if(!isAlphaNumeric(rc)) {
                    r--;
                } else {
                    if(lc == rc) {
                        l++;r--;
                    } else {
                        return false;
                    }
                }
            }
            return true;
        }

        private boolean isAlphaNumeric(char c) {
            return (c >= '0' && c <='9') || (c >='a' && c <='z');
        }
    }
}
