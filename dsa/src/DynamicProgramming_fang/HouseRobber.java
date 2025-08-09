package DynamicProgramming_fang;

import java.util.Arrays;

public class HouseRobber {

//	public int rob(int[] nums) {
//		if (nums.length == 1)
//			return nums[0];
//		if (nums.length == 2)
//			return Math.max(nums[0], nums[1]);
//		int curMinusThree = nums[0];
//		int curMinusTwo = nums[1];
//		int curMinusOne = nums[0] + nums[2];
//		int current = 0;
//		int maxRobbed = Math.max(curMinusTwo, curMinusOne);
//		for (int i = 3; i < nums.length; i++) {
//			current = nums[i] + Math.max(curMinusTwo, curMinusThree);
//			maxRobbed = Math.max(current, maxRobbed);
//			curMinusThree = curMinusTwo;
//			curMinusTwo = curMinusOne;
//			curMinusOne = current;
//		}
//		return maxRobbed;
//
//	}

	int[] dp;

	public int rob(int[] nums) {
		if (nums.length == 0)
			return 0;
		if (nums.length == 1)
			return nums[0];
		if (nums.length == 2)
			return Math.max(nums[0], nums[1]);
		dp = new int[nums.length];

		Arrays.fill(dp, -1);
		// return Math.max(topDown(nums, nums.length - 1, 0), topDown(nums, nums.length
		// - 2, 0));
		bottomUp(nums);
		return Math.max(dp[nums.length - 1], dp[nums.length - 2]);

	}

	public void bottomUp(int[] nums) {
		dp[0] = nums[0];
		dp[1] = nums[1];
		dp[2] = nums[0] + nums[2];

		for (int i = 3; i < nums.length; i++) {
			dp[i] = nums[i] + Math.max(dp[i - 2], dp[i - 3]);
		}

	}

	public int topDown(int[] nums, int index, int max) {
		if (index < 0)
			return 0;
		if (dp[index] != -1)
			return dp[index];
		max = nums[index] + Math.max(topDown(nums, index - 2, max), topDown(nums, index - 3, max));
		dp[index] = max;
		return dp[index];
	}
}
//    3. Given an integer array, find the maximum sum of subsequence where the subsequence contains no element at adjacent positions.
//Input:  { 1, 2, 9, 4, 5, 0, 4, 11, 6 }
//Output: The maximum sum is 26
// 
//The maximum sum is formed by subsequence { 1, 9, 5, 11 }
//
//Solution:
//
//public static int findMaxSumSubsequence(int[] nums)
//    {
//        int n = nums.length;
// 
//        // base case
//        if (n == 0) {
//            return 0;
//        }
// 
//        // base case
//        if (n == 1) {
//            return nums[0];
//        }
//
//
// 
//        // create an auxiliary array to store solutions to subproblems
//        int[] lookup = new int[n];
// 
//        // lookup[i] stores the maximum sum possible till index `i`
// 
//        // trivial case
//        lookup[0] = nums[0];
//        lookup[1] = Integer.max(nums[0], nums[1]);
// 
//        // traverse array from index 2
//        for (int i = 2; i < n; i++)
//        {
//            // lookup[i] stores the maximum sum we get by
// 
//            // 1. Excluding the current element and take maximum sum until index `i-1`
//            // 2. Including the current element nums[i] and take the maximum sum
//            //    till until i-2
//            lookup[i] = Integer.max(lookup[i - 1], lookup[i - 2] + nums[i]);
// 
//            // if the current element is more than the maximum sum until the current
//            // element
//            lookup[i] = Integer.max(lookup[i], nums[i]);
//        }
// 
//        // return maximum sum
//        return lookup[n - 1];
//    }
//
//TC: O(n)
//SC: O(n)
//}
