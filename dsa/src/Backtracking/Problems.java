package Backtracking;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Stack;

class Problems {
	// 1. Given n pairs of parentheses, write a function to generate all
	// combinations of well-formed parentheses.
	//
	//
	// Input: n = 3
	// Output: ["((()))","(()())","(())()","()(())","()()()"]
	// Solution:
	public List<String> generateParenthesis(int n) {
		List<String> list = new ArrayList<String>();
		backtrack(list, "", 0, 0, n);
		return list;
	}

	public void backtrack(List<String> list, String str, int open, int close, int n) {

		if (str.length() == n * 2) {
			list.add(str);
			return;
		}

		if (open < n)
			backtrack(list, str + "(", open + 1, close, n);
		if (close < open)
			backtrack(list, str + ")", open, close + 1, n);
	}

//2.	Given an integer array nums of unique elements, return all possible subsets (the power set).
//  The solution set must not contain duplicate subsets. Return the solution in any order.
//  Example 1:
//Input: nums = [1,2,3]
//Output: [[],[1],[2],[1,2],[3],[1,3],[2,3],[1,2,3]]
	public List<List<Integer>> subsets(int[] nums) {
		List<List<Integer>> list = new ArrayList<>();
		backtrackSubset(nums, 0, list, new ArrayList<>());
		return list;
	}

	public void backtrackSubset(int[] nums, int index, List<List<Integer>> list, List<Integer> subsets) {
		if (index >= nums.length) {
			list.add(new ArrayList<>(subsets));
			return;
		}
		// Include
		subsets.add(nums[index]);
		backtrackSubset(nums, index + 1, list, subsets);
		// Undo
		subsets.remove(subsets.size() - 1);

		// Exclude
		backtrackSubset(nums, index + 1, list, subsets);
	}

//	private void backtrackSubsetv2(List<List<Integer>> list, List<Integer> tempList, int[] nums, int start) {
//		list.add(new ArrayList<>(tempList));
//		for (int i = start; i < nums.length; i++) {
//			tempList.add(nums[i]);
//			backtrackSubsetv2(list, tempList, nums, i + 1);
//			tempList.remove(tempList.size() - 1);
//		}
//	}

//3. Given an integer array nums that may contain duplicates, return all possible subsets (the power set).
//The solution set must not contain duplicate subsets. Return the solution in any order.
//Example 1:
//Input: nums = [1,2,2]
//Output: [[],[1],[1,2],[1,2,2],[2],[2,2]]

	public List<List<Integer>> subsetsWithDup(int[] nums) {
		List<List<Integer>> list = new ArrayList<>();
		Arrays.sort(nums);
		backtracksubsetsWithDup(list, new ArrayList<>(), nums, 0);
		return list;

	}

	private void backtracksubsetsWithDup(List<List<Integer>> list, List<Integer> tempList, int[] nums, int start) {
		list.add(new ArrayList<>(tempList));
		for (int i = start; i < nums.length; i++) {
			// i > start will only be true when we have backtracked and removed start index
			// element
//			for eg 1,2,2
//		A	we go i= start  = 0 sublist = 1 backtrack with i + 1 = 1
//		B	we go i= start  = 1 sublist = 1,2 backtrack with i + 1 = 2
//		C	we go i= start  = 2 sublist = 1,2,2 backtrack with i + 1 = 3
			// we exit as i < nums.length is false
			// we remve 2 from 1,2,2 making sublst 1,2 & return and now we are at B.
			// now i++ making i = 2 and strt is 1
			// This cond tells us that subsets of element index 1 are done and we move to 2
			// here we check for dups

			if (i > start && nums[i] == nums[i - 1])
				continue; // skip duplicates
			tempList.add(nums[i]);
			backtracksubsetsWithDup(list, tempList, nums, i + 1);
			tempList.remove(tempList.size() - 1);
		}
	}

	public List<List<Integer>> backtracksubsetsWithDupincExc(int[] nums, List<List<Integer>> list,
			List<Integer> subList, int index) {
		// Base cond
		if (index >= nums.length) {
			list.add(new ArrayList<>(subList));
			return list;
		}
		// Include
		subList.add(nums[index]);
		// Backtrack
		backtracksubsetsWithDupincExc(nums, list, subList, index + 1);
		// Exclude
		subList.remove(subList.size() - 1);
		// For eg.. 1,2,2 .. if 1,2 both are included,all their combinations will be
		// explored
		// When we will remove 2 , will be left with 1
		// when we exclude.. the next include run will take 2 and it will be 1,2 run
		// again causing dups
		while (index < nums.length - 1 && nums[index] == nums[index + 1]) {
			index++;
		}
		backtracksubsetsWithDupincExc(nums, list, subList, index + 1);

		return list;
	}

//	4.
//
//	Given an
//	array nums
//	of distinct integers,return
//	all the
//	possible permutations.
//	You can return
//	the answer
//	in any order.Input:nums=[1,2,3]Output:[[1,2,3],[1,3,2],[2,1,3],[2,3,1],[3,1,2],[3,2,1]]
//
//	Solution:

