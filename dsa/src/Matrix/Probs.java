package Matrix;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;

public class Probs {
//	https://leetcode.com/problems/search-a-2d-matrix/description/
//1. Given an m x n matrix and an integer x. In the matrix every row and column of the matrix is sorted 
//	in increasing order, find the position of x in the matrix if it is present. 
//	Otherwise, print Element not found.
//
//Example: Input: mat[4][4] = { {10, 20, 30, 40},  x = 29
//                             	{15, 25, 35, 45},
//                              {27, 29, 37, 48},
//                              {32, 33, 39, 50}}
// 
//Output: Found at (2, 1)

//	public boolean searchMatrix(int[][] matrix, int target) {
//		// Matrix is sorted
//		// if we start searhcing from 0,0
//		// Both elements to right and down are greater. we cant determine which way to
//		// go
//		// So we start from top right
//		// we know left is smaller and down is greater
//		int row = 0;
//		int col = matrix[0].length - 1;
//		while (row >= 0 && row < matrix.length && col >= 0 && col < matrix[0].length) {
//			if (matrix[row][col] == target)
//				return true;
//			if (matrix[row][col] > target)
//				col--;
//			else
//				row++;
//		}
//		return false;
//
//	} 
	// TC = max(m,n)

	public boolean searchMatrix(int[][] matrix, int target) {
		// Matrix is sorted
		// Each row is sorted in non-decreasing order.
//		The first integer of each row is greater than the last integer of the previous row.
		// What we want to do here is
		// Each column is sorted and so is row
		// We do binary search to get row wherein target lies inside row, then we again
		// binary search in that row to
		// get target
		return binarySearch(getRowbinarySearch(matrix, target), matrix, target);
	}

	int getRowbinarySearch(int[][] matrix, int target) {

		int top = 0;
		int bottom = matrix.length - 1;
		int mid = 0;
		while (top <= bottom) {
			mid = top + (bottom - top) / 2;
			// Check if target is in range
			if (target >= matrix[mid][0] && target <= matrix[mid][matrix[0].length - 1])
				return mid;
			// Check if first element of row is lesser than target, go down
			if (matrix[mid][0] < target)
				top++;
			else
				bottom--;
		}
		return mid;

	}

	boolean binarySearch(int row, int[][] matrix, int target) {
		int left = 0;
		int right = matrix[0].length - 1;
		int mid = 0;
		while (left <= right) {
			mid = left + (right - left) / 2;
			if (matrix[row][mid] == target)
				return true;
			if (matrix[row][mid] < target)
				left++;
			else
				right--;
		}
		return false;

	}
//	https://leetcode.com/problems/spiral-matrix/

	public List<Integer> spiralOrder(int[][] matrix) {
		List<Integer> result = new ArrayList<>();
		int rowMin = 0;
		int colMin = 0;
		int rowMax = matrix.length - 1;
		int colMax = matrix[0].length - 1;
		while (rowMax >= rowMin && colMax >= colMin) {
			// Every for has a condition because matrix is not square
			// In a rectangle matrix , elements can be repeated

			for (int i = rowMin; i <= colMax; i++)
				result.add(matrix[rowMin][i]);
			rowMin++;
			if (rowMax < rowMin || colMax < colMin)
				break;
			for (int i = rowMin; i <= rowMax; i++)
				result.add(matrix[i][colMax]);
			colMax--;
			if (rowMax < rowMin || colMax < colMin)
				break;
			for (int i = colMax; i >= colMin; i--)
				result.add(matrix[rowMax][i]);
			rowMax--;
			if (rowMax < rowMin || colMax < colMin)
				break;
			for (int i = rowMax; i >= rowMin; i--)
				result.add(matrix[i][colMin]);
			colMin++;
			if (rowMax < rowMin || colMax < colMin)
				break;
		}
		return result;
	}
//	221. Maximal Square
//	Given an m x n binary matrix filled with 0's and 1's, find the largest square
//	containing only 1's and return its area.

