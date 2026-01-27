package google.strings;

/*
https://www.geeksforgeeks.org/problems/multiply-two-strings/1
 */

public class J001MultiplyStrings {
    public String multiplyStrings(String s1,String s2) {
        boolean isNegative = false;
        if(s1.charAt(0) == '-') {
            isNegative = !isNegative;
            s1 = s1.substring(1);
        }
        if(s2.charAt(0) == '-') {
            isNegative = !isNegative;
            s2 = s2.substring(1);
        }
        s1 = removeLeadingZeros(s1);
        s2 = removeLeadingZeros(s2);
        if(s1.equals("0") || s2.equals("0"))return "0";
        int l1 = s1.length(), l2 = s2.length();
        int[] arr = new int[l1 + l2];
        for(int i = l1 - 1; i>=0; i--) {
            for(int j = l2-1; j>=0; j--) {
                int d1 = s1.charAt(i) - '0', d2 = s2.charAt(j) - '0';
                int prod = d1*d2;

                int pos = i + j + 1;
                int val = prod + arr[pos];
                arr[pos] = val%10;

                int posCarry = i + j;
                arr[posCarry] += val/10;
            }
        }

        StringBuilder sb = new StringBuilder();
        for(int i = 0; i<l1 + l2; i++) {
            if(sb.length() != 0 || arr[i] != 0)sb.append(arr[i]);
        }
        if(isNegative) return '-' + sb.toString();
        return sb.toString();
    }

    private String removeLeadingZeros(String s) {
        int i = 0;
        while(i < s.length() - 1 && s.charAt(i) == '0')i++;
        return s.substring(i);
    }
}
