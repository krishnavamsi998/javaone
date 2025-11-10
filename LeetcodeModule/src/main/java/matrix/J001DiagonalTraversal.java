package matrix;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/*
https://leetcode.com/problems/diagonal-traverse/description/
 */

public class J001DiagonalTraversal {
    public static class Solution1 {
        public int[] findDiagonalOrder(int[][] mat) {
            Map<Integer, List<Integer>> map = new HashMap<>();

            int maxKey = -1;
            for(int i = 0; i<mat.length; i++) {
                for(int j = 0; j<mat[0].length; j++) {
                    int key = i + j;
                    map.computeIfAbsent(key, a -> new ArrayList<>());
                    if(key%2 == 0)map.get(key).addFirst(mat[i][j]);
                    else map.get(key).add(mat[i][j]);

                    maxKey = Math.max(maxKey, key);
                }
            }

            int m = mat.length, n = mat[0].length;
            int[] arr = new int[m*n];
            int index = 0;
            for(int i = 0; i<=maxKey; i++) {
                for(int j : map.get(i)) {
                    arr[index++] = j;
                }
            }

            return arr;
        }
    }
}
