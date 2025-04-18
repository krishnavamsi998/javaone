package google;

public class J001MultiplyTwoStrings {
    public String multiplyStrings(String s1,String s2) {
        boolean flag = (s1.charAt(0) == '-')^(s2.charAt(0) == '-');
        s1 = trimZeros(s1); s2 = trimZeros(s2);
        String answer = multiply(s1, s2);
        return flag? '-' + answer : answer;
    }

    private String trimZeros(String s) {
        int i;
        for(i = 0; i<s.length(); i++) {
            if(s.charAt(i) == '0' || s.charAt(i) == '-')continue;
            break;
        }
        if(i == 0)return s;
        return s.substring(i);
    }

    private String multiply(String s1, String s2) {
        int n1 = s1.length(), n2 = s2.length();
        String answer = "";
        for(int i = n2-1; i>=0; i--) {
            String s = multiply(s1, s2.charAt(i) - '0', n2 - i);
            answer = add(answer, s);
        }
        return answer;
    }

    private String multiply(String s1, int i, int zeros) {
        int n = s1.length();
        StringBuilder sb = new StringBuilder();
        while(zeros-- != 0) {
            sb.append("0");
        }
        int carry = 0;
        for(int k = n-1; k>=0; k--) {
            int j = s1.charAt(k);
            int v = i*j + carry;
            carry = v/10;
            sb.append(Integer.toString(v%10));
        }
        sb.append(carry);
        return sb.toString();
    }

    private String add(String s1, String s2) {
        if(s1.length() < s2.length()) return add(s2, s1);
        StringBuilder sb = new StringBuilder();

        int carry = 0;
        for(int i = 0; i<s2.length(); i++) {
            int val = (s1.charAt(i) - '0') + (s2.charAt(i) - '0') + carry;
            carry = val/10;
            sb.append(val%10);
        }
        for(int i = s2.length(); i<s1.length(); i++) {
            int val = s2.charAt(i) - '0' + carry;
            carry = val/10;
            sb.append(val%10);
        }
        sb.append('0' + carry);
        return sb.toString();
    }
}
