package google.strings;

class LPS {
    int longestPrefixSuffix(String s) {
        int n = s.length();
        int[] lps = new int[n];
        int len = 0, i = 1;
        while(i < n) {
            if(s.charAt(i) == s.charAt(len)) {
                lps[i++] = ++len;
            } else {
                if(len != 0) {
                    len = lps[len-1];
                } else {
                    i++;
                }
            }
        }
        return lps[n-1];
    }
}
