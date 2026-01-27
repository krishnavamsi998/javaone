package ZMetaDSA.easyProblems.arrays;

/*
https://neetcode.io/problems/valid-word-abbreviation?list=neetcode250
 */
public class J001ValidWordAbbreviation {
    public static class Solution1 {
        public boolean validWordAbbreviation(String word, String abbr) {
            int i = 0, j = 0;
            while(i<word.length() && j < abbr.length()) {
                if(Character.isDigit(abbr.charAt(j))) {
                    if(abbr.charAt(j) == '0')return false;
                    int skip = 0;
                    while(j<abbr.length() && abbr.charAt(j) >= '0' && abbr.charAt(j) <= '9') {
                        skip = skip*10 + (int)(abbr.charAt(j) - '0');
                        j++;
                    }

                    i += skip;
                } else {
                    if(word.charAt(i) == abbr.charAt(j)) {
                        i++;j++;
                    } else return false;
                }
            }
            return i == word.length() && j == abbr.length();
        }
    }
}
