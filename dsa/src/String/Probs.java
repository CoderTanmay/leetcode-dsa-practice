package String;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Stack;

public class Probs {

//	1.https://leetcode.com/problems/reverse-words-in-a-string/
//	Given an input string s, reverse the order of the words.
//
//	A word is defined as a sequence of non-space characters. The words in s will be separated by at least one space.
//
//	Return a string of the words in reverse order concatenated by a single space.
//
//	Note that s may contain leading or trailing spaces or multiple spaces between two words.
//	The returned string should only have a single space separating the words. Do not include any extra spaces.

//	public String reverseWords(String s) {
//		StringBuilder str = new StringBuilder();
//		StringBuilder localStr = new StringBuilder();
//
//		int n = s.length() - 1;
//		while (n >= 0) {
//			Character c = s.charAt(n);
//			if (c != ' ') {
//				localStr.insert(0, c);
//			} else {
//				if (n < s.length() - 1 && s.charAt(n + 1) != ' ') {
//					if (str.isEmpty())
//						str = localStr;
//					else
//						str.append(" " + localStr);
//					localStr.setLength(0);
//				}
//			}
//			n--;
//		}
//		if (!localStr.isEmpty() && !str.isEmpty())
//			str.append(" " + localStr);
//		else if (!localStr.isEmpty() && str.isEmpty())
//			str = localStr;
//		System.out.println(str.toString());
//		return str.toString();
//	}

//	public String reverseWords(String s) {
//		int len = s.length() - 1;
//		String temp = "";
//		StringBuilder sb = new StringBuilder();
//		int i = len;
//		for (i = len; i > 0; i--) {
//			if (s.charAt(i) != ' ')
//				break;
//		}
//		for (int j = i; j >= 0; j--) {
//			// Indicates new word
//			if (s.charAt(j) == ' ' && s.charAt(j + 1) != ' ') {
//				if (!sb.isEmpty())
//					temp = " " + temp;
//				sb.append(temp);
//				temp = "";
//			}
//			// If multiple spaces, this wil add just one space
//			if (s.charAt(j) != ' ') {
//				temp = s.charAt(j) + temp;
//			}
//
//		}
//		// Conditon where the last word has no spaces so line 54 doesnt execute
//		if (!temp.isEmpty() && !sb.isEmpty())
//			sb.append(" " + temp);
//		// Condition where just a single word in input. We dont want to append spaces
//		if (!temp.isEmpty() && sb.isEmpty())
//			sb.append(temp);
//		return sb.toString();
//	}

	public String reverseWords(String s) {
		String result = new String();
		int i = 0;
		int n = s.length();
		// remove the space from beginning
		while (i < n) {
			while (i < n && s.charAt(i) == ' ') {
				i++;
			}
			if (i >= n)
				break;

			// pick the valid characters which are required
			int j = i + 1;
			while (j < n && s.charAt(j) != ' ') {
				j++;
			}
			// store the word which starts from index ‘i’ and ends at ‘j-1’
			String sub = s.substring(i, j);
			if (result.length() == 0)
				result = sub;
			else {
				result = sub + " " + result;

			}
			i = j + 1;
		}
		return result;
	}

	public int lengthOfLastWord(String s) {
		int len = s.length() - 1;
		while (s.charAt(len) == ' ')
			len--;

		int count = 0;
		while (s.charAt(len) != ' ') {
			count++;
			len--;
		}

		return count;
	}

//    2. You are given a 0-indexed string s of even length n. The string consists of exactly n / 2 
//    opening brackets '[' and n / 2 closing brackets ']'. A string is called balanced if and only if: 
//    	It is the empty string, or It can be written as AB, where both A and B are balanced strings, 
//    	or It can be written as [C], where C is a balanced string. You may swap the brackets at any two
//    	indices any number of times. Return the minimum number of swaps to make s balanced.
//Input: s = "][]["
//Output: 1
//Explanation: You can make the string balanced by swapping index 0 with index 3.
//The resulting string is "[[]]".
//	https://leetcode.com/problems/minimum-number-of-swaps-to-make-the-string-balanced/description/

