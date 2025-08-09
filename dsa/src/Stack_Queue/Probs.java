package Stack_Queue;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Stack;

public class Probs {
//    1. Given a string s containing just the characters '(', ')', '{', '}', '[' and ']', 
//	determine if the input string is valid. 
//
//Input: s = "()[]{}"
//Output: true
//
//Input: s = "(]"
//Output: false

	public boolean isValid(String s) {

		// Create a new stack to store the characters.
		Stack<Character> stack = new Stack();
		// convert string into char array and access the characters using for each loop.
		for (char ch : s.toCharArray()) {
			// check ch
			switch (ch) {
			// open bracket then push it in stack.
			// close bracket then pop the item and compare.
			case '(':
			case '{':
			case '[':
				stack.push(ch);
				break;
			case ')':
				if (stack.isEmpty() || stack.pop() != '(')

				// if the stack is empty then it means string have no open bracket.
				// hence it is invalid.
				{
					return false;
				}
				break;
			case '}':
				if (stack.isEmpty() || stack.pop() != '{') {
					return false;
				}
				break;
			case ']':
				if (stack.isEmpty() || stack.pop() != '[') {
					return false;
				}
				break;
			}// switch closed
		} // for closed

		// After the loop we have to check one more condition.
		// return true only if the stack is empty.
		// if stack is not empty that means we have unused brackets.

		return stack.isEmpty();

	}// function closed

//TC: O(n)
//SC: O(n)

//2. You are given a string s consisting of lowercase English letters.
//A duplicate removal consists of choosing two adjacent and equal letters and removing them.
//We repeatedly make duplicate removals on s until we no longer can. Return the final string after all
//such duplicate removals have been made. It can be proven that the answer is unique.
//Input: s = "abbaca"
//Output: "ca"

	public static String removeDuplicates(String s) {
		Stack<Character> st = new Stack<>();
		int i = 0;
		while (i < s.length()) {
			if (!st.isEmpty() && s.charAt(i) == st.peek()) {
				st.pop();
			} else {
				st.push(s.charAt(i));
			}
			i++;
		}
		StringBuilder sb = new StringBuilder();
		while (!st.isEmpty()) {
			sb.append(st.pop());
		}
		return sb.reverse().toString();
	}

//    3. Given an encoded string, return its decoded string. The encoding rule is: 
//    	k[encoded_string], where the encoded_string inside the square brackets is being repeated exactly
//    	k times. Note that k is guaranteed to be a positive integer.
//Input: s = "3[a]2[bc]"
//Output: "aaabcbc"
//
//Input: s = "3[a2[c]]"
//Output: "accaccacc"
	public String decodeString(String s) {
		Stack<Integer> intStack = new Stack<>();
		Stack<String> charStack = new Stack<>();

		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			if (Character.isDigit(ch)) {
				int num = 0;
				// for >9 digits
				while (Character.isDigit(ch)) {
					num = num * 10 + ch - '0';
					ch = s.charAt(++i);
				}
				intStack.push(num);
				i--;
			} else if (ch == ']') {
				String str = "";
				while (!charStack.isEmpty() && !charStack.peek().equals("[")) {
					str = charStack.pop() + str;
				}
				// remove [ from stack
				charStack.pop();
				int count = intStack.pop();
				String str2 = "";
				while (count > 0) {
					str2 = str2 + str;
					count--;
				}
				charStack.push(str2);
			} else {
				charStack.push(ch + "");
			}
		}
		String result = "";
		while (!charStack.isEmpty()) {
			result = charStack.pop() + result;
		}
		return result;
	}

	public String decodeString_ranjan(String s) {
		String res = "";
		Stack<Integer> countStack = new Stack<>();
		Stack<String> resStack = new Stack<>();
		int idx = 0;
		while (idx < s.length()) {
			if (Character.isDigit(s.charAt(idx))) {
				int count = 0;
				while (Character.isDigit(s.charAt(idx))) {
					count = 10 * count + (s.charAt(idx) - '0');
					idx++;
				} // while closed
				countStack.push(count);
			}

			else if (s.charAt(idx) == '[') {
				resStack.push(res);
				res = "";
				idx++;
			} // else if closed
			else if (s.charAt(idx) == ']') {
				StringBuilder temp = new StringBuilder(resStack.pop());
				int repeatTimes = countStack.pop();
				for (int i = 0; i < repeatTimes; i++) {
					temp.append(res);
				}
				res = temp.toString();
				idx++;
			} // else if closed
			else {
				res += s.charAt(idx++);
			}
		}
		return res;
	}// function closed

