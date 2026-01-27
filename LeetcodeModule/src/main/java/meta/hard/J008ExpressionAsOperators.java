package meta.hard;

import java.util.ArrayList;
import java.util.List;

/*
https://leetcode.com/problems/expression-add-operators/
 */

public class J008ExpressionAsOperators {
    public static class Solution1 {
        private int target;
        private List<String> answer;
        public List<String> addOperators(String num, int target) {
            this.target = target;
            this.answer = new ArrayList<>();
            StringBuilder sb = new StringBuilder();
            rec(num, 0, 0, 0, sb);
            return answer;
        }

        public void rec(String num, int index, long value, long prev, StringBuilder sb) {
            if(index == num.length()) {
                if(value == target) {
                    answer.add(sb.toString());
                }
                return;
            }

            long curr = 0;
            int initialLength = sb.length();

            for(int i = index; i<num.length(); i++) {
                char c = num.charAt(i);
                if(i > index && num.charAt(index) == '0')break;

                curr = curr*10 + c - '0';

                if(index == 0) {
                    sb.append(Long.toString(curr));
                    rec(num, i + 1, curr, curr, sb);
                    sb.setLength(initialLength);
                } else {

                    String stringForm = Long.toString(curr);

                    sb.append("+").append(stringForm);
                    rec(num, i + 1, value + curr, curr, sb);
                    sb.setLength(initialLength);

                    sb.append("-").append(stringForm);
                    rec(num, i + 1, value - curr, -curr, sb);
                    sb.setLength(initialLength);

                    sb.append("*").append(stringForm);
                    rec(num, i + 1, value - prev + prev*curr, prev*curr, sb);
                    sb.setLength(initialLength);
                }
            }
        }
    }
}
