package Matrix;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Probs prob = new Probs();

//		int[][] matrix = { { 1, 3, 5, 7 }, { 10, 11, 16, 20 }, { 23, 30, 34, 60 } };
//		int[][] matrix = { { 1, 3, 5, 7 }, { 10, 11, 16, 20 }, { 23, 30, 34, 60 } };

//		prob.searchMatrix(matrix, 3);
//		int[][] array = { { 1, 2, 3, 4 }, { 5, 6, 7, 8 }, { 9, 10, 11, 12 } };
//
//		prob.spiralOrder(array);
//		char[][] arr = {
//				 	{'1', '0', '1', '1', '0', '1'},
//				    {'1', '1', '1', '1', '1', '1'},
//				    {'0', '1', '1', '0', '1', '1'},
//				    {'1', '1', '1', '0', '1', '0'},
//				    {'0', '1', '1', '1', '1', '1'},
//				    {'1', '1', '0', '1', '1', '1'}
//			};
//		
//		prob.maximalSquare(arr);
//		int[][] array = { { 1, 2, 3 }, {4, 5, 6 }, {7, 8, 9} };
//		prob.rotate(array);
		int[][] originalArray = {
                {1, 2, 3, 4},
                {5, 0, 7, 8},
                {0, 10, 11, 12},
                {13, 14, 15, 0}
        };
		prob.setZeroes(originalArray);
	}

	static void matrixAdvanceProbs() {
		AdvanceProbs prob = new AdvanceProbs();
//		int[][] grid = { { 0, 0, 0 }, { 1, 1, 0 }, { 1, 1, 0 } };
//		prob.shortestPathBinaryMatrix(grid);
//		prob.shortestPathBinaryMatrix(new int[][] { { 1, 0, 0 }, { 1, 1, 0 }, { 1, 1, 0 } });
//		prob.minStepToReachTarget(new int[] { 4, 5 }, new int[] { 1, 1 }, 6);

//		char[][] grid = new char[][] { 
//			{ '1', '1', '1', '1', '0' }, 
//			{ '1', '1', '0', '1', '0' },
//			{ '1', '1', '0', '0', '0' }, 
//			{ '0', '0', '0', '0', '0' } };
//
//		prob.numIslands(grid);

//		prob.maxAreaOfIsland(
//				new int[][] { { 0, 0, 1, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0 }, { 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 0, 0, 0 },
//						{ 0, 1, 1, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0 }, { 0, 1, 0, 0, 1, 1, 0, 0, 1, 0, 1, 0, 0 },
//						{ 0, 1, 0, 0, 1, 1, 0, 0, 1, 1, 1, 0, 0 }, { 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0 },
//						{ 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 0, 0, 0 }, { 0, 0, 0, 0, 0, 0, 0, 1, 1, 0, 0, 0, 0 } });
	}
}