//    4. Given an array, print the Next Greater Element (NGE) for every element.
//Input: arr[] = [4,5,2,25]
//Output: 4->5, 5->25, 2->25, 25-> -1
//	public int[] nextGreaterElementI(int[] nums1, int[] nums2) {
//		HashMap<Integer, Integer> map = new HashMap<>();
//		for (int i = 0; i < nums1.length; i++) {
//			map.put(nums1[i], i);
//		}
//		int result[] = new int[nums2.length];
//		Arrays.fill(result, -1);
//
//		Stack<Integer> st = new Stack<>();
//		for (int i = nums2.length - 1; i >= 0; i--) {
//			// Start from last. Maintain descending order in stack
//			// If curNum is greater than stack's peek /
//			// All the elements to the left side will never have nge present in stack
//			// So remove all such elements from stack
//			// and push curr element in stack
//			while (!st.isEmpty() && nums2[i] > st.peek()) {
//				st.pop();
//			}
//			// If curr element is lesser than stack's peek. the peek is the nge
//			if (!st.isEmpty() && st.peek() > nums2[i]) {
//				if (map.containsKey(nums2[i]))
//					nums1[map.get(nums2[i])] = st.peek();
//			}
//			st.push(nums2[i]);
//		}
//
//		return result;
//	}

	public int[] nextGreaterElements(int[] input) {
		int idx = 0;
//		int maxForLast = -1;
		Stack<Integer> st = new Stack<>();
		int[] result = new int[input.length];
		Arrays.fill(result, -1);
		st.push(input[0]);
		for (int i = 1; i < input.length; i++) {
			if (input[i] > st.peek()) {
				st.pop();
				st.push(input[i]);
				while (idx < i) {
					result[idx] = input[i];
					idx++;
				}
			}
		}
		return result;
	}

//5. Find the maximum nesting depth of the parentheses.
//Input: s = "(1+(2*3)+((8)/4))+1"
//Output: 3
//Explanation: Digit 8 is inside of 3 nested parentheses in the string.

	public int maxDepth(String s) {
		int max = 0;
		int count = 0;
		Stack<Character> st = new Stack<>();
		for (char ch : s.toCharArray()) {
			if (ch == '(')
				st.push('(');
			else if (ch == ')')
				st.pop();
			max = Math.max(max, st.size());
		}
		return max;
	}

//1. Given a set of intervals, print all non-overlapping intervals after merging the overlapping intervals.
//Input:  {1, 5}, {2, 3}, {4, 6}, {7, 8}, {8, 10}, {12, 15}
//Output: Intervals after merging overlapping intervals are {1, 6}, {7, 10}, {12, 15}.
	public int[][] merge(int[][] intervals) {
		int resultIdx = 0;
		Arrays.sort(intervals, Comparator.comparingInt(a -> a[0]));
		int[][] temp = new int[intervals.length][intervals[0].length];
		int[] curInterval = intervals[0];
		for (int i = 1; i < intervals.length; i++) {
			// Next intervals beginning > currInterval ending
			if (intervals[i][0] > curInterval[1]) {
				temp[resultIdx++] = curInterval;
				curInterval = intervals[i];
			}
			// Next intervals end > curInterval end
			else if (intervals[i][1] > curInterval[1]) {
				curInterval[1] = intervals[i][1];
			}

		}
		temp[resultIdx] = curInterval;

		int[][] result = new int[resultIdx + 1][intervals[0].length];
		for (int i = 0; i <= resultIdx; i++) {
			result[i] = temp[i];
		}
		return result;
	}

	public int[][] merge_usingStack(int[][] intervals) {
		Arrays.sort(intervals, Comparator.comparingInt(a -> a[0]));
		Stack<int[]> st = new Stack<>();
		st.push(intervals[0]);
		for (int i = 1; i < intervals.length; i++) {
			// Next intervals beginning > currInterval ending
			if (!st.isEmpty() && intervals[i][0] > st.peek()[1]) {
				st.push(intervals[i]);
			}
			// Next intervals end > curInterval end
			else if (intervals[i][1] > st.peek()[1]) {
				int[] overlapping = st.pop();
				overlapping[1] = intervals[i][1];
				st.push(overlapping);
			}
		}
		int[][] result = new int[st.size()][2];
		int i = 0;

		while (!st.isEmpty())
			result[i++] = st.pop();
		return result;
	}