	// Logic is , push opening bracket in stack
	// Iterate and if closing bracket is encoutnered and stack has openeing bracket
	// We dont have to do a swap. so we pop
	// At the end if stack contains opening brackets , say 3 .
	// EACH swap will make two brackets correct so we send result as size/2
	// for eg ]][[
	// just one swap is needed here even tough 2 opening brackets are out of place
	// swap 0th index with 3rd index we will get [][]
	// INcase stack size is odd, we need one extra swap
//	Input: s = "]]][[["
//			Output: 2
//			Explanation: You can do the following to make the string balanced:
//			- Swap index 0 with index 4. s = "[]][][".
//			- Swap index 1 with index 5. s = "[[][]]".
//			The resulting string is "[[][]]".

	public int minSwaps(String s) {
		Stack<Character> st = new Stack<>();

		for (char ch : s.toCharArray()) {
			if (ch == '[')
				st.push(ch);
			if (ch == ']' && !st.isEmpty())
				st.pop();
		}
		if (!st.isEmpty()) {
			if (st.size() % 2 == 0)
				return st.size() / 2;
			else
				return (st.size() + 1) / 2;
		} else {
			return 0;
		}
	}

//	https://leetcode.com/problems/palindromic-substrings/description/
	// Brute force
	// To solve this , we first need to get all the substrings.
	// Say aba -> a,b,c,ab,ba,abc
	// Then for each substring check if its a palindrome
	// To get all substrings -> n^2
	// for each substring check palindrome O(n)
	// TC will be n^3

	// So we apply expand technique
	// We start from middle and expand left and right and check if left == right
	// for eg aba
	// we start from a as mid -> left & right == a
	// a is palindrome. we go left -- and right ++
	// left is now outofbounds
	// we stop and move to b
	// left & right == b
	// we do left -- & right++
	// now left & right are equal , so aba is a palindrome
	// then we move to last index a
	// left & right == a , last a is a paliindrome
	// right++ makes right out of bound

	// This always will check ODD Length palindrome
	// this approach for abba
	// will check a -> ab -> b -> abb -> b(2nd index) -> bba -> a
	// All these are odd length strings , but there is abba even length palindrome
	// which is missed
	// So we check for even length as well
	// we start from left as index and right as left + 1
	// this approach for abba
	// will check ab -> bb -> abba -> abb -> ba
	// exec both will cover all palindromes

	int palindromeCount = 0;

	// BruteForce
	public int countSubstrings_DP(String s) {
		int len = s.length();
		int dp[][] = new int[len][len];
		for (int i = 0; i < s.length(); i++) {
			for (int j = s.length() - 1; j >= i; j--) {
				checkPalindrome(s, i, j, dp);
			}
		}
		return palindromeCount;
	}

	void checkPalindrome(String s, int left, int right, int dp[][]) {
		int i = left;
		int j = right;
		if (dp[i][j] == 1)
			return;

		System.out.println(s.substring(left, right + 1));
		while (left <= right && s.charAt(left) == s.charAt(right)) {
			left++;
			right--;
		}
		// Means start to end is palindrome. Meaning all items lying in this range are
		// palindrome too
		if (left >= right) {
			while (i <= j) {
				dp[i][j] = 1;
				i++;
				j--;
				palindromeCount++;
			}
		}
	}

//
	public int countSubstrings_Ranjan(String s) {
		List<String> list = new ArrayList<>();
		for (int i = 0; i < s.length(); i++) {
			checkIfPalindrome(s, i, i, list);
			checkIfPalindrome(s, i, i + 1, list);
		}
		list.forEach(str -> System.out.println(str));
		return list.size();
	}

	void checkIfPalindrome(String s, int left, int right, List<String> list) {
		while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
			list.add(s.substring(left, right + 1));
			left--;
			right++;
		}
	}

	// 4. Given two strings word1 and word2, return the minimum number of operations
	// required
