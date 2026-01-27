package meta.hard;

import java.util.*;

/*
https://leetcode.com/problems/remove-invalid-parentheses/

Question:
Given a string s that contains parentheses and letters, remove the minimum number of invalid parentheses to make the input string valid.
Return a list of unique strings that are valid with the minimum number of removals. You may return the answer in any order.

Note: Pay attention to the queue
 */

public class J020RemoveInvalidParentheses {
    public static class Solution1 {
        public List<String> removeInvalidParentheses(String s) {

            Queue<String> q = new ArrayDeque<>();
            q.add(s);
            Set<String> set = new HashSet<>();
            boolean flag = false;

            List<String> answer = new ArrayList<>();
            while(!q.isEmpty()) {
                String curr = q.poll();

                if(isValid(curr)) {
                    answer.add(curr);
                    flag = true;
                }
                if(flag)continue;

                for(int i = 0; i<curr.length(); i++) {
                    if(curr.charAt(i) == ')' || curr.charAt(i) == '(') {
                        String next = curr.substring(0, i) + curr.substring(i + 1);

                        if(!set.contains(next)) {
                            set.add(next);
                            q.add(next);
                        }
                    }
                }
            }


            return answer;
        }

        private boolean isValid(String s) {
            int count = 0;
            for(char c : s.toCharArray()) {
                if(c == '(')count++;
                else if(c == ')')count--;
                if(count < 0)return false;
            }
            return count == 0;
        }
    }
}
