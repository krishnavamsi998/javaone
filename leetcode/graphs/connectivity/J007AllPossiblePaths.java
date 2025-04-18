package graphs.connectivity;

import java.util.ArrayList;

/*
https://www.geeksforgeeks.org/problems/possible-paths-between-2-vertices-1587115620/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card
*/

public class J007AllPossiblePaths {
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