//		to convert word1 to word2. 
//You have the following three operations permitted on a word:
//	Insert a character, Delete a character, Replace a character
//Input:   str1 = “zwcmqpow”, str2 = “zwtcmqpow”
//Output:  1
//Explanation: We can convert str1 into str2 by inserting a ‘t’.

	void editDistance(String word1, String word2) {
		int[][] dp = new int[word1.length() + 1][word2.length() + 1];

		System.out.println(minDis(word1, word2, word1.length(), word2.length(), dp));

	}

	public int minDis(String s1, String s2, int n, int m, int[][] dp) {
		System.out.println("Strings to be compared " + s1.substring(0, n) + " :" + s2.substring(0, m));

		// If any String is empty,
		// return the remaining characters of the other String
		if (n == 0)
			return m;
		if (m == 0)
			return n;

		// To check if the recursive tree
		// for given n & m has already been executed
		if (dp[n][m] != 0)
			return dp[n][m];

		// If characters are equal, execute
		// recursive function for n-1, m-1
		if (s1.charAt(n - 1) == s2.charAt(m - 1)) {
			return dp[n][m] = minDis(s1, s2, n - 1, m - 1, dp);
		}
		// If characters are not equal, we need to
		// find the minimum cost out of all 3 operations.
		else {
			int insert, del, replace; // temp variables

			insert = minDis(s1, s2, n, m - 1, dp);
			del = minDis(s1, s2, n - 1, m, dp);
			replace = minDis(s1, s2, n - 1, m - 1, dp);
			return dp[n][m] = 1 + Math.min(insert, Math.min(del, replace));
		}
	}

//	https://leetcode.com/problems/basic-calculator
	public int calculate(String s) {
		Stack<Integer> operators = new Stack<>();
		Stack<Character> operands = new Stack<>();
		int result = 0;
		int i = 0;

		while (i < s.length()) {
			char c = s.charAt(i);
			if (c == ' ') {
				i++;
				continue;
			} else if (c == '(') {
				operands.push(c);
				i++;
				continue;
			} else if (Character.isDigit(c)) {
				int num = 0;
				// To handle double digits
				while (i < s.length() && Character.isDigit(s.charAt(i))) {
					num = num * 10 + s.charAt(i) - '0';
					i++;
				}
				i--;
				operators.push(num);
			} else if (c == '+' || c == '-') {
				if (!operands.isEmpty() && (operands.peek() == '+' || operands.peek() == '-')) {
					performOperation(operators, operands.pop());
				}
				operands.push(c);
			} else if (c == ')') {
				while (operands.peek() != '(') {
					char operand = operands.pop();
					performOperation(operators, operand);
				}
				operands.pop();
			}
			i++;

		}
		while (!operands.isEmpty()) {
			char operand = operands.pop();
			performOperation(operators, operand);
		}
		return operators.pop();
	}

	public void performOperation(Stack<Integer> operators, char operand) {
		if (operand != ' ') {
			int num = 0;
			int right = operators.pop();
			int left = operators.pop();
			if (operand == '+')
				num = left + right;
			else
				num = left - right;
			operators.push(num);
		}
	}

