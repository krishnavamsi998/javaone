package dp;

import java.util.PriorityQueue;

/*
https://leetcode.com/problems/best-time-to-buy-and-sell-stock/
 */
public class J034BuySellStockOne {

    public static class Solution1 {
        public int maxProfit(int[] prices) {
            int profit = 0;
            int buy = prices[0];
            for(int i = 1; i<prices.length; i++) {
                profit = Math.max(profit, prices[i] - buy);
                buy = Math.min(buy, prices[i]);
            }
            PriorityQueue<Integer> pq = new PriorityQueue<>();
            for(int i : pq)System.out.print(i + ", ");
            return profit;
        }
    }

    public static class Solution2 {
        public int maxProfit(int[] prices) {
            int n = prices.length;
            int[] diff = new int[n-1];
            for(int i = 1; i<n; i++) {
                diff[i-1] = prices[i] - prices[i-1];
            }

            if(n == 1)return 0;
            int maxi = Math.max(0, diff[n-2]);
            for(int i = n-3; i>=0; i--) {
                diff[i] = Math.max(diff[i] + diff[i + 1], diff[i]);
                maxi = Math.max(maxi, diff[i]);
            }
            return maxi;
        }
    }

    public static class Solution3 {
        public int maxProfit(int[] prices) {
            int n = prices.length;
            int[] diff = new int[n-1];
            for(int i = 1; i<n; i++) {
                diff[i-1] = prices[i] - prices[i-1];
            }

            if(n == 1)return 0;
            int maxi = Math.max(0, diff[n-2]);
            for(int i = n-3; i>=0; i--) {
                if(diff[i + 1] > 0) {
                    diff[i] += diff[i + 1];
                }
                maxi = Math.max(maxi, diff[i]);
            }
            return maxi;
        }
    }
}