	// A square is formed if its of value 1 and its up-left(diagnol) + up + left
	// element is 1
	public int maximalSquare(char[][] matrix) {
		int colMax = matrix[0].length;
		int rowMax = matrix.length;
		int squareLen = 0;
		int[][] aux = createLookup(matrix, rowMax, colMax);

		for (int i = 1; i <= rowMax; i++) {
			for (int j = 1; j <= colMax; j++) {
				if (aux[i][j] == 1) {
					int left = Integer.valueOf(aux[i][j - 1]);
					int up = Integer.valueOf(aux[i - 1][j]);
					int diag = Integer.valueOf(aux[i - 1][j - 1]);

					aux[i][j] = aux[i][j] + Math.min(left, Math.min(up, diag));
					squareLen = Math.max(squareLen, aux[i][j]);
				}
			}
		}
		return squareLen * squareLen;
	}

	int[][] createLookup(char[][] matrix, int rowMax, int colMax) {
		int[][] aux = new int[rowMax + 1][colMax + 1];
		for (int i = 1; i <= rowMax; i++) {
			for (int j = 1; j <= colMax; j++) {
				aux[i][j] = matrix[i - 1][j - 1] == '1' ? 1 : 0;
			}
		}
		return aux;
	}

//	https://leetcode.com/problems/transpose-matrix/description/
	public int[][] transpose(int[][] matrix) {

		int[][] result = new int[matrix[0].length][matrix.length];
		for (int i = 0; i < result.length; i++) {
			for (int j = 0; j < result[0].length; j++) {
				result[i][j] = matrix[j][i];
			}
		}
		return result;
	}
//	 Rotate Image
//	 You are given an n x n 2D matrix representing an image, rotate the image by 90 degrees (clockwise).
//
//	 You have to rotate the image in-place, which means you have to modify the input 2D matrix directly.
//DO NOT allocate another 2D matrix and do the rotation.

	public void rotate(int[][] matrix) {
		int n = matrix.length;
		for (int i = 0; i < n; i++) {
			for (int j = i + 1; j < n; j++) {
				int temp = matrix[i][j];
				matrix[i][j] = matrix[j][i];
				matrix[j][i] = temp;
			}
		}
		for (int i = 0; i < n; i++) {
			for (int j = n - 1, k = 0; j > k; j--, k++) {
				int temp = matrix[i][k];
				matrix[i][k] = matrix[i][j];
				matrix[i][j] = temp;
			}
		}
	}

//	https://leetcode.com/problems/set-matrix-zeroes/
	public void setZeroes(int[][] matrix) {

		int rowLen = matrix.length;
		int colLen = matrix[0].length;
		boolean zero_in_first_row = false;
		boolean zero_in_first_col = false;

		for (int i = 0; i < colLen; i++) {
			if (matrix[0][i] == 0) {
				zero_in_first_row = true;
				break;
			}
		}
		for (int i = 0; i < rowLen; i++) {
			if (matrix[i][0] == 0) {
				zero_in_first_col = true;
				break;
			}
		}

		for (int i = 1; i < rowLen; i++) {
			for (int j = 1; j < colLen; j++) {
				if (matrix[i][j] == 0) {
					matrix[i][0] = 0;
					matrix[0][j] = 0;
				}
			}
		}

		// Scan first row
		for (int i = 1; i < colLen; i++) {
			if (matrix[0][i] == 0) {
				// set entire col to 0
				setColToZero(matrix, i);
			}
		}

		// Scan first col
		for (int i = 1; i < rowLen; i++) {
			if (matrix[i][0] == 0) {
				// set entire col to 0
				setRowToZero(matrix, i);
			}
		}

		if (zero_in_first_row) {
			for (int i = 0; i < matrix[0].length; i++) {
				matrix[0][i] = 0;
			}
		}
		if (zero_in_first_col) {
			for (int i = 0; i < matrix.length; i++) {
				matrix[i][0] = 0;
			}
		}

	}

	void setRowToZero(int[][] matrix, int row) {
		for (int i = 1; i < matrix[0].length; i++) {
			matrix[row][i] = 0;
		}
	}

	void setColToZero(int[][] matrix, int col) {
		for (int i = 1; i < matrix.length; i++) {
			matrix[i][col] = 0;
		}
	}
}