//    1. Given a string s, remove duplicate letters so that every letter appears once and only once. 
//    You must make sure your result is the smallest in lexicographical order among all results.
//Input: s = "cbacdcbc"
//Output: "acdb"
	// logic here is
	// compare curr and last added element
	// if last added element is lesser than curr , append curr to it as this string
	// will be smallest lexicographical
	// else if , curr is lesser than last added & last added is present later too ,
	// it can be added later
	// so remove last added & check again with second last added
	// if element is not occurring again, just add it
	public String removeDuplicateLetters(String s) {
		int[] alpha = new int[26];
		HashMap<Character, Integer> map = new HashMap<>();
		Stack<Character> stack = new Stack<>();

		// Store the last Index of the character.
		for (int i = 0; i < s.length(); i++)
			map.put(s.charAt(i), i);

		// TRAVERSE EACH CHARACTER
		for (int i = 0; i < s.length(); i++) {
			char curr = s.charAt(i);

			// IF ALREADY ADDED, CONTINUE
			if (alpha[curr - 'a'] == 1)
				continue;

			// IF WE CAN POP THE PEEK BECAUSE IN NEXT TRAVERSAL I CAN ADD THIS CHARACTER
			// BY USING IT'S LAST INDEX.
			while (!stack.isEmpty() && curr < stack.peek() && i < map.get(stack.peek())) {
				// ONCE I POP I HAVE TO CHANGE THE ALPHA ARRAY TOO.
				alpha[stack.pop() - 'a'] = 0;
			} // while loop closed

			stack.push(curr);
			alpha[curr - 'a'] = 1;
		} // for loop closed

		StringBuilder sb = new StringBuilder();
		while (!stack.isEmpty())
			sb.append(stack.pop());
		return sb.reverse().toString();

	}// function closed

	//
	public int compress2(char[] chars) {
		char ch = chars[0];
		int count = 1;
		int idx = 1;
		int i = 1;
		while (i < chars.length) {
			while (i < chars.length && chars[i] == ch) {
				count++;
				i++;
			}
			if (i < chars.length)
				ch = chars[i];
			if (count > 1) {
				for (char c : Integer.valueOf(count).toString().toCharArray()) {
					chars[idx] = c;
					idx++;
				}
			}
			if (i < chars.length) {
				chars[idx] = chars[i];
				count = 1;
				idx++;
			}
			i++;
		}
		return idx;

	}

//	TC: O(n)
//	SC: O(n)
//    2. Given an array of characters chars, compress it using the following algorithm:
//
//Begin with an empty string s. For each group of consecutive repeating characters in chars:
//If the group's length is 1, append the character to s. Otherwise, append the character followed
//	by the group's length. The compressed string s should not be returned separately, but instead,
//	be stored in the input character array chars. Note that group lengths that are 10 or longer will be 
//	split into multiple characters in chars. After you are done modifying the input array,
//	return the new length of the array. You must write an algorithm that uses only constant extra space.
//Input: chars = ["a","a","b","b","c","c","c"]
//Output: Return 6, and the first 6 characters of the input array should be: ["a","2","b","2","c","3"]
//Explanation: The groups are "aa", "bb", and "ccc". This compresses to "a2b2c3".

	public int compress(char[] chars) {
		if (chars.length == 1)
			return 1;

		int counter = 1;
		int resultIdx = 0;

		for (int i = 0; i < chars.length; i++) {
			while (i + 1 < chars.length && chars[i] == chars[i + 1]) {
				counter++;
				i++;
			}
			chars[resultIdx++] = chars[i];
			if (counter != 1) {
				// Nice hack here. say the number is 12 .
				// we split into a char array , now array has 2 elements
				// 1 & 2 . so it becomes a,1,2 as expected in question.
				// Alternate way would have been to divide the num by 10 and keep adding the
				// quotient and last remainder , say 12 % 10 => 1 ; 2 % 10 -> 0 Quotient but
				// remainder 2
//				so 1,2
				for (char c : Integer.toString(counter).toCharArray())
					chars[resultIdx++] = c;
				counter = 1;
			}
		}
		return resultIdx;

	}

//    3. Given two strings s and t, return true if s is a subsequence of t, or false otherwise.
//    		A subsequence of a string is a new string that is formed from the original string
//    		by deleting some (can be none) of the characters without disturbing the relative positions 
//    		of the remaining characters. (i.e., "ace" is a subsequence of "abcde" while "aec" is not).
//Input: s = "abc", t = "ahbgdc"
//Output: true
	public boolean isSubsequence(String s, String t) {
		int slen = s.length();
		int tlen = t.length();
		if (slen > tlen)
			return false;
		int i = 0;
		int j = 0;

		while (i < slen && j < tlen) {
			if (s.charAt(i) == t.charAt(j)) {
				i++;
				j++;
			} else {
				j++;
			}
		}
		// Meaning we have traversed entire s string
		// Meaning the entire string is preset in t
		// Becz we only traverse in case of a match
		return i == slen;
	}
	// LCS to be added later
	// 4. 4. Given two strings text1 and text2, return the length of their longest
	// common subsequence. If there is no common subsequence, return 0.
