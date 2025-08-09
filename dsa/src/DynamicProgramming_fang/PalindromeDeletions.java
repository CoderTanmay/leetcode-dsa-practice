package DynamicProgramming_fang;

//	Given a string s. In one step you can insert any character at any index of the string.
//
//	Return the minimum number of steps to make s palindrome.
//
//	A Palindrome String is one that reads the same backward as well as forward.
//
//	 
//
//	Example 1:
//
//	Input: s = "zzazz"
//	Output: 0
//	Explanation: The string "zzazz" is already palindrome we do not need any insertions.
//	Example 2:
//
//	Input: s = "mbadm"
//	Output: 2
//	Explanation: String can be "mbdadbm" or "mdbabdm".
//	Example 3:
//
//	Input: s = "leetcode"
//	Output: 5
//	Explanation: Inserting 5 characters the string becomes "leetcodocteel".

import java.util.HashMap;
import java.util.Map;

public class PalindromeDeletions {
	// Function to find out the minimum number of deletions required to
	// convert a given string X[i…j] into a palindrome
	public static int minDeletions(String X, int i, int j, Map<String, Integer> lookup) {
		// base condition
		if (i >= j) {
			return 0;
		}

		// construct a unique map key from dynamic elements of the input
		String key = i + "|" + j;

		// if the subproblem is seen for the first time, solve it and
		// store its result in a map
		if (!lookup.containsKey(key)) {
			// if the last character of the string is the same as the first character
			if (X.charAt(i) == X.charAt(j)) {
				lookup.put(key, minDeletions(X, i + 1, j - 1, lookup));
			} else {
				// if the last character of the string is different from the first character
				// 1. Remove the last character and recur for the remaining substring
				// 2. Remove the first character and recur for the remaining substring
				// return 1 (for remove operation) + minimum of the two values
				int result = 1 + Math.min(minDeletions(X, i, j - 1, lookup), minDeletions(X, i + 1, j, lookup));
				lookup.put(key, result);
			}
		}

		// return the subproblem solution from the map
		return lookup.get(key);
	}

}
