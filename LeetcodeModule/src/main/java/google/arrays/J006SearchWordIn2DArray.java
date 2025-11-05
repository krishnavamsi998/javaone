package google.arrays;


import java.util.ArrayList;
import java.util.List;

/*
https://www.geeksforgeeks.org/problems/find-the-string-in-grid0111/1
 */
class SearchWordIn2DArray {
    int[] xd = {0, 1, 1, 1, 0, -1, -1, -1};
    int[] yd = {1, 1, 0, -1, -1, -1, 0, 1};


    private boolean search(char[][] grid, int x, int y, String word) {
        for(int i = 0; i<8; i++) {
            int k = 0;
            for(; k<word.length(); k++) {
                if(x >= 0 && x < grid.length && y>=0 && y < grid[0].length && grid[x][y] == word.charAt(k)) {
                    x += xd[i];
                    y += yd[i];
                } else {
                    break;
                }
            }
            if(k == word.length())return true;
        }
        return false;
    }

    public int[][] searchWord(char[][] grid, String word) {
        List<int[]> answer = new ArrayList<>();
        int m = grid.length, n= grid[0].length;
        for(int i = 0; i<m; i++) {
            for(int j = 0; j<n; j++) {
                if(grid[i][j] == word.charAt(0) && search(grid, i, j, word))answer.add(new int[]{i,j});
            }
        }

        int[][] arr = new int[answer.size()][2];
        for(int i = 0; i<arr.length; i++) arr[i] = answer.get(i);
        return arr;
    }
}
