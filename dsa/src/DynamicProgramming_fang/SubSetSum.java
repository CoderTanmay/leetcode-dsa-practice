package DynamicProgramming_fang;

import java.util.HashMap;

public class SubSetSum {

//    4. Given a set of non-negative integers, and a value sum, determine if there 
//    is a subset of the given set with sum equal to given sum.
//Input: set[] = {3, 34, 4, 12, 5, 2}, sum = 9
//Output: True  
//There is a subset (4, 5) with sum 9.
//
//Input: set[] = {3, 34, 4, 12, 5, 2}, sum = 30
//Output: False
//There is no subset that add up to 30.

	public boolean isSubsetSum(int[] nums, int sum) {
		HashMap<String, Boolean> dp = new HashMap<>();
//		for (int[] i : dp) {
//			Arrays.fill(i, -1);
//		}
		boolean result = rec(nums, sum, 0, nums.length - 1, dp);
		System.out.println(result);
		return result;
	}

	public boolean rec(int[] nums, int sum, int curSum, int index, HashMap<String, Boolean> dp) {
		if (curSum == sum)
			return true;
		if (index < 0)
			return false;
		if (dp.containsKey(curSum + ":" + index))
			return dp.get(curSum + ":" + index);
		// take or not-take, include or exclude
		boolean take = rec(nums, sum, curSum + nums[index], index - 1, dp);
		boolean notTake = rec(nums, sum, curSum, index - 1, dp);

		if (take || notTake)
			dp.put(curSum + ":" + index, true);
		else
			dp.put(curSum + ":" + index, false);
		return dp.get(curSum + ":" + index);
	}
}
