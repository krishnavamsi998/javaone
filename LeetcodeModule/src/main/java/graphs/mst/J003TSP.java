package graphs.mst;

import java.util.Arrays;

/*
https://www.geeksforgeeks.org/problems/travelling-salesman-problem2732/1
1. adjMatrix
dp = new int[n][(1<<n)]
2. new mask = mask | (1<<dest)
3. recursion end case mask == ((1<<n) - 1) return cost[pos][0]

 */

public class J003TSP {

    private int rec(int pos, int mask, int[][] cost, int[][] dp) {
        int n = cost.length;
        if(mask == (1 << n) - 1) return cost[pos][0];
        //since the corresponding pos bit in mask is flipped to at the beginning, (1<<n) - 1 mean all the nodes have been
        //visited and we need to go to the source (0).
        if(dp[pos][mask] != -1)return dp[pos][mask];
        int ans = Integer.MAX_VALUE;
        for(int dest = 0; dest < n; dest++) {
            if( (mask & (1 << dest)) == 0) {
                ans = Math.min(ans, cost[pos][dest] + rec(dest, mask | (1 << dest), cost, dp));
                //the dest bit in mask is flipped and then the recursion function is called.
            }
        }
        return dp[pos][mask] = ans;
    }
    public int tsp(int[][] cost) {
        int n = cost.length;
        int[][] dp = new int[n][(1 << n)];
        for(int i =0 ; i<n; i++) Arrays.fill(dp[i], -1);
        return rec(0, 1, cost, dp);
        //when starting at a pos, the corresponding bit in the mask is also flipped to 1.

    }
}
