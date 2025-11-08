package cheatsheets.striver.recursionandbacktracking.java;

import java.util.ArrayList;
import java.util.List;


/*
https://leetcode.com/problems/n-queens/description/
*/

public class J002NQueens {
    public class Solution {
        public List<List<String>> solveNQueens(int n) {
            List<List<String>> answer = new ArrayList<>();
            List<StringBuilder> board = new ArrayList<>();
            for(int i = 0; i<n; i++) {
                board.add(new StringBuilder(".".repeat(n)));
            }

            boolean[] rowVisited = new boolean[n], leftDiagonal = new boolean[2*n - 1], rightDiagonal = new boolean[2*n - 1];
            solve(0, board, rowVisited, leftDiagonal, rightDiagonal, answer);
            return answer;
        }

        private void solve(int col, List<StringBuilder> board, boolean[] rowVisited, boolean[] leftDiagonal, boolean[] rightDiagonal, List<List<String>> answer) {
            int n = board.size();
            if(col == n) {
                List<String> temp = new ArrayList<>();
                for(int i = 0; i<n; i ++) {
                    temp.add(board.get(i).toString());
                }
                answer.add(temp);
                return;
            }
            for(int row = 0; row<n; row++) {
                if(!rowVisited[row] && !leftDiagonal[row + col] && !rightDiagonal[n - 1 - row + col]) {
                    rowVisited[row] = true;
                    leftDiagonal[row + col] = true;
                    rightDiagonal[n - 1 - row + col] = true;
                    board.get(row).setCharAt(col, 'Q');
                    solve(col + 1, board, rowVisited, leftDiagonal, rightDiagonal, answer);
                    board.get(row).setCharAt(col, '.');
                    rightDiagonal[n - 1 - row + col] = false;
                    leftDiagonal[row + col] = false;
                    rowVisited[row] = false;
                }
            }
        }
    }

}