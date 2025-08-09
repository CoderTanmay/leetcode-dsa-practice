package DynamicProgramming_fang;

import java.util.Arrays;

public class LongestIncreasingSubsequence {

	public int lengthOfLIS(int[] nums) {
		int dp[][] = new int[nums.length + 1][nums.length];
		for (int[] i : dp) {
			Arrays.fill(i, -1);
		}
		int lis = rec(nums, -1, 0, dp);
		System.out.println(lis);
		return lis;
	}

	// The wrapper function for _lis()
	static int lis2(int arr[], int n) {
		// The function _lis() stores its result in dp
		int dp[][] = new int[n + 1][n + 1];
		for (int[] row : dp) {
			Arrays.fill(row, -1);
		}

		return f(0, -1, n, arr, dp);
	}

// no bf will work for [0,1,0,3,2,3]
	// this is a decision making q
	public int bf(int[] nums) {
		int maxLIS = 0;
		for (int i = 0; i < nums.length; i++) {
			int localLIS = 1;
			int localMax = nums[i];
			for (int j = i + 1; j < nums.length; j++) {
				if (nums[j] >= localMax) {
					localMax = nums[j];
					localLIS++;
				}
				maxLIS = Math.max(maxLIS, localLIS);
			}
		}
		return maxLIS;
	}

//	10,9,2,5,3,7,101,18
	int rec(int[] nums, int preIdx, int curIdx, int dp[][]) {
		if (curIdx >= nums.length) {
			return 0;
		}
		if (dp[preIdx + 1][curIdx] != -1) {
			return dp[preIdx + 1][curIdx];
		}
		if (preIdx == -1 || nums[curIdx] > nums[preIdx]) {
			int include = rec(nums, curIdx, curIdx + 1, dp);
			int exclude = rec(nums, preIdx, curIdx + 1, dp);
			return dp[preIdx + 1][curIdx] = Math.max(include + 1, exclude);
		} else {
			return dp[preIdx + 1][curIdx] = rec(nums, preIdx, curIdx + 1, dp);
		}
	}

//	void recWithVar(int[] nums, int localLis, int preIdx, int curIdx) {
//		if (curIdx >= nums.length) {
//			lis = Math.max(localLis, lis);
//			return;
////			return localLis;
//		}
//		if (preIdx == -1 || nums[curIdx] > nums[preIdx]) {
////			int include = 
//			rec(nums, localLis + 1, curIdx, curIdx + 1);
////			int exclude =
//			rec(nums, localLis, preIdx, curIdx + 1);
////			return Math.max(lis, Math.max(include, exclude));
//		} else {
////			int exclude = 
//			rec(nums, localLis, preIdx, curIdx + 1);
////			return Math.max(lis, exclude);
//		}
//	}
	// Helper function to find the length of the longest increasing subsequence
	static int f(int idx, int prev_idx, int n, int a[], int[][] dp) {
		if (idx == n) {
			return 0;
		}

		if (dp[idx][prev_idx + 1] != -1) {
			return dp[idx][prev_idx + 1];
		}

		int notTake = 0 + f(idx + 1, prev_idx, n, a, dp);
		int take = Integer.MIN_VALUE;
		if (prev_idx == -1 || a[idx] > a[prev_idx]) {
			take = 1 + f(idx + 1, idx, n, a, dp);
		}

		return dp[idx][prev_idx + 1] = Math.max(take, notTake);
	}

}
