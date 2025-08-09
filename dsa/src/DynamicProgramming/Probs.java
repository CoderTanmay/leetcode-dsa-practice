package DynamicProgramming;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Probs {
//    1. Given an integer array of coins[ ] of size N representing different types
//    of currency and an integer sum, The task is to find the number of ways to make sum
//    by using different combinations from coins[].  
//Note: Assume that you have an infinite supply of each type of coin.
//
//Input: sum = 4, coins[] = {1,2,3}, 
//Output: 4
//Explanation: there are four solutions: {1, 1, 1, 1}, {1, 1, 2}, {2, 2}, {1, 3}

	int[][] dp;

	public int change(int amount, int[] coins) {
		dp = new int[coins.length + 1][amount + 1];
		for (int[] i : dp)
			Arrays.fill(i, -1);
		return dfs(coins, amount, 0, dp);
	}

	private int dfs(int[] coins, int amount, int index, int[][] dp) {
		if (amount == 0) {
			return dp[index][amount] = 1;
		}

		if (index == coins.length || amount < 0) {
			return 0;
		}

		if (dp[index][amount] != -1)
			return dp[index][amount];

		// include current coin
		int include = dfs(coins, amount - coins[index], index, dp);

		// exclude current coin
		int exclude = dfs(coins, amount, index + 1, dp);

		return dp[index][amount] = include + exclude;

	}

//    2. A child is running up a staircase with n steps and can hop either 1 step, 2 steps,
//	or 3 steps at a time. Implement a method to count how many possible ways the child 
//	can run up the stairs.
//Input : 3
//Output : 4
//Explanation:
//Below are the four ways
// 1 step + 1 step + 1 step
// 1 step + 2 step
// 2 step + 1 step
// 3 step
	public int climbStairs(int n) {
		int dp[] = new int[n + 1];
		Arrays.fill(dp, -1);
		return helper(n, dp);
	}

	int helper(int n, int dp[]) {
		if (n < 0)
			return 0;
		if (n == 0)
			return dp[n] = 1;
		if (dp[n] != -1)
			return dp[n];
		return dp[n] = helper(n - 1, dp) + helper(n - 2, dp) + helper(n - 3, dp);
	}

//    3. Given an array arr[] of size N, the task is to find the length of the Longest 
//    Increasing Subsequence (LIS) i.e., the longest possible subsequence in which the 
//    elements of the subsequence are sorted in increasing order.
//Input: arr[] = {3, 10, 2, 1, 20}
//Output: 3
//Explanation: The longest increasing subsequence is 3, 10, 20
//	Input: nums = [10,9,2,5,3,7,101,18]
//			Output: 4
//			Explanation: The longest increasing subsequence is [2,3,7,101], 
//			therefore the length is 4.

//	public int lengthOfLIS(int[] nums) {
//		int n = nums.length;
//		int lis = 0;
//		for (int i = 0; i < n; i++) {
//			System.out.println();
//			int localMax = nums[i];
//			System.out.print(localMax + " ,");
//			int localLis = 1;
//			for (int j = i + 1; j < n; j++) {
//				if (nums[j] > localMax) {
//					localLis++;
//					localMax = nums[j];
//					System.out.print(localMax + " ,");
//
//				}
//			}
//			lis = Math.max(lis, localLis);
//		}
//		System.out.println();
//
//		System.out.println("LIS" + lis);
//		return lis;
//
//	}
	int maxLen = 0;

	public int lengthOfLIS(int[] nums) {
		int[][] dp = new int[nums.length + 1][nums.length + 2];

		for (int[] row : dp)
			Arrays.fill(row, -1);
		recurseDP(nums, -1, 0, dp);
		return maxLen;
//		return recurseLIS(nums, -1, 0);
	}

	public int recurseLIS(int[] nums, int prevIdx, int curIdx) {

		if (curIdx >= nums.length)
			return 0;
		int include = 0, exclude = 0;
		if (prevIdx == -1 || nums[curIdx] > nums[prevIdx]) {
			include = 1 + recurseLIS(nums, curIdx, curIdx + 1);
		}
		exclude = 0 + recurseLIS(nums, prevIdx, curIdx + 1);
		maxLen = Math.max(include, exclude);
		return maxLen;
	}

	public int recurseDP(int[] nums, int prevIdx, int curIdx, int[][] dp) {
		int include = 0, exclude = 0;
		if (curIdx >= nums.length)
			return dp[prevIdx + 1][curIdx + 1] = 0;
		if (dp[prevIdx + 1][curIdx + 1] != -1)
			return dp[prevIdx + 1][curIdx + 1];
		if (prevIdx == -1 || nums[curIdx] > nums[prevIdx]) {
			include = 1 + recurseDP(nums, curIdx, curIdx + 1, dp);
		}
		exclude = 0 + recurseDP(nums, prevIdx, curIdx + 1, dp);
		return dp[prevIdx + 1][curIdx + 1] = Math.max(include, exclude);
	}

//    4. Given a set of non-negative integers, and a value sum, 
//    determine if there is a subset of the given set with sum equal to given sum.
//Input: set[] = {3, 34, 4, 12, 5, 2}, sum = 9
//Output: True  
//There is a subset (4, 5) with sum 9.
//
//Input: set[] = {3, 34, 4, 12, 5, 2}, sum = 30
//Output: False
//There is no subset that add up to 30.

	// Similar to Coin change || Q.
	// Here post including we just have to do index + 1 as we dont have infinite
	// nums
	static boolean result = false;

	static Boolean isSubsetSum(int N, int arr[], int sum) {
		// code here
		int[][] dp = new int[sum + 1][N + 1];
		for (int[] rows : dp)
			Arrays.fill(rows, -1);
		isSubsetRec(N, arr, sum, 0, dp);
		return result;
	}

	static int isSubsetRec(int N, int arr[], int sum, int index, int[][] dp) {
		if (sum == 0 || result) {
			result = true;
			return 0;
		}
		if (dp[sum][index] != -1)
			return dp[sum][index];
		if (index >= N)
			return -1;
		int rem = sum - arr[index];
		if (rem >= 0) {
			// include
			dp[rem][index] = isSubsetRec(N, arr, rem, index + 1, dp);
		}
		// exclude
		dp[sum][index] = isSubsetRec(N, arr, sum, index + 1, dp);
		return 0;

	}
//	https://leetcode.com/problems/longest-increasing-path-in-a-matrix/description/
//	
//	Given an m x n integers matrix, return the length of the longest increasing path in matrix.
//
//			From each cell, you can either move in four directions: left, right, up, or down.
//			You may not move diagonally or move outside the boundary (i.e., wrap-around is not allowed).

	int[][] dir = new int[][] { { -1, 0 }, { 0, 1 }, { 1, 0 }, { 0, -1 } };
	int[][] aux;
	int max = 0;
	int rowMax = 0;
	int colMax = 0;

	public int longestIncreasingPath(int[][] matrix) {
		rowMax = matrix.length;
		colMax = matrix[0].length;
		aux = new int[rowMax][colMax];
		for (int rows[] : aux)
			Arrays.fill(rows, -1);
		for (int i = 0; i < rowMax; i++) {
			for (int j = 0; j < colMax; j++) {
				int localMax = dfs(i, j, matrix);
				max = Math.max(max, localMax);
			}
		}
		return max + 1;
	}

	private int dfs(int x, int y, int[][] matrix) {
		if (aux[x][y] != -1)
			return aux[x][y];
		int localMax = 0;
		for (int i = 0; i < 4; i++) {
			int nx = dir[i][0] + x;
			int ny = dir[i][1] + y;
			if (isDirValid(nx, ny) && matrix[nx][ny] > matrix[x][y]) {
//					System.out.print(matrix[x][y] + "->" + matrix[nx][ny]);
//					System.out.println();
				// Here we take max because
				// For given x,y -> top direction movement might yield 4 as output
				// Right dir might gv 2
				// IN the end right will be moved AFTER UP, so UP value will be overrided
				localMax = Math.max(localMax, 1 + dfs(nx, ny, matrix));
			}
		}
		return aux[x][y] = localMax;
	}

	private boolean isDirValid(int x, int y) {
		return x >= 0 && x < rowMax && y >= 0 && y < colMax;
	}

//    5. Given a n*n matrix where all numbers are distinct, 
//	find the maximum length path (starting from any cell) such that all cells along 
//	the path are in increasing order with a difference of 1. We can move in 4 directions 
//	from a given cell (i, j), i.e., we can move to (i+1, j) or (i, j+1) or (i-1, j)
//	or (i, j-1) with the condition that the adjacent cells have a difference of 1. 
//Example: 
//Input:  mat[][] = {{1, 2, 9}
//                   {5, 3, 8}
//                   {4, 6, 7}}
//Output: 4
//The longest path is 6-7-8-9. 
	private static int[][] directions = { { 0, 1 }, { 1, 0 }, { 0, -1 }, { -1, 0 } };
	// Possible directions: right,// down, left, up

	public static int findMaxLength(int[][] matrix) {
		int maxLength = 0;
		int n = matrix.length;

		// Create a memoization map to store the already computed maximum lengths for
		// each cell
		Map<String, Integer> memo = new HashMap<>();

		// Iterate through each cell and find the maximum length starting from that cell
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n; j++) {
				int length = dfs(matrix, i, j, memo);
				maxLength = Math.max(maxLength, length);
			}
		}

		return maxLength;
	}

	private static int dfs(int[][] matrix, int i, int j, Map<String, Integer> memo) {
		int n = matrix.length;
		String key = i + "," + j;

		// If the maximum length starting from this cell is already computed, return it
		// from memoization
		if (memo.containsKey(key))
			return memo.get(key);

		int maxLength = 1;

		// Try all four possible directions from the current cell
		for (int[] dir : directions) {
			int newRow = i + dir[0];
			int newCol = j + dir[1];

			// Check if the new cell is within bounds and has a difference of 1 with the
			// current cell
			if (newRow >= 0 && newRow < n && newCol >= 0 && newCol < n && matrix[newRow][newCol] - matrix[i][j] == 1) {
				int length = 1 + dfs(matrix, newRow, newCol, memo);
				maxLength = Math.max(maxLength, length);
			}
		}

		// Store the computed maximum length for this cell in memoization
		memo.put(key, maxLength);
		return maxLength;
	}
}
