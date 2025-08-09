package DynamicProgramming_fang;

import java.util.Arrays;

//https://leetcode.com/problems/min-cost-climbing-stairs/
//For this solution , bottom up is better
//Topdown for large num of cost arr might gv stack overflow
//As we wll be piling up our recursive calls n times
public class MinCostClimbingStairs {
	int[] costForStep;

	public int minCostClimbingStairs(int[] cost) {
		int n = cost.length;
		int[] dp = new int[n];
		Arrays.fill(dp, -1);
		dp[0] = cost[0];
		dp[1] = cost[1];
		topDownDP(cost, dp, n - 1);
		bottomUpDP(cost, dp, n);
		return Math.min(dp[n - 1], dp[n - 2]);
	}

	public int topDownDP(int[] cost, int[] dp, int index) {
		if (index == 0 || index == 1)
			return cost[index];
		if (dp[index] != -1)
			return dp[index];
		dp[index] = cost[index] + Math.min(topDownDP(cost, dp, index - 1), topDownDP(cost, dp, index - 2));
		return dp[index];
	}

	public int bottomUpDP(int[] cost, int[] dp, int n) {
		for (int i = 2; i < n; i++) {
			dp[i] = cost[i] + Math.min(dp[i - 2], dp[i - 1]);
		}
		return Math.min(dp[n - 1], dp[n - 2]);
	}
}
