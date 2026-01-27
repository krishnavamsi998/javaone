package dpGFG;


import java.util.Arrays;

/*
https://www.geeksforgeeks.org/problems/ncr1019/1

1. (1 + x)^n = nC0(1^n)(x^0) + nC1(1^n-1)(x^1)...... nCn(x^n)
2. in nCr, r range should be 0 <= r <= n

 */
class BinomialCoefficient1 {
    public int nCr(int n, int r) {
        if(r > n)return 0;
        int[][] dp = new int[n + 1][r + 1];
        for(int i = 0; i<=n; i++) Arrays.fill(dp[i], -1);
        return rec(n, r, dp);

    }

    private int rec(int n, int r, int[][] dp) {
        if(r == 0 || r == n)return 1;
        if(dp[n][r] != -1)return dp[n][r];
        return dp[n][r] = rec(n - 1, r - 1, dp) + rec(n - 1, r, dp);
    }
}

class BinomialCoefficient2 {
    public int nCr(int n, int r) {
        if(r > n)return 0;
        int[][] dp = new int[n + 1][r + 1];

        for(int i = 0; i<=n; i++) {
            for(int j = 0; j<=Math.min(i, r); j++) {
                if(j == 0 || j == i)dp[i][j] = 1;
                else dp[i][j] = dp[i-1][j] + dp[i-1][j-1];
            }
        }

        return dp[n][r];

    }
}


class BinomialCoefficient3 {
    public int nCr(int n, int r) {
        if(r > n)return 0;
        int[] dp = new int[r + 1];
        dp[0] = 1;

        for(int i = 1; i<=n; i++) {
            for(int j = Math.min(i, r); j>=0; j--) {
                if(j == 0 || j == i)dp[j] = 1;
                else dp[j] = dp[j-1] + dp[j];
            }
        }

        return dp[r];

    }
}
