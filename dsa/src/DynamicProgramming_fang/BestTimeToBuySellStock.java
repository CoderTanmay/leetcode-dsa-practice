package DynamicProgramming_fang;

//https://leetcode.com/problems/best-time-to-buy-and-sell-stock/
public class BestTimeToBuySellStock {

	public int maxProfit(int[] prices) {
		int profit = 0;
		int len = prices.length;
		int buy = prices[0];
		for (int i = 1; i < len; i++) {
			buy = Math.min(prices[i], buy);
			profit = Math.max(profit, prices[i] - buy);
		}
		return profit;
	}
}