	public List<List<Integer>> permute(int[] nums) {
		List<List<Integer>> list = new ArrayList<>();
		backtrack(list, new ArrayList<>(), nums);
		return list;
	}

	private void backtrack(List<List<Integer>> list, List<Integer> tempList, int[] nums) {
		if (tempList.size() == nums.length) {
			list.add(new ArrayList<>(tempList));
		} else {
			for (int i = 0; i < nums.length; i++) {
				if (tempList.contains(nums[i]))
					continue; // element already exists, skip
				tempList.add(nums[i]);
				backtrack(list, tempList, nums);
				tempList.remove(tempList.size() - 1);
			}
		}
	}

//	5.
//
//	Given a
//	collection of numbers,nums,
//	that might
//	contain duplicates,return
//	all possible
//	unique permutations
//	in any order.Input:nums=[1,1,2]Output:[[1,1,2],[1,2,1],[2,1,1]]
//
//	Solution:

	public List<List<Integer>> permuteUnique(int[] nums) {
		List<List<Integer>> list = new ArrayList<>();
		Arrays.sort(nums);
		backtrack(list, new ArrayList<>(), nums, new boolean[nums.length]);
		return list;
	}

	private void backtrack(List<List<Integer>> list, List<Integer> tempList, int[] nums, boolean[] used) {
		if (tempList.size() == nums.length) {
			list.add(new ArrayList<>(tempList));
		} else {
			for (int i = 0; i < nums.length; i++) {
				if (used[i] == true || i > 0 && nums[i] == nums[i - 1] && used[i - 1] == false)
					continue;
				used[i] = true;
				tempList.add(nums[i]);
				backtrack(list, tempList, nums, used);
				used[i] = false;
				tempList.remove(tempList.size() - 1);
			}
		}
	}
//	Given an array of distinct integers candidates and a target integer target, return a list of all unique combinations of candidates where the chosen numbers sum to target. You may return the combinations in any order.
//
//			The same number may be chosen from candidates an unlimited number of times. Two combinations are unique if the frequency of at least one of the chosen numbers is different.
//
//			The test cases are generated such that the number of unique combinations that sum up to target is less than 150 combinations for the given input.
//
//			 
//
//			Example 1:
//
//			Input: candidates = [2,3,6,7], target = 7
//			Output: [[2,2,3],[7]]
//			Explanation:
//			2 and 3 are candidates, and 2 + 2 + 3 = 7. Note that 2 can be used multiple times.
//			7 is a candidate, and 7 = 7.
//			These are the only two combinations.

	List<List<Integer>> list = new ArrayList<>();

	public List<List<Integer>> combinationSum(int[] candidates, int target) {
		backTrackCombinationSum(candidates, target, 0, new ArrayList<>(), 0);
		return list;
	}

	private void backTrackCombinationSum(int[] candidates, int target, int sum, List<Integer> subList, int index) {
		if (sum == target) {
			list.add(new ArrayList<>(subList));
			return;
		}

		for (int i = index; i < candidates.length; i++) {
			if (sum + candidates[i] <= target) {
				subList.add(candidates[i]);
				backTrackCombinationSum(candidates, target, sum + candidates[i], subList, i);
				subList.remove(subList.size() - 1);
			}
		}
	}
	// 7. Given an M × N integer matrix, find all paths from the first cell to the
	// last cell.
	// We can only move down or to the right from the current cell.
	//
	// Input:
	// [ 1 2 3 ]
	// [ 4 5 6 ]
	// [ 7 8 9 ]
	//
	// Output:
	// 1, 2, 3, 6, 9
	// 1, 2, 5, 6, 9
	// 1, 2, 5, 8, 9
	// 1, 4, 5, 6, 9
	// 1, 4, 5, 8, 9
	// 1, 4, 7, 8, 9
	//
	// Solution:

	public static void findPaths(int[][] mat, Stack<Integer> path, int i, int j) {
		// Base case: if matrix is null or empty, return
		if (mat == null || mat.length == 0) {
			return;
		}

		int M = mat.length;
		int N = mat[0].length;

		// If the last cell is reached, print the route
		if (i == M - 1 && j == N - 1) {
			path.add(mat[i][j]);
			System.out.println(path);
			path.pop();
			return;
		}

		// Include the current cell in the path
		path.add(mat[i][j]);

		// Move right
		if (j + 1 < N) {
			findPaths(mat, path, i, j + 1);
		}

		// Move down
		if (i + 1 < M) {
			findPaths(mat, path, i + 1, j);
		}

		// Backtrack: remove the current cell from the path
		path.pop();
	}

	public void findPaths(int[][] mat) {
		Stack<Integer> path = new Stack<>();
		// Start from (0, 0) cell
		findPaths(mat, path, 0, 0);
	}
}