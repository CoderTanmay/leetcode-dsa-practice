package DynamicProgramming_fang;

public class CoinChange {
	int[] dp;
	// 15th march
//	public int coinChange(int[] coins, int amount) {
//		HashMap<Integer, Integer> dp = new HashMap<>();
//		if (amount == 0)
//			return 0;
//		int minCoins = recurseTopDown(coins, amount, dp);
//		return minCoins == Integer.MAX_VALUE ? -1 : minCoins;
//	}
//
//	public int recurseTopDown(int[] coins, int amount, HashMap<Integer, Integer> dp) {
//
//		if (dp.containsKey(amount))
//			return dp.get(amount);
//		if (amount < 0) {
//			dp.put(amount, Integer.MAX_VALUE);
//			return dp.get(amount);
//		}
//		if (amount == 0) {
//			dp.put(amount, 0);
//			return dp.get(amount);
//		}
//
//		int minCoins = Integer.MAX_VALUE;
//		for (int i = 0; i < coins.length; i++) {
//			int result = recurseTopDown(coins, amount - coins[i], dp);
//			minCoins = Math.min(result == Integer.MAX_VALUE ? result : result + 1, minCoins);
//			dp.put(amount, minCoins);
//		}
//
//		return dp.get(amount);
//	}

	public int coinChange(int[] coins, int amount) {
		int result = coinChangeBF(coins, amount, 0);
		if (result == Integer.MAX_VALUE)
			result = -1;
		System.out.println(result);
		return result;
	}

	public int coinChangeDpTopDown(int[] coins, int amount) {
		this.dp = new int[amount + 1];
		recurseForTopDown(coins, amount);
		int result = dp[amount];
		if (result == Integer.MAX_VALUE)
			result = -1;
		System.out.println(result);
		return result;
	}

	public int recurseForTopDown(int[] coins, int amount) {
		if (amount == 0)
			return 0;
		if (amount < 0)
			return Integer.MAX_VALUE;
		if (dp[amount] != 0)
			return dp[amount];

		int minCount = Integer.MAX_VALUE;
		for (int i = 0; i < coins.length; i++) {
			int balance = amount - coins[i];
			int ans = recurseForTopDown(coins, balance);
			if (ans != Integer.MAX_VALUE)
				minCount = Math.min(minCount, ans + 1);
		}
		dp[amount] = minCount;
		return dp[amount];

	}

	public int coinChangeDpBottomUp(int[] coins, int amount) {
		this.dp = new int[amount + 1];
		for (int i = 0; i <= amount; i++) {
			recurseForBottomUp(coins, i);
		}
		int result = dp[amount];
		if (result == Integer.MAX_VALUE)
			result = -1;
		System.out.println(result);
		return result;
	}

	public int recurseForBottomUp(int[] coins, int amount) {

		if (amount < 0)
			return Integer.MAX_VALUE;
		if (dp[amount] != 0) {
			return dp[amount];
		}
		if (amount == 0)
			return 0;
		int minCount = Integer.MAX_VALUE;
		for (int i = 0; i < coins.length; i++) {
			int balance = amount - coins[i];
			int ans = recurseForBottomUp(coins, balance);
			if (ans != Integer.MAX_VALUE)
				minCount = Math.min(minCount, ans + 1);
		}
		dp[amount] = minCount;
		return dp[amount];
	}

	public int coinChangeBF(int[] coins, int amount, int count) {
		if (amount == 0)
			return count;
		int minCount = Integer.MAX_VALUE;
		for (int i = 0; i < coins.length; i++) {
			int balance = amount - coins[i];
			if (balance >= 0 && balance <= amount) {
				minCount = Math.min(minCount, coinChangeBF(coins, balance, count + 1));
			}
		}
		return minCount;
	}

}