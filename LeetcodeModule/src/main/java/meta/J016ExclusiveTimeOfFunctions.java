package meta;

import java.util.List;
import java.util.Stack;

/*
https://leetcode.com/problems/exclusive-time-of-functions/description/
 */

public class J016ExclusiveTimeOfFunctions {
    public static class Solution1 {
        public int[] exclusiveTime(int n, List<String> logs) {
            Stack<Integer> stack = new Stack<>();
            int[] answer = new int[n];
            int prevTime = 0;
            for(String s : logs) {
                String[] arr = s.split(":");
                int id = Integer.parseInt(arr[0]);
                String type = arr[1];
                int time = Integer.parseInt(arr[2]);

                if(type.equals("start")) {
                    if(!stack.isEmpty()) {
                        answer[stack.peek()] += time - prevTime;
                    }
                    stack.push(id);
                    prevTime = time;

                } else {
                    answer[stack.pop()] += time - prevTime + 1;
                    prevTime = time + 1;
                }
            }

            return answer;
        }
    }
}
