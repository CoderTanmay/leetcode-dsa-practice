package DynamicProgramming_fang;

import java.util.HashMap;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

//		MinCostClimbingStairs prob = new MinCostClimbingStairs();
//		int[] arr = { 10,15,20 };
//		prob.minCostClimbingStairs(arr);
//		KnightProbability kp = new KnightProbability();
//		kp.knightProbability(3, 2, 0, 0);
//		MaxSubArray max = new MaxSubArray();
//		int[] arr = { -2, 1, -3, 4, -1, 2, 1, -5, 4 };
//		System.out.println(max.maxSubArray(arr));

//		HouseRobber hr = new HouseRobber();
//		int[] arr = { 2, 7, 9, 3, 1 };
//		hr.rob(arr);

//		CoinChange c = new CoinChange();
//		int[] arr = { 1, 6, 5, 9 };
//		c.coinChangeDpBottomUp(arr, 11);

//		MinPathSum min = new MinPathSum();
//		int[][] arr = { { 1, 3, 1 }, { 1, 5, 1 }, { 4, 2, 1 } };
//		min.minPathSum(arr);

//		CoinChange2 c2 = new CoinChange2();
//		System.out.println(c2.change(5, new int[] { 1, 2, 5 }));

//		ClimbingStairs2 s2 = new ClimbingStairs2();
//		s2.climbStairs(3);
//		LongestIncreasingSubsequence lis = new LongestIncreasingSubsequence();
//		lis.lengthOfLIS(new int[] { 10, 9, 2, 5, 3, 7, 101, 18 });
//		SubSetSum sum = new SubSetSum();
//		sum.isSubsetSum(new int[] { 3, 34, 4, 12, 5, 2 }, 9);

//		CombinationSUm com = new CombinationSUm();
//		com.combinationSum(new int[] { 2, 3, 6, 7 }, 7);

//		PalindromeDeletions pal = new PalindromeDeletions();
//		pal.minDeletions("mbadm",0,4,new HashMap<>());

//		Knapsack.knapSack(4, new int[] { 4, 5, 1 }, new int[] { 1, 2, 3 }, 3);
		PartitionSum sum = new PartitionSum();
		sum.minimumDifference(new int[] { 3, 9, 7, 3 });
	}

}
