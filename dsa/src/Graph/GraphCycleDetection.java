package Graph;

import java.util.ArrayList;
import java.util.List;

public class GraphCycleDetection {

	private final int V; // Number of vertices
	private final List<List<Integer>> adj; // Adjacency list

	public GraphCycleDetection(int V) {
		this.V = V;
		adj = new ArrayList<>(V);
		for (int i = 0; i < V; i++) {
			adj.add(new ArrayList<>());
		}
	}

	private boolean isCyclicUtil(int i, boolean[] visited, boolean[] recStack) {
		// If the node is already in recursion stack, we found a cycle
		if (recStack[i])
			return true;

		// If already visited and not in recStack, no cycle from this node
		if (visited[i])
			return false;

		visited[i] = true;
		recStack[i] = true;

		List<Integer> children = adj.get(i);
		for (Integer c : children) {
			if (isCyclicUtil(c, visited, recStack))
				return true;
		}

		recStack[i] = false;
		return false;
	}

	private void addEdge(int source, int dest) {
		adj.get(source).add(dest);
	}

	// Returns true if the graph contains a cycle
	private boolean isCyclic() {
		boolean[] visited = new boolean[V];
		boolean[] recStack = new boolean[V];

		for (int i = 0; i < V; i++) {
			if (isCyclicUtil(i, visited, recStack))
				return true;
		}

		return false;
	}

	public static void detectCycle() {
		GraphCycleDetection graph = new GraphCycleDetection(4);
		graph.addEdge(0, 1);
		graph.addEdge(1, 2);
		graph.addEdge(2, 0);
		graph.addEdge(2, 3);

		if (graph.isCyclic()) {
			System.out.println("Graph contains cycle");
		} else {
			System.out.println("Graph doesn't contain cycle");
		}
	}
}
