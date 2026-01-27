package AmazingQuestions;

import java.util.Stack;

/*
https://leetcode.com/problems/basic-calculator/
 */

public class J003BasicCalculatorOne {
    public static class Solution1 {
        public int calculate(String s) {
            Stack<Integer> stack = new Stack<>();
            int sign = 1;
            int num = 0;
            int result = 0;
            for(int i = 0; i<s.length(); i++) {
                char c = s.charAt(i);
                if(Character.isDigit(c)) {
                    num = num*10 + (c - '0');
                }
                else if(c == '+') {
                    result += sign*num;
                    num = 0;
                    sign = 1;
                }
                else if(c == '-') {
                    result += sign *num;
                    num = 0;
                    sign = -1;
                }
                else if(c == '(') {
                    stack.push(result);
                    stack.push(sign);
                    num = 0;
                    result = 0;
                    sign = 1;
                }
                else if(c == ')') {
                    result += sign*num;
                    result *= stack.pop();
                    result += stack.pop();
                    num = 0;
                    sign = 1;
                }
            }

            return result + sign*num;
        }
    }
}
