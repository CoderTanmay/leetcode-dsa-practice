package DynamicProgramming;

import java.util.Arrays;
import java.util.HashMap;

public class probs_2 {
//	https://leetcode.com/problems/minimum-insertion-steps-to-make-a-string-palindrome/

	public int minInsertions(String s) {
		HashMap<String, Integer> memo = new HashMap<>();
		int min = minInsertionsDp(s, 0, s.length() - 1, memo);
		return min;
	}

	private int minInsertionsDp(String s, int i, int j, HashMap<String, Integer> memo) {
		String key = i + ":" + j;
		if (memo.containsKey(key))
			return memo.get(key);

		// BaseCase
		if (i > j)
			return 0;

		if (s.charAt(i) == s.charAt(j)) {
			// no insertions needed
			return 0 + minInsertionsDp(s, i + 1, j - 1, memo);
		} else {
			int insertL = 1 + minInsertionsDp(s, i + 1, j, memo);
			int insertR = 1 + minInsertionsDp(s, i, j - 1, memo);
			memo.put(key, Math.min(insertL, insertR));
			return Math.min(insertL, insertR);
		}
	}

//	static int knapSack(int W, int wt[], int val[], int n) {
//		// your code here
//		return ksRecurse(W, n - 1, wt, val);
//	}
//
//	static int ksRecurse(int availableWeight, int index, int wt[], int val[]) {
//        if(index == 0){
//            if(availableWeight - wt[index] >=0) return val[index];
//            else  return 0;
//        }
//		int include = 0, exclude = 0;
//		if (availableWeight - wt[index] >= 0) {
//			include = val[index] + ksRecurse(availableWeight - wt[index], index - 1, wt, val);
//		}
//		exclude = 0 + ksRecurse(availableWeight, index - 1, wt, val);
//		return Math.max(include, exclude);
//	}
	static int knapSack(int W, int wt[], int val[], int n) {
		// your code here
		int dp[][] = new int[n + 1][W + 1];
		for (int rows[] : dp)
			Arrays.fill(rows, -1);
		return ksRecurse(W, n - 1, wt, val, dp);
	}

	// Recursive approach is top bottom, always remember that
	static int ksRecurse(int availableWeight, int index, int wt[], int val[], int dp[][]) {

		if (index == 0) {
			if (availableWeight - wt[index] >= 0)
				return dp[index][availableWeight] = val[index];
			else
				return dp[index][availableWeight] = 0;
		}
		if (dp[index][availableWeight] != -1)
			return dp[index][availableWeight];
		int include = 0, exclude = 0;
		if (availableWeight - wt[index] >= 0) {
			include = val[index] + ksRecurse(availableWeight - wt[index], index - 1, wt, val, dp);
		}
		exclude = 0 + ksRecurse(availableWeight, index - 1, wt, val, dp);
		return dp[index][availableWeight] = Math.max(include, exclude);
	}

//    3. Given an integer array, find the maximum sum of subsequence where the subsequence contains no element at adjacent positions.
//Input:  { 1, 2, 9, 4, 5, 0, 4, 11, 6 }
//Output: The maximum sum is 26
// 
//The maximum sum is formed by subsequence { 1, 9, 5, 11 }

	// Same as house robber ||

//    4. Given a set of positive integers S, partition set S into two subsets, S1 and S2, 
//    such that the difference between the sum of elements in S1 and S2 is minimized. 
//    The solution should return the minimum absolute difference between the sum of elements of two partitions.
//For example, consider S = {10, 20, 15, 5, 25}.

//	public int minimumDifference(int[] nums) {
//		if (nums.length == 2)
//			return Math.abs(nums[0] - nums[1]);
//		return helper(nums, nums.length - 1, 0, 0);
//	}

//	public int helper(int[] nums, int index, int firstSum, int secondSum) {
//		if (index < 0) {
//			return Math.abs(firstSum - secondSum);
//
//			int include = helper(nums, index - 1, firstSum + nums[index], secondSum);
//			int exclude = helper(nums, index - 1, firstSum, secondSum + nums[index]);
//			System.out.println(Math.min(include, exclude));
//			return Math.min(include, exclude);
//		}
//
//	}
}
