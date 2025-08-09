package DynamicProgramming;

import java.util.ArrayList;
import java.util.Arrays;

public class CoinChange {
//	https://leetcode.com/problems/coin-change/
//	You are given an integer array coins representing coins of different denominations
//	and an integer amount representing a total amount of money.
//
//	Return the fewest number of coins that you need to make up that amount.
//	If that amount of money cannot be made up by any combination of the coins,
//	return -1.
//
//	You may assume that you have an infinite number of each kind of coin.
//	Example 1:
//
//	Input: coins = [1,2,5], amount = 11
//	Output: 3
//	Explanation: 11 = 5 + 5 + 1
	public int coinChange(int[] coins, int amount) {
		int[] dp = new int[amount + 1];
		helper(coins, amount, dp);
		return dp[amount] != Integer.MAX_VALUE ? dp[amount] : -1;
	}

	public int helper(int[] coins, int amount, int[] dp) {
		if (amount == 0)
			return 0;
		if (amount < 0)
			return Integer.MAX_VALUE;
		if (dp[amount] != 0)
			return dp[amount];
		int min = Integer.MAX_VALUE;
		for (int i = 0; i < coins.length; i++) {
			int minCoins = helper(coins, amount - coins[i], dp);
			if (minCoins != Integer.MAX_VALUE)
				min = Math.min(min, minCoins + 1);
		}
		return dp[amount] = min;
	}

//	You are given an integer array coins representing coins of different denominations and 
//	an integer amount representing a total amount of money.
//
//	Return the number of combinations that make up that amount.
//	If that amount of money cannot be made up by any combination of the coins, return 0.
//
//	You may assume that you have an infinite number of each kind of coin.
//
//	The answer is guaranteed to fit into a signed 32-bit integer.

	ArrayList<ArrayList<Integer>> result = new ArrayList<ArrayList<Integer>>();
	int res = 0;

	public int change(int amount, int[] coins) {
		int dp[][] = new int[coins.length][amount + 1];
		System.out.println(helper_1(amount, coins, 0, new ArrayList<Integer>()));
		return helper(amount, coins, 0, dp);
	}

	int helper_1(int amt, int[] coins, int n, ArrayList<Integer> sub) {

		if (n >= coins.length || amt < 0)
			return 0;

		if (amt == 0) {
			sub.forEach(i -> System.out.print(i + ","));
			System.out.println();
			return 1;

		}
		ArrayList<Integer> cpy = new ArrayList<Integer>();
		cpy = (ArrayList<Integer>) sub.clone();
		cpy.add(coins[n]);
		int include = helper_1(amt - coins[n], coins, n, cpy);
		int exclude = helper_1(amt, coins, n + 1, sub);
//		System.out.println(include + exclude);
		return include + exclude;

	}

	int helper(int amt, int[] coins, int n, int dp[][]) {

		if (n >= coins.length)
			return 0;

		if (amt == 0)
			return 1;
		if (amt - coins[n] >= 0)
			return dp[n][amt] = helper(amt - coins[n], coins, n, dp) + helper(amt, coins, n + 1, dp);
		else
			return dp[n][amt] = helper(amt, coins, n + 1, dp);

	}

	// Approach is basically,
	// To find num of ways , you can either chose cur coin or ignore it .
	//You can chose a coin when the remaining > 0
	// You can ignore a coin when remaining >0 as well as remaining<0
	// total ways is cur considered + cur ignored in recursive way
	//Why do you need n in recurse?
	// To avoid dup combinations
	
	public int change2(int amount, int[] coins) {
		int dp[][] = new int[amount + 1][coins.length];
		for (int[] row : dp) {
			Arrays.fill(row, -1);
		}
		return recurse(amount, coins, coins.length - 1, dp);
	}

	public int recurse(int amount, int[] coins, int n, int dp[][]) {

		if (amount == 0)
			return dp[amount][n] = 1;
		if (n < 0)
			return 0;
		if (dp[amount][n] != -1)
			return dp[amount][n];
		int rem = amount - coins[n];
		int include = 0, exclude = 0;
		if (rem >= 0) {
			include = recurse(rem, coins, n, dp);
			exclude = recurse(amount, coins, n - 1, dp);
		} else
			exclude = recurse(amount, coins, n - 1, dp);

		return dp[amount][n] = include + exclude;

	}
}
