package AmazingQuestions;

import java.util.Stack;

/*
https://leetcode.ca/all/772.html
 */

public class J005BasicCalculatorThree {
    public static class Solution1 {
        public int calculate(String s) {
            return helper(s.toCharArray(), new int[]{0});
        }

        private int helper(char[] arr, int[] idx) {
            Stack<Integer> stack = new Stack<>();
            int num = 0;
            char op = '+';

            while (idx[0] < arr.length) {
                char c = arr[idx[0]];

                if (Character.isDigit(c)) {
                    num = num * 10 + (c - '0');
                }

                if (c == '(') {
                    idx[0]++;  // skip '('
                    num = helper(arr, idx); // solve subexpression
                }

                // If operator OR ')' OR end of string
                if ((!Character.isDigit(c) && c != ' ') || idx[0] == arr.length - 1) {
                    switch (op) {
                        case '+': stack.push(num); break;
                        case '-': stack.push(-num); break;
                        case '*': stack.push(stack.pop() * num); break;
                        case '/': stack.push(stack.pop() / num); break;
                    }
                    num = 0;
                    op = c;

                    if (c == ')') {
                        break;
                    }
                }

                idx[0]++;
            }

            int sum = 0;
            while (!stack.isEmpty()) sum += stack.pop();
            return sum;
        }
    }
}