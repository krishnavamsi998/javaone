package dpGFG;


import java.util.Arrays;

/*
https://www.geeksforgeeks.org/tile-stacking-problem/

Given integers n (the height of the tower), m (the maximum size of tiles available), and k (the maximum number of times each tile size can be used),
the task is to calculate the number of distinct stable towers of height n that can be built.

Note:

A stable tower consists of exactly n tiles, each stacked such that no larger tile is placed on a smaller one.
Two towers are considered different if, at any height h (where 1<=h<=n), they have tiles of different sizes.

Input: n = 3, m = 3, k = 1.
Output: 1
Explanation: Possible sequence: [1, 2, 3].

Input: n = 3, m = 3, k = 2.
Output: 7
Explanation: Possible sequences: [1, 1, 2], [1, 1, 3], [1, 2, 2], [1, 2, 3], [1, 3, 3], [2, 2, 3], [2, 3, 3].
 */

//Time complexity:
class TileStacking {
    public int numberOfTowers(int n, int m, int k) {
        if(m*k < n)return 0;
        return rec(n, m, k);
    }

    private int rec(int n, int m, int k) {
        if(m == 0)return n == 0? 1 : 0;
        if(n == 0)return 1;

        int answer = 0;
        for(int i = 0; i<= k; i++) {
            answer += rec(n - i, m - 1, k);
        }

        return answer;
    }

}

//Time complexity: n*m*k
//Space complexity: n*m
class TileStacking2_DP {
    public int numberOfTowers(int n, int m, int k) {
        if(m*k < n)return 0;
        int[][] dp = new int[n + 1][m + 1];
        for(int i = 0; i<=n; i++) Arrays.fill(dp[i], -1);
        return rec(n, m, k, dp);
    }

    private int rec(int n, int m, int k, int[][] dp) {
        if(m == 0)return n == 0? 1 : 0;
        if(n == 0)return 1;
        if(dp[n][m] != -1)return dp[n][m];

        int answer = 0;
        for(int i = 0; i<= k; i++) {
            answer += rec(n - i, m - 1, k, dp);
        }

        return dp[n][m] = answer;
    }
}

// Time complexity: n*m
// Space complexity: n*m
class TileStacking3_TopDown {
    public int numberOfTowers(int n, int m, int k) {
        if(m*k < n)return 0;
        int[][] dp = new int[n + 1][m + 1];
        for(int i = 0; i<=n; i++)dp[i][0] = 1;

        for(int i = 1; i<=n; i++) {
            for(int j = 1; j<=m; j++) {
                int val = dp[i-1][j];
                if(i-1-k >=0) val -= dp[i-1-k][j-1];
                val += dp[i][j-1];
                dp[i][j] = val;
            }
        }
        return dp[n][m];
    }

}
