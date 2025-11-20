package meta;

import java.util.Stack;

/*
https://leetcode.com/problems/asteroid-collision/
 */
public class J159AsteroidCollision {
    public static class Solution1 {
        public int[] asteroidCollision(int[] asteroids) {
            Stack<Integer> stack = new Stack<>();
            for(int i : asteroids) {
                if(i < 0) {
                    while(!stack.isEmpty() && stack.peek() > 0) {
                        if(stack.peek() < -i)stack.pop();
                        else break;
                    }
                    if(!stack.isEmpty() && (stack.peek() < 0)) stack.push(i);
                    else if(!stack.isEmpty() && (stack.peek() == -i))stack.pop();
                    else if(stack.isEmpty())stack.push(i);
                }
                else stack.push(i);

            }
            int[] arr = new int[stack.size()];
            for(int i = 0; i<stack.size(); i++) arr[i] = stack.get(i);
            return arr;
        }
    }
}
