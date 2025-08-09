package DynamicProgramming_fang;

public class KnightProbability {

//	https://leetcode.com/problems/knight-probability-in-chessboard/
//	On an n x n chessboard, a knight starts at the cell (row, column) and attempts to make exactly k moves.
//	The rows and columns are 0-indexed,
//	so the top-left cell is (0, 0), and the bottom-right cell is (n - 1, n - 1).
	// Knight mhanje ghoda

	// Draw a state diag to understand better. BIT Difficult to understand recursive
	// behaviour
	int[][] directionArr;
	double[][][] dp;

	public void knightProbability(int n, int k, int row, int column) {
		dp = new double[k + 1][n][n];
//		for (int i = 0; i < k + 1; i++) {
//			for (int j = 0; j < n; j++) {
//				for (int f = 0; f < n; f++) {
//					dp[i][j][f] = 0;
//				}
//			}
//		}
		directionArr = getDirArr();
		System.out.println(getKnightProbabilityWithMemoization(n, k, row, column));
//		return storeArr[0][0];
	}

	private double getKnightProbabilityWithMemoization(int n, int k, int row, int column) {
		if (row >= n || row < 0 || column >= n || column < 0)
			return 0;
		else if (dp[k][row][column] != 0)
			return dp[k][row][column];
		else if (k == 0) {
			return 1;
		}
		double probability = 0;
		for (int i = 0; i < directionArr.length; i++) {
			int currentRow = row + directionArr[i][0];
			int currentCol = column + directionArr[i][1];
			probability += getKnightProbabilityWithMemoization(n, k - 1, currentRow, currentCol) / 8.0;
		}
		dp[k][row][column] = probability;
		return dp[k][row][column];
	}

	private double getKnightProbabilityRecursive(int n, int k, int row, int column) {
		if (row >= n || row < 0 || column >= n || column < 0)
			return 0;
		if (k == 0)
			return 1;
		double probability = 0;
		for (int i = 0; i < directionArr.length; i++) {
			int currentRow = row + directionArr[i][0];
			int currentCol = column + directionArr[i][1];
//			if (currentRow < n && currentRow >= 0 && currentCol < n && currentCol >= 0) {
			double result = getKnightProbabilityRecursive(n, k - 1, currentRow, currentCol) / 8.0;
			System.out.println(
					"For step " + (k - 1) + " and row col" + currentRow + ":" + currentCol + "Result is " + result);
			probability += result;
//			}
			// storeArr[row][column] = storeArr[row][column] + probability;
		}
		System.out.println("Returning probability" + probability);
		return probability;
	}

	private int[][] getDirArr() {
		int[] upRight = { -2, 1 };
		int[] upLeft = { -2, -1 };
		int[] rightUP = { -1, 2 };
		int[] rightDown = { 1, 2 };
		int[] downRight = { 2, 1 };
		int[] downLeft = { 2, -1 };
		int[] leftUP = { -1, -2 };
		int[] leftDown = { 1, -2 };
		int[][] directionArr = { upRight, upLeft, rightUP, rightDown, downRight, downLeft, leftUP, leftDown };
		return directionArr;
	}
}