//			A subsequence of a string is a new string generated from the original string with some characters (can be none) deleted without changing the relative order of the remaining characters.
//			For example, "ace" is a subsequence of "abcde".
//			A common subsequence of two strings is a subsequence that is common to both strings.
//			Input: text1 = "abcde", text2 = "ace" 
//			Output: 3  
//			Explanation: The longest common subsequence is "ace" and its length is 3.

	// Logic is ; say you have text1 and text2
	// if both chars at i ,j indexes of both the inputs match, you increment maxlen
	// and you move on
	// if they done, then either you check for next in text2 or you check for next
	// in text1 if they match
	public int longestCommonSubsequence(String text1, String text2) {
		int t1Len = text1.length();
		int t2Len = text2.length();
		int[][] dp = new int[t1Len][t2Len];
		for (int i = 0; i < t1Len; i++) {
			for (int j = 0; j < t2Len; j++) {
				dp[i][j] = -1;
			}
		}
		return helperLCS(text1, text2, 0, 0, dp);
	}

	public int helperLCS(String text1, String text2, int i, int j, int[][] dp) {
		if (i >= text1.length() || j >= text2.length())
			return 0;
		if (dp[i][j] != -1)
			return dp[i][j];
		if (text1.charAt(i) == text2.charAt(j))
			dp[i][j] = 1 + helperLCS(text1, text2, i + 1, j + 1, dp);
		else
			dp[i][j] = Math.max(helperLCS(text1, text2, i + 1, j, dp), helperLCS(text1, text2, i, j + 1, dp));
		return dp[i][j];
	}

//    5. Given a string s, find the length of the longest substring without repeating characters.
//Input: s = "pwwkew"
//Output: 3
//Explanation: The answer is "wke", with the length of 3.

	public int lengthOfLongestSubstring(String s) {
		// Char , Index store
		HashMap<Character, Integer> map = new HashMap<>();
		// Sliding window problem
		// we neeed a max size window with no repeating chars inside it
		// Logic is , scan the array and keep adding the element:index in the map
		// If element exists in the map and its index falls in the curr window
		// we need to reset the startIdx of cur window
		int maxLen = 0;
		int left = 0;
		int right = 0;

		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			if (map.containsKey(ch)) {
				int idx = map.get(ch);
				// Indicates the element is inside current window
				if (idx >= left && idx < right) {
					// Now the new window begins from the next position of dup char
					// so we trim of prev dup and consider the curr char in this new window
					// eg dvdf -> cur window (d,v) ; we move next
					// we encounter d again , we shift left by 1 , so curr window becomes (vd)
					// then we get the last index -> window becomes vdf
					left = idx + 1;
				}
			}
			map.put(ch, i);
			right++;
			maxLen = Math.max(maxLen, right - left);
		}
		return maxLen;

	}
//    6. Given two strings s and t, return true if t is an anagram of s, and false otherwise. 
//	An Anagram is a word or phrase formed by rearranging the letters of a different word or phrase, 
//	typically using all the original letters exactly once. Input consists of lower case letter only.
//Input: s = "anagram", t = "nagaram"
//Output: true
//
//Solution:

	public boolean isAnagram(String s, String t) {
		int[] alphabet = new int[26];
		int m = s.length();
		int n = t.length();
		if (m != n)
			return false;
		for (int i = 0; i < m; i++)
			alphabet[s.charAt(i) - 'a']++;
		for (int i = 0; i < n; i++)
			alphabet[t.charAt(i) - 'a']--;
		for (int i : alphabet)
			if (i != 0)
				return false;
		return true;
	}
//TC: O(max(m,n)) where m,n is the length of string s and t respectively.
//SC: O(1) bcoz array size is constant.

}
