package Matrix;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class AdvanceProbs {

	int[] dirX = new int[] { -1, 0, 1, 0 };
	int[] dirY = new int[] { 0, 1, 0, -1 };

	Integer[] TOP = { -1, 0 };
	Integer[] TOP_RIGHT = { -1, 1 };
	Integer[] RIGHT = { 0, 1 };
	Integer[] BOTTOM_RIGHT = { 1, 1 };
	Integer[] BOTTOM = { 1, 0 };
	Integer[] BOTTOM_LEFT = { 1, -1 };
	Integer[] LEFT = { 0, -1 };
	Integer[] TOP_LEFT = { -1, -1 };

	public int shortestPathBinaryMatrix(int[][] grid) {
		bfs(grid, 0, 0, grid.length - 1, grid[0].length - 1);
		return 0;
	}

//	https://leetcode.com/problems/shortest-path-in-binary-matrix/description/
	int bfs(int[][] matrix, int sourcex, int sourcey, int destx, int desty) {
		if (matrix[sourcex][sourcey] == 1)
			return -1;
		if (sourcex == destx && sourcey == desty)
			return 1;
		List<List<Integer>> directions = get8DirectionsList();
		int rowLen = matrix.length;
		int colLen = matrix[0].length;
		int[][] visited = new int[rowLen][colLen];

		Queue<List<Integer>> queue = new LinkedList<>();
		queue.add(Arrays.asList(sourcex, sourcey));
		visited[sourcex][sourcey] = 1;
		int distance = 0;

		while (!queue.isEmpty()) {
			int qlen = queue.size();
			distance++;
			while (qlen > 0) {
				qlen--;
				List<Integer> cur = queue.poll();
				for (int k = 0; k < directions.size(); k++) {
					int nx = cur.get(0) + directions.get(k).get(0);
					int ny = cur.get(1) + directions.get(k).get(1);
					if (isDirectionInvalid(nx, rowLen, ny, colLen) || matrix[nx][ny] != 0 || visited[nx][ny] == 1)
						continue;
					else if (nx == destx && ny == desty) {
						System.out.println("shortest distance is" + distance);
						return distance;
					} else {
						queue.add(Arrays.asList(nx, ny));
						visited[nx][ny] = 1;
					}

				}
			}
		}
		return -1;
	}

	boolean isDirectionInvalid(int nx, int rowLen, int ny, int colLen) {
		return nx >= rowLen || nx < 0 || ny >= colLen || ny < 0;
	}

	List<List<Integer>> get4DirectionsList() {
		List<List<Integer>> directions = new ArrayList<>();
		directions.add(Arrays.asList(TOP));
		directions.add(Arrays.asList(RIGHT));
		directions.add(Arrays.asList(BOTTOM));
		directions.add(Arrays.asList(LEFT));
		return directions;
	}

	List<List<Integer>> get8DirectionsList() {
		List<List<Integer>> directions = new ArrayList<>();
		directions.add(Arrays.asList(TOP));
		directions.add(Arrays.asList(RIGHT));
		directions.add(Arrays.asList(BOTTOM));
		directions.add(Arrays.asList(LEFT));
		directions.add(Arrays.asList(TOP_RIGHT));
		directions.add(Arrays.asList(BOTTOM_RIGHT));
		directions.add(Arrays.asList(BOTTOM_LEFT));
		directions.add(Arrays.asList(TOP_LEFT));
		return directions;
	}

	public int minStepToReachTarget(int KnightPos[], int TargetPos[], int N) {
		// When knight is already at target
		if (KnightPos[0] == TargetPos[0] && KnightPos[1] == TargetPos[1]) {
			return 0;
		}
		Queue<int[]> queue = new LinkedList<int[]>();
		// Chessboard starts from 1 instead of 0
		boolean[][] visited = new boolean[N + 1][N + 1];
		int moves = 0;
		queue.add(KnightPos);
		List<List<Integer>> directions = getKnightPossibleDirections();
		while (!queue.isEmpty()) {
			int qlen = queue.size();
			moves++;
			while (qlen > 0) {
				int[] cur = queue.poll();
				qlen--;
				for (int i = 0; i < directions.size(); i++) {

					int nx = cur[0] + directions.get(i).get(0);
					int ny = cur[1] + directions.get(i).get(1);
					if (nx > N || nx <= 0 || ny > N || ny <= 0 || visited[nx][ny])
						continue;
					else if (nx == TargetPos[0] && ny == TargetPos[1]) {
						return moves;
					} else {
						queue.add(new int[] { nx, ny });
						visited[nx][ny] = true;
					}
				}
			}
		}
		return -1;

	}

	List<List<Integer>> getKnightPossibleDirections() {
		List<List<Integer>> directions = new ArrayList<>();
		directions.add(Arrays.asList(-2, 1));
		directions.add(Arrays.asList(-1, 2));
		directions.add(Arrays.asList(1, 2));
		directions.add(Arrays.asList(2, 1));
		directions.add(Arrays.asList(2, -1));
		directions.add(Arrays.asList(1, -2));
		directions.add(Arrays.asList(-1, -2));
		directions.add(Arrays.asList(-2, -1));
		return directions;
	}

	// https://leetcode.com/problems/number-of-islands/submissions/1185661859/
	// Funda is , land is denoted with 1s and water with 0
	// If we find 1 , then do dfs & mark all the connected lands as visited.
	// POst that , loop ends, we have covered all connected land, we increment
	// island count.
	// Then we move to next element and check if its 1.
	// IF it is, then again do dfs and mark all connected as visited
	int rowMax, colMax;
	boolean[][] visited;
	int[][] directions = { { -1, 0 }, { 0, 1 }, { 1, 0 }, { 0, -1 } };

	public int numIslands(char[][] grid) {
		rowMax = grid.length;
		colMax = grid[0].length;
		visited = new boolean[rowMax][colMax];
		int numIsland = 0;
		for (int i = 0; i < rowMax; i++) {
			for (int j = 0; j < colMax; j++) {
				if (grid[i][j] == '1' && !visited[i][j]) {
					numIsland++;
					dfs(i, j, grid);
				}
			}
		}
		return numIsland;

	}

	void dfs(int i, int j, char[][] grid) {
		visited[i][j] = true;
		for (int k = 0; k < 4; k++) {
			int[] cordinates = directions[k];
			int nx = i + cordinates[0];
			int ny = j + cordinates[1];
			if (nx >= 0 && nx < rowMax && ny >= 0 && ny < colMax && !visited[nx][ny] && grid[nx][ny] == '1') {
				dfs(nx, ny, grid);
			}
		}
	}

//	https://leetcode.com/problems/max-area-of-island/description/

	int maxArea = 0;

	public int maxAreaOfIsland(int[][] grid) {
		rowMax = grid.length;
		colMax = grid[0].length;
		visited = new boolean[rowMax][colMax];
		for (int i = 0; i < rowMax; i++) {
			for (int j = 0; j < colMax; j++) {
				if (grid[i][j] == 1 && !visited[i][j]) {
					maxArea = Math.max(maxArea, dfs(i, j, grid, 1));
				}
			}
		}
		return maxArea;

	}

	int dfs(int i, int j, int[][] grid, int area) {
		visited[i][j] = true;
		for (int k = 0; k < 4; k++) {
			int[] cordinates = directions[k];
			int nx = i + cordinates[0];
			int ny = j + cordinates[1];
			if (nx >= 0 && nx < rowMax && ny >= 0 && ny < colMax && !visited[nx][ny] && grid[nx][ny] == 1) {
				area = dfs(nx, ny, grid, area + 1);
			}
		}
		return area;
	}

}
