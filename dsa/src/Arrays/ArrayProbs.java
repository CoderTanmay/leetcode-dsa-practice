package Arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class ArrayProbs {
	static void printArr(int[] arr) {
		Arrays.stream(arr).forEach(number -> System.out.print(number + " "));
	}

//	1.	Given a sorted array A (sorted in ascending order),
//	having N integers, find if there exists any pair of elements (A[i], A[j])
//	such that their sum is equal to X.
//	For Example: A[] = {10, 20, 35, 50, 75, 80} and the value of X = 110

	public static int isPairSum(int arr[], int X) {

		if (arr.length == 0) {
			System.out.println("Empty array");
			return -1;
		}

		int i = 0;
		int j = arr.length - 1;

		while (i != j) {
			int sum = arr[i] + arr[j];
			if (sum == X) {
				System.out.println("Sum found for pair i:j => " + i + ":" + j);
				return 1;
			}
			// If sum of elements at current
			// pointers is more, we move towards
			// lower values by doing j--;
			else if (sum > X)
				j--;
			else
				i++;
		}
		System.out.println("No Sum found");
		return -1;

	}

//	2.	Given an array of distinct elements.
//	The task is to find triplets in the array whose sum is zero.
//	Examples: Input: arr[] = {0, -1, 2, -3, 1}
//	Output: (0 -1 1), (2 -3 1) => [-3, -1, 0, 1, 2]
//	Explanation: The triplets with zero sum are 0 + -1 + 1 = 0 and 2 + -3 + 1 = 0  
// =>
	static void findTriplets(int arr[], int n) {
		Arrays.sort(arr);
		for (int i = n - 1; i > 0; i--) {
			int target = arr[i];
			int j = 0;
			int k = i - 1;
			while (j < k) {
				int sum = arr[j] + arr[k];
				if (sum + target == 0) {
					System.out.println("Triplet found for values " + arr[i] + "=>" + arr[j] + "," + arr[k]);
					break;
				} else if (sum > target)
					k--;
				else
					j++;
			}

		}
	}

//**NICE PROBLEM**
//	https://leetcode.com/problems/3sum/
	public static List<List<Integer>> threeSum(int[] nums) {

		List<List<Integer>> result = new ArrayList<List<Integer>>();
		Arrays.sort(nums);

		for (int i = 0; i < nums.length; i++) {

			int target = 0 - nums[i];
			int k = nums.length - 1;
			int j = i + 1;
			while (j < k) {
				int sum = nums[j] + nums[k];
				if (sum == target) {
					List<Integer> curList = new ArrayList<>();
					curList.add(nums[i]);
					curList.add(nums[j]);
					curList.add(nums[k]);
					result.add(curList);
					// To SKIP duplicates
					while (j < k && nums[j] == nums[j + 1])
						j++;
					while (k > j && nums[k] == nums[k - 1])
						k--;
					j++;
					k--;

				} else if (sum > target)
					k--;
				else
					j++;
			}
			// To avoid calculating for same targets.
			// Recalculating for same target will lead to duplicates
			while (i < nums.length - 1 && nums[i] == nums[i + 1])
				i++;
		}
		// Alternate approach to create set of lists
		// for (List<Integer> list : setOfLists) {
		// result.add(list);
		// }
		return result;

	}

//	3.	Given a sorted array, remove all duplicates
//	and return the length of the modified array solution.
//			Examples: nums = {1, 1, 2, 2, 2, 3, 4, 4}; Output: 4

	static int removeDuplicates(int[] nums) {
		int pointer = 1;
		for (int i = 0; i < nums.length - 1; i++) {
			if (nums[i] != nums[i + 1]) {
				nums[pointer] = nums[i + 1];
				pointer++;
			}
		}
		for (int i = 0; i < pointer; i++) {
			System.out.println(nums[i]);
		}
		System.out.println("Length of non-duplicate elements is :" + pointer);
		return pointer;
	}

//	4.	Given an array of integers, move all the zeros to the end of the array 
//	while maintaining the relative order of the other elements. 
//	Input: Arr[]={10,23,0,53,0,21,0}
//	Output: Arr[]={10,23,53,21,0,0,0}

	public static void moveZeroes(int[] nums) {
		int pointer = 0;
		for (int i = 0; i < nums.length; i++) {
			// Traverse the array. If element encountered is
			// non-zero, then replace the element at index 'count'
			// with this element
			if (nums[i] != 0) {
				nums[pointer] = nums[i];
				pointer++;
			}
		}
		for (int i = 0; i < pointer; i++) {
			System.out.println(nums[i]);
		}
	}

//	5.	Given an array of integers, you have to find three numbers such that 
//	the sum of two elements equals the third element.
//	Input : {5, 32, 1, 7, 10, 50, 19, 21, 2}
//	Output : 21, 2, 19

	public static void findTriplets(int[] nums) {
		Arrays.sort(nums);
		boolean found = false;
		for (int i = nums.length - 1; i > 0; i--) {
			int target = nums[i];
			int j = 0;
			int k = i - 1;
			while (j < k) {
				int sum = nums[j] + nums[k];
				if (sum == target) {
					found = true;
					System.out.println("Triplets found for : " + nums[i] + "=>" + nums[j] + "," + nums[k]);
					break;
				} else if (sum < target)
					j++;
				else
					k--;
			}
		}
		if (!found)
			System.out.println("No triplets found");

	}

//	1.	Given an array prices[] of length N, representing the prices of the stocks on different days, 
//	the task is to find the maximum profit possible for buying and selling the stocks on different days
//	using transactions where at most one transaction is allowed.
//	Note: Stock must be bought before being sold.
//
//	Input: prices[] = {7, 1, 5, 3, 6, 4]
//	Output: 5
//	Explanation:
//	The lowest price of the stock is on the 2nd day, i.e. price = 1. 
//	Starting from the 2nd day, the highest price of the stock is witnessed on the 5th day,
//	i.e. price = 6. 
//	Therefore, maximum possible profit = 6 – 1 = 5.

	static int maxProfit(int prices[]) {
		int buyPrice = prices[0];
		int profit = 0;

		for (int i = 1; i < prices.length; i++) {
			int curPrice = prices[i];
			buyPrice = Math.min(curPrice, buyPrice);
			profit = Math.max(curPrice - buyPrice, profit);
		}

		return profit;
	}

//	2.	Given a list containing future prediction of share prices, 
//	find the maximum profit earned by buying and selling shares any number of times with the constraint,
//	a new transaction can only start after the previous transaction is complete,
//	i.e., we can only hold at most one share at a time.
//
//	For example: 
//
//	Stock Prices: {1, 5, 2, 3, 7, 6, 4, 5}
//	 
//	Total profit earned is 10
//	 
//	Buy on day 1 and sell on day 2
//	Buy on day 3 and sell on day 5
//	Buy on day 7 and sell on day 8

	public static int findMaxProfit(int[] price) {
//		int buyPrice = price[0];
//		int maxProfit = 0;
//		for (int i = 1; i < price.length - 1; i++) {
//			int curPrice = price[i];
//			int nextDayPrice = price[i + 1];
//			int maxPriceBetween = Math.max(nextDayPrice, curPrice);
//			if (curPrice < buyPrice)
//				buyPrice = curPrice;
//			else if (maxPriceBetween > buyPrice) {
//				System.out.println("Profit booked for : " + maxPriceBetween + "-" + buyPrice);
//				maxProfit = maxProfit + (maxPriceBetween - buyPrice);
//				buyPrice = maxPriceBetween;
//			}
//		}
//		if (buyPrice < price[price.length - 1]) {
//			System.out.println("Profit booked for : " + price[price.length - 1] + "-" + buyPrice);
//			maxProfit = maxProfit + (price[price.length - 1] - buyPrice);
//		}
//		System.out.println(maxProfit);
//		return maxProfit;

		// Logic is , when u get a lesser value than prev value,
		// make it the buying price. Move on to next value
		// Now Check if the cur value is greater than local minimum
		// If yes, verify if its greater than its next too
		// This gurantees today's the best time to sell as buying price is lesser than
		// today's price
		// and today's price is greater than tomorrows price.
		// So you can sell today and buy again tomorrow.
		int j = 0;
		int profit = 0;
		for (int i = 1; i < price.length; i++) {
			// Check if cur value is lesser than prev value.
			// If yes, set cur value to be the local minimum (meaning minimum val in current
			// series).
			if (price[i] < price[i - 1]) {
				j = i;
			}
			// sell shares if the current element is the peak,
			// i.e., (`previous <= current > next`)
			// For last value in arr, just check previous <= current
			// Need to check the next value, as the next val can be greater than curr
			// in that case, we should not sell at current price
			if (price[i] > price[i - 1] && (i + 1 == price.length || price[i] > price[i + 1])) {
				System.out.println("Bought on " + (j + 1) + " at price :" + price[j] + " and sold on " + (i + 1)
						+ " at price " + price[i]);
				profit = profit + price[i] - price[j];
			}
		}
		System.out.println("total profit is " + profit);
		return profit;
	}

// 3. Given an unsorted array of integers, find a subarray that adds to a given number.
//	If there is more than one subarray with the sum of the given number, print any of them.
//	Examples:  
//	Input: arr[] = {1, 4, 20, 3, 10, 5}, sum = 33
//	Output: Sum found between indexes 2 and 4
//	Explanation: Sum of elements between indices
//	2 and 4 is 20 + 3 + 10 = 33

//	Q) if the array contains negative nos will this solution work?
	public static void subArraySum(int[] arr, int sum) {
//		// Map contains sum(until that index),idx
//		HashMap<Integer, Integer> map = new HashMap<>();
//		int curSum = 0;
//		for (int i = 0; i < arr.length; i++) {
//			curSum = curSum + arr[i];
//			if (map.containsKey(curSum - sum)) {
//				int startIdx = map.get(curSum - sum) + 1;
//				int endIdx = i;
//				System.out.println("Sum found for subarray");
//				for (int j = startIdx; j <= endIdx; j++) {
//					System.out.print(arr[j] + ",");
//				}
//			} else {
//				map.put(curSum, i);
//			}
//		}
		// cur_sum to keep track of cumulative sum till that
		// point
		int cur_sum = 0;
		int start = 0;
		int end = -1;
		HashMap<Integer, Integer> hashMap = new HashMap<>();

		for (int i = 0; i < arr.length; i++) {
			cur_sum = cur_sum + arr[i];
			// check whether cur_sum - sum = 0, if 0 it
			// means the sub array is starting from index 0-
			// so stop
			if (cur_sum - sum == 0) {
				start = 0;
				end = i;
				break;
			}
			// if hashMap already has the value, means we
			// already
			// have subarray with the sum - so stop
			if (hashMap.containsKey(cur_sum - sum)) {
				start = hashMap.get(cur_sum - sum) + 1;
				end = i;
				break;
			}
			// if value is not present then add to hashmap
			hashMap.put(cur_sum, i);
		}
		// if end is -1 : means we have reached end without
		// the sum
		if (end == -1) {
			System.out.println("No subarray with given sum exists");
		} else {
			System.out.println("Sum found between indexes " + start + " to " + end);
		}
	}

//	4.	Given an array containing only 0s and 1s, 
//	find the largest subarray which contains equal no of 0s and 1s.
//	Input: arr[] = {0, 0, 1, 1, 0}
//	Input: arr[] = {-1, -1, 1, 1,-1}
//	-1,-2,-1,0,-1
//	Output: 0 to 3 Or 1 to 4

	// Returns largest subarray with
	// equal number of 0s and 1s
	static int maxLen(int arr[]) {
		int n = arr.length;
		int maxSubArrLen = 0;
		int startIdx = 0;
		int endIdx = -1;
		// Will contain sum,idx mapping
		HashMap<Integer, Integer> map = new HashMap<>();
		// Replace 0's with -1 to make things easier for sum 0;
		for (int i = 0; i < n; i++) {
			arr[i] = arr[i] == 0 ? -1 : 1;
		}
		int sum = 0;
		for (int i = 0; i < n; i++) {
			// Equal nums of 0's and 1's can occur in 2 cases
//			1. When the cummulative sum is 0.
//			2. When the sum is repeated
			// Lets say sum upto idx 2 is -1 & sum upto idx 7 is -1
			// This means elements from idx 3 to 7 add upto ZERO
			sum = sum + arr[i];
			if (sum == 0) {
				endIdx = i;
				maxSubArrLen = Math.max(maxSubArrLen, i + 1);
			} else if (map.containsKey(sum)) {
				startIdx = map.get(sum) + 1;
				endIdx = i;
				maxSubArrLen = Math.max(maxSubArrLen, i - map.get(sum));
				System.out.println("SubArray with equal 0's and 1's are with idx " + startIdx + "," + endIdx);
			} else {
				map.put(sum, i);
			}
		}
		System.out.println("maxSubArrLen = " + maxSubArrLen);
		return maxSubArrLen;
	}

//	5.	Given an integer array arr[], the task is to find the length of the longest subarray with an equal number of odd and even elements.
//	Input: arr[] = {1, 2, 1, 2}
//	Output: 4 
//	Explanation: 
//	Subarrays in the given array are – 
//	{{1}, {1, 2}, {1, 2, 1}, {1, 2, 1, 2}, {2}, {2, 1}, {2, 1, 2}, {1}, {1, 2}, {2}} 
//	where the length of the longest subarray with an equal number of even and odd elements 
//	is 4 – {1, 2, 1, 2}
//
	static int maxSubarrayLength(int[] A) {
		// Initialize variable to store result
		int maxLen = 0;

		// Initialize variable to store sum
		int curr_sum = 0;

		// Create an empty map to store
		// index of the sum
		HashMap<Integer, Integer> hash = new HashMap<Integer, Integer>();
		int N = A.length;
		// Loop through the array
		for (int i = 0; i < N; i++) {
			if (A[i] % 2 == 0)
				curr_sum -= 1;
			else
				curr_sum += 1;

			// Check if number of even and
			// odd elements are equal
			if (curr_sum == 0)
				maxLen = Math.max(maxLen, i + 1);

			// If curr_sum already exists in map
			// we have a subarray with 0 sum, i.e,
			// equal number of odd and even number

			if (hash.containsKey(curr_sum))
				maxLen = Math.max(maxLen, i - hash.get(curr_sum));
			// Store the index of the sum
			else {
				hash.put(curr_sum, i);
			}
		}
		return maxLen;
	}

//	1.	Given an array containing only 0’s, 1’s, and 2’s, sort it in linear time 
//	and using constant space.
// https://leetcode.com/problems/sort-colors/
	// Idea is to have 3 pointers representing 3 segments
//	0 < start => = 0 ; start < mid => 1 ; mid <end = 2
	// So if nums[mid] == 0 -> swap with start ; & do mid++
//	( no need for start++ as it contains
//	**** Dutch National flag algorithm. *****
	public static void threeWayPartition(int[] nums) {
		int start = 0;
		int end = nums.length - 1;
		int mid = 0;
		int pivot = 1;
		while (mid <= end) {
			if (nums[mid] < pivot) {
				swap(nums, mid, start);
				start++;
				mid++;
			} else if (nums[mid] > pivot) {
				swap(nums, mid, end);
				end--;
			} else {
				mid++;
			}
		}
		Arrays.stream(nums).forEach(number -> System.out.print(number + " "));
	}

	private static void swap(int[] nums, int fromIdx, int toIdx) {
		int temp = nums[toIdx];
		nums[toIdx] = nums[fromIdx];
		nums[fromIdx] = temp;
	}

//	2.	Given two sorted arrays, X[] and Y[] of size m and n each, merge elements of X[]
//			with elements of array Y[] by maintaining the sorted order, i.e., 
//	fill X[] with the first m smallest elements and fill Y[] with remaining elements.
//	Input:
//		X[] = { 1, 4, 7, 8, 10 }
//		Y[] = { 2, 3, 9 }
//		 
//		Output:
//		X[] = { 1, 2, 3, 4, 7 }
//		Y[] = { 8, 9, 10 }

	// Logic is
//	1. Compare X with first value of Y, if greater 
//	then we need to push it into Y as Y is supposed to contain largest value.
	// We swap this value with Y , in above case it will be 4 & 2
//	X[] = { 1, 2, 7, 8, 10 } & Y[] = { 4, 3, 9 }
//	Now Y is unsorted, so we sort Y
// As only one value is unsorted in Y & rest are sorted, we check if Y[k] > Y[k + 1]
// If this fails , it indicates for us to stop sorting as all elements will be sorted anyway 
//	Y[] = { 4, 3, 9 } => first sort =>{ 3, 4, 9 } , k = 1 ; now 4 < 9 , we stop the loop
// as all elements after 4 will be sorted anyway	
//	public static void merge(int[] X, int[] Y) {
//		int i = 0;
//		while (i < X.length) {
//			if (X[i] > Y[0]) {
//				int temp = Y[0];
//				Y[0] = X[i];
//				X[i] = temp;
//				sort(Y);
//			} else {
//				i++;
//			}
//		}
//		Arrays.stream(X).forEach(number -> System.out.print(number + " "));
//		System.out.println();
//		Arrays.stream(Y).forEach(number -> System.out.print(number + " "));
//	}
//
//	private static void sort(int[] Y) {
////		 below condition gives index out of boundsException
////		for (int k = 0; k < Y.length && Y[k] > Y[k + 1]; k++) {
//		int first = Y[0];
//		int k = 0;
//		for (k = 1; k < Y.length && Y[k] < first; k++) {
//			Y[k - 1] = Y[k];
//		}
//		Y[k - 1] = first;
//	}
	public static void merge(int[] X, int[] Y) {
		int m = X.length;
		int n = Y.length;

		// Consider each element `X[i]` of array `X` and ignore the element if it is
		// already in the correct order; otherwise, swap it with the next smaller
		// element, which happens to be the first element of `Y`.
		for (int i = 0; i < m; i++) {
			// compare the current element of `X[]` with the first element of `Y[]`
			if (X[i] > Y[0]) {
				// swap `X[i]` with `Y[0]`
				int temp = X[i];
				X[i] = Y[0];
				Y[0] = temp;

				int first = Y[0];

				// move `Y[0]` to its correct position to maintain the sorted
				// order of `Y[]`. Note: `Y[1…n-1]` is already sorted
				int k;
				for (k = 1; k < n && Y[k] < first; k++) {
					Y[k - 1] = Y[k];
				}

				Y[k - 1] = first;
			}
		}
	}

//	3.	Given a schedule containing the arrival and departure time of trains in a station, 
//	find the minimum number of platforms needed to avoid delay in any train’s arrival.
//	Example: Trains arrival   = { 2.00, 2.10, 3.00, 3.20, 3.50, 5.00 }
//	Trains departure =          { 2.30, 3.40, 3.20, 4.30, 4.00, 5.20 }
//	 
//	The minimum platforms needed is 2
	public static int findMinPlatforms(double[] arrival, double[] departure) {
		// sort arrival time of trains
		Arrays.sort(arrival);

		// sort departure time of trains
		Arrays.sort(departure);

		// maintains the count of trains
		int count = 0;

		// stores minimum platforms needed
		int platforms = 0;

		// take two indices for arrival and departure time
		int i = 0, j = 0;

		// run till all trains have arrived
		while (i < arrival.length) {
			// if a train is scheduled to arrive next
			if (arrival[i] < departure[j]) {
				// increase the count of trains and update minimum
				// platforms if required
				platforms = Integer.max(platforms, ++count);

				// move the pointer to the next arrival
				i++;
			}

			// if the train is scheduled to depart next i.e.
			// `departure[j] < arrival[i]`, decrease trains' count
			// and move pointer `j` to the next departure.

			// If two trains are arriving and departing simultaneously,
			// i.e., `arrival[i] == departure[j]`, depart the train first
			else {
				count--;
				j++;
			}
		}

		return platforms;
	}

//    4.	An array contains both positive and negative numbers in random order. 
//    Rearrange the array elements so that all negative numbers appear before all positive numbers.
//	** ORDER OF ELEMENTS DOESNT MATTER**
//	Examples : 
//
//		Input: -12, 11, -13, -5, 6, -7, 5, -3, -6
//		Output: -12 -13 -5 -7 -3 -6 11 6 5
	// Function to shift all the
	// negative elements on left side
//	*Similar to dutch flag problem.But here input are of 2 types instead of 3.
//	. This is a solution using two pointer approach.
	static void shiftall(int[] arr) {
		// this var will hold the psn wherein negative val needs to be swapped.
		int start = 0;
		int end = arr.length - 1;
		while (start <= end) {
			if (arr[start] < 0)
				start++;
			else if (arr[start] > 0 && arr[end] < 0) {
				swap(arr, start, end);
				start++;
				end--;
			} else if (arr[start] > 0 && arr[end] > 0) {
				end--;
			}
		}

		Arrays.stream(arr).forEach(number -> System.out.print(number + " "));
	}

//	5.	Given an array that contains both positive and negative integers, 
//	find the product of the maximum product subarray.
//	Input: arr[] = {6, -3, -10, 0, 2}
//	Output:   180  // The subarray is {6, -3, -10}
//
	public int maxProduct(int[] nums) {
		// Track max prod upto prev index
		// Track min prod upto prev index (say max is 10 and min is -20 & current num is
		// -2)
		// so max prod including current index shud be +40 ; but if we dont track min it
		// will be 10

		int max_so_far = nums[0];
		int min_so_far = nums[0];
		int max = nums[0];

		for (int i = 1; i < nums.length; i++) {
			if (nums[i] < 0) {
				// swap max and min as negative num will flip signs..
				// meaning the min can become the max'
				int temp = max_so_far;
				max_so_far = min_so_far;
				min_so_far = temp;
			}
			max_so_far = Math.max(nums[i], nums[i] * max_so_far);
			min_so_far = Math.min(nums[i], nums[i] * min_so_far);
			max = Math.max(max, max_so_far);

		}
		return max;
	}
//	6.	Given an array arr[] of size N. The task is to find the sum of the contiguous subarray 
//	within a arr[] with the largest sum.
//	 A[]= { -2, -3, 4, -1, -2, 1, 5, -3 };
//	Maximum contiguous sum is 7
//	Starting index 2
//	Ending index 6

	static void maxSubArraySum(int a[], int size) {
		int max_so_far = Integer.MIN_VALUE, max_ending_here = 0, start = 0, end = 0, s = 0;

		for (int i = 0; i < size; i++) {
			max_ending_here += a[i];

			if (max_so_far < max_ending_here) {
				max_so_far = max_ending_here;
				start = s;
				end = i;
			}

			if (max_ending_here < 0) {
				max_ending_here = 0;
				s = i + 1;
			}
		}
		System.out.println("Maximum contiguous sum is " + max_so_far);
		System.out.println("Starting index " + start);
		System.out.println("Ending index " + end);
	}
//    1. Given an integer array nums sorted in non-decreasing order, remove the duplicates 
//	in-place such that each unique element appears only once. The relative order of the elements 
//	should be kept the same. Then return the number of unique elements in nums.
//Input: nums = [0,0,1,1,1,2,2,3,3,4]
//Output: 5, nums = [0,1,2,3,4,_,_,_,_,_]
//Explanation: Your function should return k = 5, with the first five elements of 
//			nums being 0, 1, 2, 3, and 4 respectively.
//It does not matter what you leave beyond the returned k (hence they are underscores).

	static int removeDuplicatesInplace(int[] nums) {
		int pointer = 1;
		for (int i = 1; i < nums.length; i++) {
			if (nums[i] != nums[i - 1]) {
				nums[pointer++] = nums[i];
			}
		}
		for (int i = 0; i < pointer; i++) {
			System.out.print(nums[i] + ",");
		}
		System.out.println();
		System.out.println(pointer);
		return pointer;

	}

//    2. You are given an integer array height of length n.
//	There are n vertical lines drawn such that the two endpoints of the ith line
//	are (i, 0) and (i, height[i]). Find two lines that together with the x-axis form a container, 
//	such that the container contains the most water. 
//	Return the maximum amount of water a container can store.
//Input: height = [1,8,6,2,5,4,8,3,7]
//Output: 49
	public int maxArea(int[] height) {
		int left = 0;
		int right = height.length - 1;
		int max = 0;
		while (left < right) {
			int w = right - left;
			int h = Math.min(height[left], height[right]);
			int area = h * w;
			max = Math.max(max, area);
			if (height[left] < height[right])
				left++;
			else if (height[left] > height[right])
				right--;
			else {
				left++;
				right--;
			}
		}
		return max;
	}
//	TC:	O(N), SC: O(1)

//    3. Given an integer array nums, return an array answer such that answer[i] is equal 
//    		to the product of all the elements of nums except nums[i].
//The product of any prefix or suffix of nums is guaranteed to fit in a 32-bit integer.
//You must write an algorithm that runs in O(n) time and without using the division operation.
//Input: nums = [1,2,3,4]
//Output: [24,12,8,6]
	public static int[] productExceptSelf(int[] nums) {
		// Basically we create 2 arrays. prefix and suffix
		// Product except self wud be prefix*suffix
		// why prefix suffix ? because we need to calc widout div
		// Idea is, if we have prod of prev nums(prefix arr ) and prod of after
		// nums(suffix arr)
		// we can simply multiply these to get productExceptSelf
		int len = nums.length;
		int[] prefix = new int[len];
		int[] sufix = new int[len];

		prefix[0] = 1;
		sufix[len - 1] = 1;
		for (int i = 1; i < nums.length; i++) {
			prefix[i] = prefix[i - 1] * nums[i - 1];
		}
		for (int i = len - 2; i >= 0; i--) {
			sufix[i] = sufix[i + 1] * nums[i + 1];
		}
		for (int i = 0; i < nums.length; i++) {
			nums[i] = prefix[i] * sufix[i];
		}
		printArr(nums);
		return nums;
	}

//    4. Given an array of meeting time intervals intervals where
//	intervals[i] = [starti, endi], return the minimum number of conference rooms required.
//Input: intervals = [[0,30],[5,10],[15,20]]
//Output: 2

	public int minMeetingRooms(List<List<Integer>> a) {
		Map<Integer, Integer> m = new TreeMap<>();

		for (int i = 0; i < a.size(); i++) {
			m.put(a.get(i).get(0), m.getOrDefault(a.get(i).get(0), 0) + 1);// start time
			m.put(a.get(i).get(1), m.getOrDefault(a.get(i).get(1), 0) - 1);// end time
		}

		int c = 0;
		int maxi = 0;
		for (Map.Entry<Integer, Integer> entry : m.entrySet()) {
			c += entry.getValue();
			if (c > maxi) {
				maxi = c;
			}
		}

		return maxi;
	}

//    5. Given an integer array nums of length n where all the integers of nums are in the range 
//    [1, n] and each integer appears once or twice, return an array of all the integers 
//    		that appears twice. You must write an algorithm that runs
//    		in O(n) time and uses only constant extra space.
//Input: nums = [4,3,2,7,8,2,3,1]
//Output: [2,3]
	public List<Integer> findDuplicates(int[] nums) {
		List<Integer> duplicates = new ArrayList<>();

		for (int i = 0; i < nums.length; i++) {
			int index = Math.abs(nums[i]) - 1;
			if (nums[index] < 0) {
				duplicates.add(index + 1);
			} else {
				nums[index] = -nums[index];
			}
		}

		for (int i = 0; i < nums.length; i++) {
			nums[i] = Math.abs(nums[i]);
		}

		return duplicates;
	}

//	TC: O(n)
//	SC: O(1)

//	    6. There are n buildings in a line. You are given an integer array heights of size n
//	    that represents the heights of the buildings in the line. 
//	    The ocean is to the right of the buildings. A building has an ocean view 
//	    if the building can see the ocean without obstructions. 
//	    Formally, a building has an ocean view if all the buildings to its right have a smaller height.
//	    Return a list of indices (0-indexed) of buildings that have an ocean view, 
//	    sorted in increasing order.
//	Input: heights = [4,2,3,1]
//	Output: [0,2,3]
//	Explanation: Building 1 (0-indexed) does not have an ocean view because building 2 is taller.

	public List<Integer> findBuildings(int[] a) {
		int n = a.length;
		List<Integer> ans = new ArrayList<>();
		int maxi = a[n - 1];
		ans.add(n - 1);
		for (int i = n - 2; i >= 0; i--) {
			if (a[i] > maxi) {
				maxi = a[i];
				ans.add(i);
			}
		}
		Collections.reverse(ans);
		return ans;
	}

	// Q) Element with left side smaller and right side greater
	public static int findElement(int arr[], int n) {
		int[] left = new int[n];
		int[] right = new int[n];
		left[0] = arr[0];
		right[n - 1] = arr[n - 1];

		for (int i = 1; i < n; i++) {
			if (arr[i] > left[i - 1]) {
				left[i] = arr[i];
			} else {
				left[i] = left[i - 1];
			}
		}
		// Right ith element contains the lowest element value from i+1:n
		// Left ith element contains the lowest element value from 0:i-1
		// So for element i , right[i+1] shud be higher than el[i] & left of [i-1] shud
		// be lower
		for (int i = n - 2; i >= 0; i--) {
			if (arr[i] > right[i + 1]) {
				right[i] = right[i + 1];
			} else {
				right[i] = arr[i];
			}
		}

		for (int i = 1; i < n - 1; i++) {
			if (left[i - 1] <= arr[i] && right[i + 1] >= arr[i])
				return arr[i];
		}
		return -1;
	}

//	Q)  Find Missing And Repeating
	// Approach 1 could have been to create a visited arr
	// Approach 2 could be to mark inplace , arr[element] = - arr[element]

	// Very poor solution
	static int[] findTwoElement(int arr[], int n) {
		int[] result = new int[2];
		Arrays.sort(arr);
		// Case when numbers dnt start with 1
		// that means, 1 will be the smallest number missing
		if (arr[0] != 1)
			result[1] = 1;

		for (int i = 0; i < n - 1 && (result[0] == 0 || result[1] == 0); i++) {
			// Check if next is same.. then curr is repeating
			if (arr[i] == arr[i + 1]) {
				result[0] = arr[i];
			} else if ((arr[i + 1] - arr[i]) > 1) {
				result[1] = arr[i] + 1;
			} // checks if next - cur > 1 => 21,23 => dif > 1 => missing number will be 22
		}
		// Case when numbers are consecutive and no missing no. exists
		// 1,2,3 => missing smallest positive number will be 4
		if (result[1] == 0) {
			result[1] = arr[n - 1] + 1;
		}
		return result;
	}

//	K-th element of two Arrays
	public static long kthElement(int arr1[], int arr2[], int n, int m, int k) {

		int i = 0;
		int j = 0;
		int kthSmallest = -1;
		while (k > 1 && i < n && j < m) {
			k--;
			if (arr1[i] > arr2[j])
				j++;
			else
				i++;
		}
		if (k <= 1 && i < n && j < m)
			kthSmallest = Math.min(arr1[i], arr2[j]);
		else if (i >= n)
			kthSmallest = arr2[j + k - 1];
		else
			kthSmallest = arr1[i + k - 1];
		return kthSmallest;
	}

	public static int threeSumClosest_v2(int[] nums, int target) {
		int minDist = Integer.MAX_VALUE;
		int sum = Integer.MAX_VALUE;
		Arrays.sort(nums);
		int n = nums.length - 1;
		for (int i = n; i > 0; i--) {
			int k = i - 1;
			int j = 0;
			while (j != k && sum != 0) {
				int curSum = nums[i] + nums[j] + nums[k];
				int dist = Math.abs(target - curSum);
				if (dist < minDist) {
					sum = curSum;
					minDist = dist;
				}
				// Dist needs to be close to 0
				if (curSum < target)
					j++;
				else
					k--;
			}
		}
		return sum;
	}

//	https://leetcode.com/problems/3sum-closest/
	public int threeSumClosest(int[] nums, int target) {
		int minDist = Integer.MAX_VALUE;
		int closestSum = 0;
		Arrays.sort(nums);
		int k = 0;
		while (k < nums.length) {
			int i = k + 1;
			int j = nums.length - 1;

			while (i < j) {
				int curSum = nums[k] + nums[i] + nums[j];
				int dist = Math.abs(curSum - target);

				if (minDist > dist) {
					minDist = dist;
					closestSum = curSum;
				}

				if (curSum < target) {
					i++;
				} else
					j--;
			}
			k++;
		}
		return closestSum;
	}

//	https://leetcode.com/problems/merge-sorted-array/description/
	public static void merge(int[] nums1, int m, int[] nums2, int n) {

		int i = m - 1;
		int j = n - 1;
		// Largest num has to be at kth position
		int k = m + n - 1;

		while (j >= 0) {
			if (i >= 0 && nums2[j] < nums1[i]) {
				nums1[k--] = nums1[i--];
			} else {
				nums1[k--] = nums2[j--];
			}
		}

	}

//	https://leetcode.com/problems/merge-sorted-array/description/
	public void mergeAlternate(int[] nums1, int m, int[] nums2, int n) {
		int zeroIdx = nums1.length - 1;

		int len = nums2.length;

		int i = m - 1;
		int j = len - 1;
		if (m == 0 && n == 1)
			nums1[0] = nums2[0];

		while (i >= 0 && j >= 0) {
			if (nums1[i] <= nums2[j]) {
				nums1[zeroIdx--] = nums2[j];
				j--;
			} else {
				nums1[zeroIdx--] = nums1[i];
				nums1[i] = 0;
				i--;
			}
		}
		// Meaning there are 0's in nums1 and > 0 values in nums2
		while (i == -1 && j >= 0) {
			nums1[zeroIdx--] = nums2[j--];
		}

	}

//	Boyer-Moore Majority Voting Algorithm
	public int majorityElement(int[] nums) {
		if (nums.length == 1)
			return nums[0];
		int candidate = nums[0];
		int count = 1;

		for (int i = 1; i < nums.length; i++) {
			if (nums[i] == candidate)
				count++;
			else if (count == 0) {
				candidate = nums[i];
				count = 1;
			} else
				count--;
		}
		return candidate;
	}

//	80. Remove Duplicates from Sorted Array II
//	Given an integer array nums sorted in non-decreasing order, remove some duplicates in-place such that
//	each unique element appears at most twice. The relative order of the elements should be kept the same.
//
//	Since it is impossible to change the length of the array in some languages, you must instead have the 
//	result be placed in the first part of the array nums. More formally, if there are k elements after removing the duplicates, then the first k elements of nums should hold the final result. It does not matter what you leave beyond the first k elements.
//
//	Return k after placing the final result in the first k slots of nums.
//
//	Do not allocate extra space for another array. You must do this by modifying the input
//	array in-place with O(1) extra memory.
//****Very interesting Question ****
//	https://leetcode.com/problems/remove-duplicates-from-sorted-array-ii/
	public static int removeDuplicates2(int[] nums) {
		int count = 1;
		int index = 1;
		int i = 1;
		while (i < nums.length) {
			if (nums[i] == nums[i - 1]) {
				count++;
			} else {
				// New number. reset the count
				count = 1;
			}
			if (count <= 2) {
				nums[index++] = nums[i];
			}
			i++;
		}
		i = 0;
		while (i <= index - 1)
			System.out.println(nums[i++]);
		return index - 1;
	}

	public int removeDuplicatesOptimzed(int[] nums) {
		int n = nums.length;
		if (n <= 2)
			return n;

		int index = 2; // Start from index 2 because the first two are always allowed

		for (int i = 2; i < n; i++) {
			// If current element is not equal to the element two positions before,
			// it means we can safely include it
			if (nums[i] != nums[index - 2]) {
				nums[index] = nums[i];
				index++;
			}
		}

		return index;
	}

	// Not an array Q
//	https://leetcode.com/problems/jump-game
	public boolean canJump(int[] nums) {
		// We use a variable to track the last index that is known to be reachable.
		int lastReachableIndex = nums.length - 1;

		// Traverse the array backward, starting from the second last index
		for (int i = nums.length - 2; i >= 0; i--) {
			int curNum = nums[i]; // max jump length from current index
			int distance = lastReachableIndex - i; // distance needed to reach the last known reachable index

			// If from this position we can reach (or go beyond) the last reachable index
			if (curNum >= distance) {
				// Then update the last reachable index to the current index
				lastReachableIndex = i;
			}
		}

		// If we can eventually reach the start index, return true
		return lastReachableIndex == 0;
	}
}
