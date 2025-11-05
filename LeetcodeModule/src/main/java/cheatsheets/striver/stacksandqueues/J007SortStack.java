package cheatsheets.striver.stacksandqueues;

import java.util.Stack;

/*
https://www.naukri.com/code360/problems/sort-a-stack_985275?topList=striver-sde-sheet-problems&leftPanelTabValue=PROBLEM
 */
public class J007SortStack {
    public static class Solution1 {

        public static void sortStack(Stack<Integer> stack) {
            Stack<Integer> temp = new Stack<>();
            while(!stack.isEmpty()) {
                if(temp.isEmpty() || temp.peek() >= stack.peek()) temp.push(stack.pop());
                else {
                    int k = stack.pop();
                    while(!temp.isEmpty() && temp.peek() < k) stack.push(temp.pop());
                    temp.push(k);
                }
            }

            while(!temp.isEmpty())stack.push(temp.pop());
        }
    }

    public static class Solution2 {
        public static void sortStack(Stack<Integer> stack) {
            Stack<Integer> temp = new Stack<>();
            while(!stack.isEmpty()) {
                rec(temp, stack.pop());
            }
            while(!temp.isEmpty()) {
                stack.push(temp.pop());
            }
        }

        private static void rec(Stack<Integer> temp, int k) {
            if(temp.isEmpty() || temp.peek() >= k)temp.push(k);
            else {
                int r = temp.pop();
                rec(temp, k);
                temp.push(r);
            }
        }
    }
}
