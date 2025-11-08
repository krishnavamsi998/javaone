package cheatsheets.striver.recursionandbacktracking.java;

import java.util.List;
import java.util.ArrayList;

/*
https://leetcode.com/problems/sudoku-solver/description/
*/

public class J003SudokuSolver {
    public class Solution {
        public void solveSudoku(char[][] board) {
            solve(board);
        }

        private boolean solve(char[][] board) {
            for(int i = 0; i<board.length; i++) {
                for(int j = 0; j<board[0].length; j++) {
                    if(board[i][j] != '.')continue;
                    for(int k = 1; k<=9; k++) {
                        if(isValid(board, i, j, (char)('0' + k))) {
                            board[i][j] = (char)('0' + k);
                            if(solve(board))return true;
                            board[i][j] = '.';
                        }

                    }
                    return false;
                }
            }
            return true;
        }

        private boolean isValid(char[][] board, int i, int j, char val) {
            for(int k = 0; k<9; k++) {
                if(board[i][k] == val)return false;
                if(board[k][j] == val)return false;
                if(board[3*(i/3) + k/3][3*(j/3) + k%3] == val) return false;
            }
            return true;
        }
    }
}