package DynamicProgramming_fang;

import java.util.Arrays;

public class Knapsack {
////	You are given weights and values of N items, put these items in a knapsack of capacity W to
//	get the maximum total value in the knapsack. Note that we have only one quantity of each item.
////	In other words, given two integer arrays val[0..N-1] and wt[0..N-1] which represent values 
//	and weights associated with N items respectively. Also given an integer W which represents
//	knapsack capacity, find out the maximum value subset of val[] such that sum of the weights of 
//	this subset is smaller than or equal to W.
////	You cannot break an item, either pick the complete item or dont pick it (0-1 property).

	static int knapSack(int W, int wt[], int val[], int n) {
		int dp[][] = new int[W + 1][n];
		for (int[] row : dp)
			Arrays.fill(row, -1);
		return recTopDown(W, wt, val, n, n - 1, dp);
		// your code here
	}

	static int recTopDown(int W, int wt[], int val[], int n, int index, int dp[][]) {
		if (index < 0)
			return 0;
		if (W == 0)
			return dp[W][index] = 0;
		if (dp[W][index] != -1)
			return dp[W][index];

		int curVal = val[index];
		int curWeight = wt[index];

		if (W - curWeight >= 0) {
			// include
			int include = curVal + recTopDown(W - curWeight, wt, val, n, index - 1, dp);
			int exclude = 0 + recTopDown(W, wt, val, n, index - 1, dp);
			return dp[W][index] = Math.max(include, exclude);
		} else {
			return dp[W][index] = 0 + recTopDown(W, wt, val, n, index - 1, dp);
		}
	}
}
