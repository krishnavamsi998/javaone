package strings;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import java.util.Stack;

public class J001MinimumRemoveToMakeValidParentheses {
    public static class Solution1 {
        public String minRemoveToMakeValid(String s) {
            Stack<int[]> stack = new Stack<>();
            for(int i = 0; i<s.length(); i++) {
                char c = s.charAt(i);
                if(c == '('){
                    stack.push(new int[]{0, i});
                }
                else if(c == ')') {
                    if(!stack.isEmpty() && stack.peek()[0] == 0){
                        stack.pop();
                    } else {
                        stack.push(new int[]{1, i});
                    }
                }
            }

            StringBuilder sb = new StringBuilder();
            reverseStack(stack);
            for(int i = 0; i<s.length(); i++) {
                if(!stack.isEmpty() && i == stack.peek()[1]){
                    stack.pop();
                    continue;
                } else {
                    sb.append(s.charAt(i));
                }
            }

            return sb.toString();
        }

        private void reverseStack(Stack<int[]> stack) {
            Deque<int[]> temp = new ArrayDeque<>();
            while(!stack.isEmpty())temp.addLast(stack.pop());
            while(!temp.isEmpty())stack.push(temp.pollFirst());
        }
    }
}
