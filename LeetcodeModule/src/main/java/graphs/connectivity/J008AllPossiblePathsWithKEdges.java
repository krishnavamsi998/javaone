package graphs.connectivity;

import java.util.ArrayList;
import java.util.List;

/*
https://www.geeksforgeeks.org/problems/possible-paths3834/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card
*/
public class J008AllPossiblePathsWithKEdges {

    public static class Solution1 {
        public int MinimumWalk(int[][] graph, int u, int v, int k) {
            int n = graph.length;
            int[][] dp = new int[k+1][n];
            dp[0][u] = 1;
            int MOD = (int)1e9 + 7;

            List<List<Integer>> adjList = getAdjList(graph);
            for(int i = 0; i<k; i++) {
                for(int j = 0; j<n; j++) {
                    if(dp[i][j] == 0) {
                        continue;
                    }
                    for(int child : adjList.get(j)) {
                        dp[i + 1][child] = (dp[i+1][child] + dp[i][j])%MOD;

                    }
                }

            }

            return dp[k][v];
        }

        private List<List<Integer>> getAdjList(int[][] graph) {
            int n = graph.length;
            List<List<Integer>> adjList = new ArrayList<>();
            for(int i = 0; i<n; i++) adjList.add(new ArrayList<>());
            for(int i = 0; i<n; i++) {
                for(int j = 0; j<n; j++) {
                    if(graph[i][j] == 1)adjList.get(i).add(j);
                }
            }
            return adjList;
        }
    }

}
