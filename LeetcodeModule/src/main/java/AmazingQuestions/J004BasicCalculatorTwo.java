package AmazingQuestions;

/*
https://leetcode.com/problems/basic-calculator-ii/
 */

import java.util.Stack;

public class J004BasicCalculatorTwo {
    public static class Solution1 {
        public int calculate(String s) {
            int lastTerm = 0, currentTerm = 0, result = 0;
            char op = '+';
            s = s.trim();
            int n = s.length();
            for(int i = 0; i<n; i++) {
                char c = s.charAt(i);
                if(Character.isDigit(c)) {
                    currentTerm = currentTerm*10 + (c - '0');
                }
                else if(c == ' ')continue;

                if(i == n-1 || !Character.isDigit(c)) {
                    switch(op) {
                        case '+':
                            result += lastTerm;
                            lastTerm = currentTerm;
                            break;
                        case '-':
                            result += lastTerm;
                            lastTerm = -currentTerm;
                            break;
                        case '*':
                            lastTerm *= currentTerm;
                            break;
                        case '/':
                            lastTerm /= currentTerm;
                            break;
                    }

                    op = c;
                    currentTerm = 0;
                }
            }

            return result + lastTerm;
        }
    }

    public static class Solution2 {
        public int calculate(String s) {
            Stack<Integer> stack = new Stack<>();
            int num = 0;
            char op = '+';
            s = s.trim();
            for(int i = 0; i<s.length(); i++) {
                char c = s.charAt(i);
                if(Character.isDigit(c)) {
                    num = num*10 + (c - '0');
                }
                else if(c == ' ')continue;

                if(!Character.isDigit(c) || i == s.length() - 1) {
                    switch(op) {
                        case '+':
                            stack.push(num);
                            break;
                        case '-':
                            stack.push(-num);
                            break;
                        case '*':
                            stack.push(stack.pop()*num);
                            break;
                        case '/':
                            stack.push(stack.pop()/num);
                            break;
                    }
                    op = c;
                    num = 0;
                }
            }

            int result = 0;
            while(!stack.isEmpty())result += stack.pop();
            return result;
        }
    }
}