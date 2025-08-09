package Graph;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class TopologicalSort {
	int[] result;
	int idx = 0;

	public static void main() {
		int[][] prerequisites = { { 1, 0 }, { 2, 0 }, { 3, 1 }, { 3, 2 } };
		TopologicalSort tp = new TopologicalSort();
		tp.findOrder(4, prerequisites);
	}

	public int[] findOrder(int numCourses, int[][] prerequisites) {
		result = new int[numCourses];
		Graph graph = constructGraph(numCourses, prerequisites);
		topologicalSortKahnAlgo(graph, numCourses);
		if (idx == numCourses)
			return result;
		else
			return new int[0];
	}

	public Graph constructGraph(int numCourses, int[][] prerequisites) {
		Graph graph = new Graph(numCourses);
		for (int i[] : prerequisites) {
			graph.adjList.get(i[1]).add(i[0]);
		}
		return graph;
	}

	public void topologicalSortKahnAlgo(Graph graph, int numCourses) {
		int[] indegree = new int[numCourses];
		boolean[] visited = new boolean[numCourses];
		Queue<Integer> queue = new LinkedList<>();
		for (int i = 0; i < numCourses; i++) {
			List<Integer> list = graph.adjList.get(i);
			for (Integer course : list) {
				indegree[course]++;
			}
		}

		for (int i = 0; i < indegree.length; i++) {
			if (indegree[i] == 0)
				queue.add(i);
		}

		while (!queue.isEmpty()) {
			int course = queue.poll();
			visited[course] = true;
			result[idx++] = course;
			List<Integer> edges = graph.adjList.get(course);
			for (int i : edges) {
				indegree[i]--;
				if (indegree[i] == 0) {
					queue.add(i);
				}
			}
		}
	}
}