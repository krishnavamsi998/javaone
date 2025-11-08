package cheatsheets.striver.recursionandbacktracking.java;

import java.util.ArrayList;
import java.util.List;

/*
https://www.geeksforgeeks.org/problems/rat-in-a-maze-problem/1
*/

public class J005RatInMaze {
    public class Solution {
        private int[] iPath = new int[]{1, 0, 0, -1}, jPath = new int[]{0, -1, 1, 0};
        private String path = "DLRU";
        public ArrayList<String> findPath(ArrayList<ArrayList<Integer>> mat) {
            List<String> answer = new ArrayList<>();
            StringBuilder sb = new StringBuilder();
            if(mat.get(0).get(0) == 0)return new ArrayList<>(answer);
            mat.get(0).set(0, 0);
            rec(mat, 0, 0, sb, answer);
            return new ArrayList<>(answer);
        }

        private void rec(ArrayList<ArrayList<Integer>> mat, int i, int j, StringBuilder sb, List<String> answer) {
            if(i == mat.size() - 1 && j == mat.get(0).size() - 1) {
                answer.add(sb.toString());
                return;
            }

            for(int k = 0; k<4; k++) {
                int newI = i + this.iPath[k];
                int newJ = j + this.jPath[k];
                char step = this.path.charAt(k);
                if(newI >= 0 && newI < mat.size() && newJ >=0 && newJ < mat.get(0).size() && mat.get(newI).get(newJ) == 1) {
                    sb.append(step);
                    mat.get(newI).set(newJ, 0);
                    rec(mat, newI, newJ, sb, answer);
                    mat.get(newI).set(newJ, 1);
                    sb.deleteCharAt(sb.length() - 1);
                }
            }
        }
    }

}
