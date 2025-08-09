package DynamicProgramming_fang;
//https://leetcode.com/problems/maximum-subarray/
public class MaxSubArray {

	public int maxSubArrayBF(int[] nums) {
		if (nums.length == 1)
			return nums[0];
		int result = -10000;
		int curMax = 0;
		for (int i = 0; i < nums.length; i++) {
			curMax = nums[i];
			for (int j = i + 1; j < nums.length; j++) {
				curMax = curMax + nums[j];
				if (curMax > result) {
					result = curMax;
				}
			}
		}
		return Math.max(curMax, result);
	}

	public int maxSubArray(int[] nums) {
		if (nums.length == 1)
			return nums[0];
		int len = nums.length;
		int maxTillNow = nums[0];
		int result = maxTillNow;
		for (int i = 1; i < len ; i++) {
			int max = Math.max(nums[i], nums[i] + maxTillNow);
			maxTillNow = max;
			result = Math.max(max, result);
		}
		return result;

	}

}
