package graphs.connectivity;

import java.util.ArrayList;

/*
https://www.geeksforgeeks.org/problems/possible-paths-between-2-vertices-1587115620/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card
*/

public class J007AllPossiblePaths {

    public static class Solution1 {
        public int countPaths(int V, ArrayList<ArrayList<Integer>> adj, int source,
                              int destination) {
            boolean[] visited = new boolean[V];
            return dfs(adj, source, visited, destination);

        }

        private int dfs(ArrayList<ArrayList<Integer>> adjList, int node, boolean[] visited, int destination) {
            if(node == destination)return 1;
            visited[node] = true;
            int count = 0;
            for(int child : adjList.get(node)) {
                if(visited[child])continue;
                count += dfs(adjList, child, visited, destination);
            }

            visited[node] = false;
            return count;
        }
    }

    public static class Solution2 {
        public int countPaths(int n, ArrayList<ArrayList<Integer>> adj, int source,
                              int destination) {

            int[][] dp = new int[n][n];
            dp[0][source] = 1;
            for(int i = 0; i<n-1; i++) {
                for(int j = 0; j<n; j++) {
                    if(dp[i][j] == 0)continue;
                    for(int child : adj.get(j)) {
                        dp[i + 1][child] += dp[i][j];
                    }
                }
            }
            int count = 0;
            for(int i =0 ; i<n; i++) {
                count += dp[i][destination];
            }
            return count;
        }

    }
}
