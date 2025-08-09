package DynamicProgramming_fang;

import java.util.HashMap;

public class PartitionSum {

	public int minimumDifference(int[] nums) {
		if (nums.length == 2)
			return Math.abs(nums[0] - nums[1]);
		HashMap<String, Integer> dp = new HashMap<>();
		helper(nums, nums.length - 1, 0, 0, 0, 0, dp);
		return 0;
	}

	public int helper(int[] nums, int index, int firstSum, int secondSum, int fcounter, int scounter,
			HashMap<String, Integer> dp) {
		if (index < 0) {
			if (fcounter == scounter) {
				dp.put(firstSum + ":" + secondSum, Math.abs(firstSum - secondSum));
				return dp.get(firstSum + ":" + secondSum);
			} else {
				dp.put(firstSum + ":" + secondSum, -1);
				return dp.get(firstSum + ":" + secondSum);
			}
		}
		if (dp.containsKey(firstSum + ":" + secondSum))
			return dp.get(firstSum + ":" + secondSum);
		int include = helper(nums, index - 1, firstSum + nums[index], secondSum, fcounter + 1, scounter, dp);
		int exclude = helper(nums, index - 1, firstSum, secondSum + nums[index], fcounter, scounter + 1, dp);
		dp.put(firstSum + ":" + secondSum, Math.min(include, exclude));
		return dp.get(firstSum + ":" + secondSum);
	}
}
