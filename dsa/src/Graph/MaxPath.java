package Graph;

import java.util.List;

//Given a weighted undirected graph, find the maximum cost path from a given source
//to any other vertex in the graph which is greater than a given cost. 
//The path should not contain any cycles. For example, consider the following graph,
public class MaxPath {

	static int maxPath = 0;

	public static void main() {
		Graph g = new Graph(4); // Nodes from 0 to 7

		g.addWeightedEdgeUnDirected(0, 1, 5);
		g.addWeightedEdgeUnDirected(1, 2, 3);
		g.addWeightedEdgeUnDirected(1, 3, 6);

		g.addWeightedEdgeUnDirected(2, 3, 9);
		g.addWeightedEdgeUnDirected(0, 2, 11);

//		g.addWeightedEdgeUnDirected(0, 7, 11);
//		g.addWeightedEdgeUnDirected(0, 6, 6);
//		g.addWeightedEdgeUnDirected(1, 2, 7);
//		g.addWeightedEdgeUnDirected(1, 6, 3);
//		g.addWeightedEdgeUnDirected(2, 3, -8);
//		g.addWeightedEdgeUnDirected(2, 5, -1);
//		g.addWeightedEdgeUnDirected(3, 4, 10);
//		g.addWeightedEdgeUnDirected(5, 4, 1);
//		g.addWeightedEdgeUnDirected(5, 6, 9);

		boolean[] visited = new boolean[4];
		MaxPath m = new MaxPath();
		for (int i = 0; i < g.V; i++) {
			m.findMaxPathDFS(g, 0, i, new boolean[4]);
		}
		System.out.println(maxPath);

	}

	// Its like find ALL possible paths and keep calculating their cost
	public void findMaxPathDFS(Graph graph, int source, int curCost, boolean visited[]) {

		if (visited[source]) {
			// we have explored this path
			return;
		}
		maxPath = Math.max(curCost, maxPath);
		visited[source] = true;
		List<GraphEdge> edges = graph.weightedAdjList.get(source);
		for (GraphEdge edge : edges) {
			findMaxPathDFS(graph, edge.dest, curCost + edge.weight, visited);
		}
		visited[source] = false; // backtrack

	}
}
