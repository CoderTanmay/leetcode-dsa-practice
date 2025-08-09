package DynamicProgramming_fang;

import java.util.Arrays;

public class CoinChange2 {
//    1. Given an integer array of coins[ ] of size N representing different types of currency
//    and an integer sum, The task is to find the number of ways to make sum by using 
//    different combinations from coins[].  
//Note: Assume that you have an infinite supply of each type of coin.
//
//Input: sum = 4, coins[] = {1,2,3}, 
//Output: 4
//Explanation: there are four solutions: {1, 1, 1, 1}, {1, 1, 2}, {2, 2}, {1, 3}
	public int change(int amount, int[] coins) {
		if (amount == 0)
			return 1;
		int[][] dp = new int[amount + 1][coins.length];
		for (int[] i : dp) {
			Arrays.fill(i, -1);
		}
		return recurTopDown(amount, coins.length - 1, coins, dp);
	}

	int recurTopDown(int amount, int index, int[] coins, int[][] dp) {
		if (amount == 0) {
			return dp[amount][index] = 1;
		}
		if (index < 0 || amount < 0) {
			return 0;
		}
		if (dp[amount][index] != -1)
			return dp[amount][index];
		int include = recurTopDown(amount - coins[index], index, coins, dp);
		int exclude = recurTopDown(amount, index - 1, coins, dp);

		return dp[amount][index] = include + exclude;

	}
}
