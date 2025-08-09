package DynamicProgramming_fang;

import java.util.ArrayList;
import java.util.List;

public class CombinationSUm {

	List<List<Integer>> resultList = new ArrayList<>();

	public List<List<Integer>> combinationSum(int[] candidates, int target) {
		int dp[][] = new int[target + 1][candidates.length];
		recTopDown(candidates, target, 0, candidates.length - 1, new ArrayList<Integer>(), dp);
		for (List<Integer> subList : resultList) {
			System.out.println(subList);
		}
		return resultList;
	}

	public void recTopDown(int[] candidates, int target, int curSum, int index, 
			ArrayList<Integer> sumList,
			int dp[][]) {

		if (index < 0)
			return;
		if (target == curSum) {
			resultList.add(List.copyOf(sumList));
			dp[curSum][index] = 1;
			return;
		}
//		if (dp[curSum][index] != 0)
//			return;

		if (curSum + candidates[index] < target) {
			// include
			sumList.add(candidates[index]);
			recTopDown(candidates, target, curSum + candidates[index], index, sumList, dp);
			// exclude
			sumList.remove(sumList.size() - 1);
			recTopDown(candidates, target, curSum, index - 1, sumList, dp);
			dp[curSum][index] = 1;
		} else {
			recTopDown(candidates, target, curSum, index - 1, sumList, dp);
			dp[curSum][index] = 1;
		}

	}
}
