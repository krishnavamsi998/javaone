package graphs.problems;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/*
https://leetcode.com/problems/strange-printer-ii/
 */
public class J001PaintGrid {
    public boolean isPrintable(int[][] targetGrid) {
        Map<Integer, int[]> map = new HashMap<>();
        int m = targetGrid.length, n = targetGrid[0].length;

        for(int i = 0; i<m; i++) {
            for(int j = 0; j<n; j++) {
                int colour = targetGrid[i][j];
                map.putIfAbsent(colour, new int[]{m, n, -1, -1});
                int[] cor = map.get(colour);
                cor[0] = Math.min(cor[0], i);
                cor[1] = Math.min(cor[1], j);
                cor[2] = Math.max(cor[2], i);
                cor[3] = Math.max(cor[3], j);
            }
        }

        Set<Integer> set = new HashSet<>(map.keySet());
        while(!set.isEmpty()) {
            Set<Integer> next = new HashSet<>();
            for(int colour : set) {
                if(!erase(targetGrid, colour, map.get(colour))) {
                    next.add(colour);
                }
            }
            if(set.size() == next.size())return false;
            set = next;
        }

        return true;

    }

    private boolean erase(int[][] mat, int colour, int[] cor) {
        for(int i = cor[0]; i<= cor[2]; i++) {
            for(int j = cor[1]; j<=cor[3]; j++) {
                if(mat[i][j] > 0 && mat[i][j] != colour) {
                    return false;
                }
            }
        }

        for(int i = cor[0]; i<= cor[2]; i++) {
            for(int j = cor[1]; j<=cor[3]; j++) {
                mat[i][j] = 0;
            }
        }

        return true;
    }
}
