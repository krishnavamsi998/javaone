package meta.hard;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/*
https://leetcode.com/problems/making-a-large-island/
 */

public class J004MakingLargeIsland {
    public static class Solution1 {
        public int largestIsland(int[][] grid) {
            Map<Integer, Integer> map = new HashMap<>();
            map.put(0, 0);
            int m = grid.length, n = grid[0].length, id = 2;
            int answer = 0;
            for(int i = 0; i<m; i++) {
                for(int j = 0; j<n; j++) {
                    if(grid[i][j] == 1) {
                        int size = rec(grid, i, j, id);
                        answer = Math.max(answer, size);
                        map.put(id, size);
                        id++;
                    }
                }
            }

            for(int i = 0; i<m; i++) {
                for(int j = 0; j<n; j++) {
                    if(grid[i][j] == 0) {

                        int curr = 1;
                        Set<Integer> set = new HashSet<>();
                        if(i-1 >= 0) set.add(grid[i-1][j]);
                        if(i+1 < m)set.add(grid[i + 1][j]);
                        if(j-1 >= 0)set.add(grid[i][j-1]);
                        if(j+1 < n)set.add(grid[i][j+1]);

                        for(int k : set)curr += map.get(k);
                        answer = Math.max(answer, curr);
                    }
                }
            }

            return answer;
        }


        private int rec(int[][] grid, int i, int j, int id) {
            int m = grid.length, n = grid[0].length;
            if(i <0 || i>=m || j<0 || j>=n || grid[i][j] != 1)return 0;

            grid[i][j] = id;
            int size = 1;
            size += rec(grid, i + 1, j, id);
            size += rec(grid, i - 1, j, id);
            size += rec(grid, i, j + 1, id);
            size += rec(grid, i, j - 1, id);

            return size;
        }
    }
}
