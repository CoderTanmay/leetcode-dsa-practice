package Graph;

import java.util.List;

public class PathExists {

	boolean[] visited;

	public boolean validPath(int n, int[][] edges, int source, int destination) {
		if (source == destination)
			return true;
		this.visited = new boolean[n]; // Create Graph
		Graph graph = new Graph(n);
		for (int[] edge : edges) {
			int u = edge[0];
			int v = edge[1];
			graph.addEdge(u, v);
			graph.addEdge(v, u);
		}
		System.out.println(dfs(graph, source, destination));
		return true;
	}

	public boolean dfs(Graph graph, int source, int dest) {
		visited[source] = true;

		if (source == dest)
			return true;

		List<Integer> edges = graph.adjList.get(source);
		for (int i : edges) {
			if (visited[i])
				continue;
			else if (dfs(graph, i, dest))
				return true;
		}
		// no more edges
		return false;
	}
	
	
}
