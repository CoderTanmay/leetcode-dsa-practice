package DynamicProgramming_fang;

import java.util.Arrays;

//https://leetcode.com/problems/minimum-path-sum/
public class MinPathSum {
	int[][] dp;

	public int minPathSum(int[][] grid) {
		int rowLen = grid.length - 1;
		int colLen = grid[0].length - 1;
		this.dp = new int[grid.length][grid[0].length];
		setDp();
		int result = recurse(grid, 0, 0, rowLen, colLen);
		System.out.println(result);
		return result;
	}

	public int recurse(int[][] grid, int row, int col, int rowLen, int colLen) {
		System.out.println("Iterating into" + row + ":" + col);
		if (row > rowLen || col > colLen)
			return Integer.MAX_VALUE;
		if (dp[row][col] != -1)
			return dp[row][col];
		if ((row + 1 > rowLen) && (col + 1 > colLen)) {
			// No left right element.No where to traverse to get minPath
			return grid[row][col];
		}
		int minVal = grid[row][col]
				+ Math.min(recurse(grid, row + 1, col, rowLen, colLen), recurse(grid, row, col + 1, rowLen, colLen));
		dp[row][col] = minVal;
		return minVal;
	}

	private void setDp() {
		for (int[] row : dp)
			Arrays.fill(row, -1);
	}
}