//2. Write code to evaluate a given postfix expression efficiently.
//For example,
//82/ will evaluate to 4 (8/2)
//138*+ will evaluate to 25 (1+8*3)
//545*+5/ will evaluate to 5 ((5+4*5)/5)

	public static int evalPostfix(String exp) {
		// base case
		if (exp == null || exp.length() == 0) {
			throw new IllegalArgumentException("Invalid expression");
		}
		// create an empty stack
		Stack<Integer> stack = new Stack<>();

		// traverse the given expression
		for (char c : exp.toCharArray()) {
			// if the current character is an operand, push it into the stack
			if (Character.isDigit(c)) {
				stack.push(c - '0');
			}
			// if the current character is an operator
			else {
				// remove the top two elements from the stack
				int x = stack.pop();
				int y = stack.pop();

				// evaluate the expression 'x op y', and push the
				// result back to the stack
				if (c == '+') {
					stack.push(y + x);
				} else if (c == '-') {
					stack.push(y - x);
				} else if (c == '*') {
					stack.push(y * x);
				} else if (c == '/') {
					stack.push(y / x);
				}
			}
		}

		// At this point, the stack is left with only one element, i.e.,
		// expression result
		return stack.pop();
	}

	// Infix postfix is pending
//    4. Given two strings s and t, return true if they are equal when both are typed into empty text editors.
//    		'#' means a backspace character.
//Note that after backspacing an empty text, the text will continue empty.
//
//Input: s = "ab#c", t = "ad#c"
//Output: true
//Explanation: Both s and t become "ac".
	public boolean backspaceCompare(String s, String t) {

		Stack<Character> sStack = new Stack<>();
		Stack<Character> tStack = new Stack<>();

		int i = 0;
		int j = 0;

		while (i < s.length()) {
			if (s.charAt(i) == '#' && !sStack.isEmpty())
				sStack.pop();
			else if (s.charAt(i) != '#')
				sStack.push(s.charAt(i));
			i++;
		}
		while (j < t.length()) {
			if (t.charAt(j) == '#' && !tStack.isEmpty())
				tStack.pop();
			else if (t.charAt(j) != '#')
				tStack.push(t.charAt(j));
			j++;
		}
		if (sStack.size() != tStack.size())
			return false;
		while (!sStack.isEmpty() && !tStack.isEmpty()) {
			if (sStack.pop() != tStack.pop())
				return false;
		}

		return true;
	}

//	5.Design a stack that returns the minimum element in constant time.
	class MinStack {
		Stack<Integer> st;// main stack to store elements
		Stack<Integer> min;// auxiliary stack to store minimum elements

		public MinStack() {
			st = new Stack<>();
			min = new Stack<>();
		}

		// Inserts a given element on top of the stack
		public void push(int val) {
			// push the given element into the min stack
			// if it is less than the current minimum
			if (!min.isEmpty() && val > min.peek()) {
				min.push(min.peek());
			} else {
				min.push(val);
			}
			// push the given element into the main stack
			st.push(val);

		}

		public void pop() {
			st.pop();
			min.pop();
		}

		public int top() {
			return st.peek();
		}

		public int getMin() {
			return min.peek();
		}
	}
}