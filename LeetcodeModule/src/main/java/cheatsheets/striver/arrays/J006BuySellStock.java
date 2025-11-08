package leetcode.cheatsheets.striver.arrays;


/*
https://leetcode.com/problems/best-time-to-buy-and-sell-stock/

1. intial profit/answer = 0; Since the graph can be strictly decresing graph.
2. profit or buy values can be updates in any order.
*/

//minimum subarray size is 1
public class J006BuySellStock {

    public static class Solution1 {
        public int maxProfit(int[] prices) {
            int maxProfit = 0, buy = prices[0];
            for(int i : prices) {
                int profit = i - buy;
                maxProfit = Integer.max(maxProfit, profit);
                buy = Integer.min(buy, i);
            }

            return maxProfit;
        }
    }

    public static class Solution2 {
        public int maxProfit(int[] prices) {
            int currProfit = 0, maxProfit = 0;
            for(int i = 1; i<prices.length; i++) {
                currProfit = Integer.max(0, currProfit + prices[i] - prices[i-1]);
                maxProfit = Integer.max(maxProfit, currProfit);
            }
            return maxProfit;
        }
    }
}

