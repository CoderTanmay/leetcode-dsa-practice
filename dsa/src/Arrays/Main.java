package Arrays;

import java.util.List;

public class Main {

	public static void main(String[] args) {
		ArrayProbs ap = new ArrayProbs();
		// TODO Auto-generated method stub
//		int arr[] = { 10, 20, 35, 50, 75, 80 };
//		ArrayProbs.isPairSum(arr, 110);
//		int arr2[] = { 0, -1, 2, -3, 1 };
//		ArrayProbs.findTriplets(arr2, 5);
//		int arr0[] = { -1, 0, 1, 2, -1, -4 };
//		ArrayProbs.threeSum(arr0);
//		int arr3[] = { 1, 1, 2, 2, 2, 3, 4, 4 };
//		ArrayProbs.removeDuplicates(arr3);

//		int arr4[] = { 10, 23, 0, 53, 85, 0, 21, 0 };
//		ArrayProbs.moveZeroes(arr4);
//		int arr5[] = { 5, 32, 1, 7, 10, 50, 19, 21, 2 };
//		ArrayProbs.findTriplets(arr5);

//		int arr6[] = {2,4,1};
//		ArrayProbs.maxProfit(arr6);
//		int arr7[] = { 1, 5, 2, 3, 7, 6, 4, 5 };
//		ArrayProbs.findMaxProfit(arr7);
//		int arr8[] = { 1, 4, 20, 3, 10, 5 };
//		ArrayProbs.subArraySum(arr8, 1);

//		int arr8[] = { 0, 0, 1, 1, 0 };
//		ArrayProbs.maxLen(arr8);
//		int arr9[] = {1, 2, 1, 2};
//		ArrayProbs.maxSubarrayLength(arr9);

//		int arr10[] = { 2, 2, 1, 0, 1, 0, 2 };
//		ArrayProbs.threeWayPartition(arr10);
//
//		int[] X = { 1, 4, 7, 8, 10 };
//		int[] Y = { 2, 3, 9 };
//
//		ArrayProbs.merge(X, Y);

//		int arr11[] = {-12, 11, -13, -5, 6, -7, 5, -3, -6 };
//		ArrayProbs.shiftall(arr11);

//		int arr11[] = { 0, 0, 1, 1, 1, 2, 2, 3, 3, 4 };
//		ArrayProbs.removeDuplicatesInplace(arr11);

//		int arr13[] = { 1, 2, 3, 4 };
//		ArrayProbs.productExceptSelf(arr13);
//		ArrayProbs.findElement(new int[] { 4, 3, 2, 7, 8, 9 }, 6);

//		ArrayProbs.findTwoElement(new int[] { 4, 3, 1, 1 }, 4);

//		ArrayProbs.kthElement(new int[] { 1000 }, new int[] { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 }, 1, 10, 4);
//		ArrayProbs.threeSumClosest(new int[] { -1, 2, 1, -4 }, 1);
//		ArrayProbs.merge(new int[] { 2, 0 }, 1, new int[] { 1 }, 1);

//		ArrayProbs.findElement(new int[] { 5, 6, 4, 1, 7, 12, 9, 1, 4, 1, 11, 5, 7, 1 }, 14);
//		ArrayProbs.threeSumClosest_v2(new int[] { -1, 2, 1, -4 }, 1);
//		ArrayProbs.removeDuplicates3(new int[] { 1, 1, 1, 2, 2, 3 });
//		ap.canJump(new int[] { 2, 3, 1, 1, 4 });

		Solution s = new Solution();
		s.maxProduct(new int[] { 2, 3, -2, 4 });

	}
}

class Solution {
	public int maxProduct(int[] nums) {
		int max = Integer.MIN_VALUE;
		int i = 0;
		int max_so_far = 1;

		while (i < nums.length) {

			max_so_far = max_so_far * nums[i];

			max = Math.max(max, (Math.max(nums[i], max_so_far)));
			i++;

		}
		return max;
	}
}
