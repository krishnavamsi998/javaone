package dpGFG;


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Print01Knapsack {

    public List<Integer> printKnapsack(int[] wt, int[] val, int cap) {
        int n = wt.length;
        int[][] dp = new int[n + 1][cap + 1];

        for(int i = 1; i<=n; i++) {
            for(int j = 1; j<=cap; j++) {
                if(wt[i-1] <= j) {
                    dp[i][j] = Math.max(val[i-1] + dp[i-1][j - wt[i-1]], dp[i-1][j]);
                } else {
                    dp[i][j] = dp[i-1][j];
                }
            }
        }

        List<Integer> answer = new ArrayList<>();
        int i = n, j = cap;
        while (i > 0 && j > 0) {
            if (dp[i][j] != dp[i-1][j]) {
                answer.add(i - 1);  // item was included
                j -= wt[i - 1];
            }
            i--;
        }

        //can also use the below logic
//        int maxValue = dp[n][cap];
//        while(maxValue != 0) {
//            while(dp[i][j-1] == maxValue) j--;
//            if(maxValue != dp[i-1][j]) {
//                answer.add(i-1);
//                j -= wt[i-1];
//            }
//            i--;
//        }

        Collections.reverse(answer);
        return answer;
    }
}
