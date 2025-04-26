package google.googleSDESheet;

import java.util.ArrayDeque;

/*
https://leetcode.com/problems/remove-k-digits/
 */
public class J010RemoveKDigits {
    public String removeKdigits(String num, int k) {
        ArrayDeque<Character> q = new ArrayDeque<>();
        for(char c : num.toCharArray()) {
            while(!q.isEmpty() && k > 0 && q.peekLast() > c) {
                k--;
                q.removeLast();
            }
            q.addLast(c);
        }

        while(k > 0) {
            q.removeLast();
            k--;
        }

        StringBuilder sb = new StringBuilder();
        while(!q.isEmpty() && q.peekFirst() == '0')q.poll();
        while(!q.isEmpty()) {
            sb.append(q.poll());
        }
        return sb.isEmpty()? "0" : sb.toString();
    }
}
