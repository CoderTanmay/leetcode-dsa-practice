package Hashing;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Probs {

//    1. Given an array of integers nums and an integer target, return indices 
//    		of the two numbers such that they add up to target. 
//    		You may assume that each input would have exactly one solution, 
//    		and you may not use the same element twice.
//You can return the answer in any order.

//Input: nums = [3,2,4], target = 6
//Output: [1,2]

	public int[] twoSum(int[] nums, int target) {
		HashMap<Integer, Integer> map = new HashMap<>();
		int size = nums.length;
		for (int i = 0; i < size; i++) {
			if (map.get(target - nums[i]) != null) {
				return new int[] { map.get(target - nums[i]), i };
			} else {
				map.put(nums[i], i);
			}
		}
		return new int[] {};
	}

//    2. Given an integer array, find the maximum length subarray having a given sum. 
//For example, consider the following array:
//
//nums[] = { 5, 6, -5, 5, 3, 5, 3, -2, 0 }
//target = 8 
//Subarrays with sum 8 are
// 
//{ -5, 5, 3, 5 }
//{ 3, 5 }
//{ 5, 3 }
//The longest subarray is { -5, 5, 3, 5 } having length 4
	public static void findMaxLenSubarray(int[] nums, int target) {
		// Create an empty HashMap to store the ending index of the first subarray
		// having some sum
		Map<Integer, Integer> map = new HashMap<>();

		// Insert (0, -1) pair into the set to handle the case when a subarray with sum
		// `target` starts from index 0
		map.put(0, -1);

		int sum = 0;
		// `len` stores the maximum length of subarray with sum `target`
		int len = 0;
		// Stores ending index of the maximum length subarray having sum `target`
		int endingIndex = -1;

		// Traverse the given array
		for (int i = 0; i < nums.length; i++) {
			// Sum of elements so far
			sum += nums[i];

			// If the sum is seen for the first time, insert the sum with its index into the
			// map
			map.putIfAbsent(sum, i);

			// Update length and ending index of the maximum length subarray having sum
			// `target`
			if (map.containsKey(sum - target) && len < i - map.get(sum - target)) {
				len = i - map.get(sum - target);
				endingIndex = i;
			}
		}

		// Print the subarray
		if (endingIndex != -1) {
			System.out.println("[" + (endingIndex - len + 1) + ", " + endingIndex + "]");
		} else {
			System.out.println("No subarray found");
		}
	}

//    3. Given an M × N matrix, find the common elements present in all rows of the matrix. 
//    The solution should traverse the matrix once and print the common elements in O(M × N) time.
//
//Input:
// 
//{ 2, 4, 3, 8, 7 }
//{ 4, 7, 1, 3, 6 }
//{ 3, 5, 2, 1, 3 }
//{ 4, 5, 0, 2, 3 }
// 
//Output: 3

	static void findCommon(int[][] mat) {
		// Base case
		if (mat == null || mat.length == 0) {
			return;
		}

		Map<Integer, Integer> map = new HashMap<>();

		for (int i = 0; i < mat.length; i++) {
			for (int j = 0; j < mat[0].length; j++) {
				// Insert elements of the first row into the map and initialize them with a
				// value of 1
				if (i == 0) {
					map.put(mat[0][j], 1);

					// If matrix contains the single row, print all its elements
					if (mat.length == 1) {
						System.out.print(mat[i][j] + " ");
					}
				}

				// From the second row onwards, check if the current element
				// exists in the map and first in the current row
				if (i > 0 && map.containsKey(mat[i][j]) && map.get(mat[i][j]) == i) {
					// Increment the count of the element by 1
					map.put(mat[i][j], i + 1);

					// If `i` represents the last row, print the element
					if (i == mat.length - 1) {
						System.out.print(mat[i][j] + " ");
					}
				}
			}
		}
	}

//    4. Given two strings, determine whether they are isomorphic. 
//    Two strings, X and Y, are called isomorphic if all occurrences of each character in X can
//    be replaced with another character to get Y and vice-versa.
//
//For example, consider strings ACAB and XCXY. They are isomorphic as we can map 
//'A' —> 'X', 'B' —> 'Y' and 'C' —> 'C'.
//Note that mapping from a character to itself is allowed, 
//but the same character may not replace two characters.

	public static boolean isIsomorphic(String X, String Y) {
		// base case
		if (X == null || Y == null) {
			return false;
		}

		// if 'X' and 'Y' have different lengths, they cannot be isomorphic
		if (X.length() != Y.length()) {
			return false;
		}

		// use a map to store a mapping from characters of string 'X' to string 'Y'
		Map<Character, Character> map = new HashMap<>();

		// use set to store a pool of already mapped characters
		Set<Character> set = new HashSet<>();

		for (int i = 0; i < X.length(); i++) {
			char x = X.charAt(i);
			char y = Y.charAt(i);

			// if 'x' is seen before
			if (map.containsKey(x)) {
				// return false if the first occurrence of `x` is mapped to a
				// different character
				if (map.get(x) != y) {
					return false;
				}
			}

			// if 'x' is seen for the first time (i.e., it isn't mapped yet)
			else {
				// return false if 'y' is already mapped to some other char in 'X'
				if (set.contains(y)) {
					return false;
				}

				// map 'y' to 'x' and mark it as mapped
				map.put(x, y);
				set.add(y);
			}
		}
		return true;
	}

//    5. Given an array containing only 0s and 1s, find the largest subarray which contains equal 
//	no of 0s and 1s
//Examples:
//Input: arr[] = {1, 0, 1, 1, 1, 0, 0}
//Output: 1 to 6 
//(Starting and Ending indexes of output subarray)

	public static int findMaxLength(int[] nums) {
		// here we need maxLen subarr with sum = 0
		for (int i = 0; i < nums.length; i++) {
			if (nums[i] == 0)
				nums[i] = -1;
		}

		// -1 , 1 , -1, -1 , 1
		// -1 0 -1 -2 -1
		// Map will contain sum upto index , k,v => sum,index
		HashMap<Integer, Integer> map = new HashMap<>();
		int maxLen = 0;
		int sum = 0;
		for (int i = 0; i < nums.length; i++) {
			sum += nums[i];
			if (sum == 0)
				maxLen = i + 1;
			else if (map.containsKey(sum - 0)) {
				int startIdx = map.get(sum) + 1;
				maxLen = Math.max((i - startIdx) + 1, maxLen);
			} else {
				map.put(sum, i);
			}
		}
		return maxLen;
	}

//    6. Given an array of pairs, find all symmetric pairs in it. Two pairs (a, b) and 
//    (c, d) are said to be symmetric if c is equal to b and a is equal to d. 
//    For example, (10, 20) and (20, 10) are symmetric. Given an array of pairs find all symmetric pairs in it. 
//It may be assumed that the first elements of all pairs are distinct.
//
//Example: 
//	Input: arr[] = {{11, 20}, {30, 40}, {5, 10}, {40, 30}, {10, 5}}
//	Output: Following pairs have symmetric pairs
//	        (30, 40)
//	        (5, 10) 

	static void findSymPairs(int arr[][]) {
		// Creates an empty hashMap hM
		HashMap<Integer, Integer> hM = new HashMap<Integer, Integer>();

		// Traverse through the given array
		for (int i = 0; i < arr.length; i++) {
			// First and second elements of current pair
			int first = arr[i][0];
			int sec = arr[i][1];

			// Look for second element of this pair in hash
			Integer val = hM.get(sec);

			// If found and value in hash matches with first
			// element of this pair, we found symmetry
			if (val != null && val == first) {
				System.out.println("(" + sec + ", " + first + ")");
			} else {
				// Else put sec element of this pair in hash
				hM.put(first, sec);
			}
		}
	}
}
