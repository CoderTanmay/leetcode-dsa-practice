package DynamicProgramming_fang;

import java.util.Arrays;

public class ClimbingStairs2 {

//2. A child is running up a staircase with n steps and can hop 
//	either 1 step, 2 steps, or 3 steps at a time. 
//	Implement a method to count how many possible ways the child can run up the stairs.
//Input : 3
//Output : 4
//Explanation:
//Below are the four ways
// 1 step + 1 step + 1 step
// 1 step + 2 step
// 2 step + 1 step
// 3 step

	// Helper method to count the number of ways to reach the nth step
	private int findStepHelper(int n, int[] dp) {
		// Base Case
		if (n == 0)
			return 1;
		else if (n < 0)
			return 0;

		// If subproblems are already calculated then return it
		if (dp[n] != -1) {
			return dp[n];
		}

		// Store the subproblems in the array
		return dp[n] = findStepHelper(n - 3, dp) + findStepHelper(n - 2, dp) + findStepHelper(n - 1, dp);
	}

	// Method to count the number of ways to reach the nth step
	public int climbStairs(int n) {
		int[] dp = new int[n + 1];
		Arrays.fill(dp, -1);
		return findStepHelper(n, dp);
		
	}

}
