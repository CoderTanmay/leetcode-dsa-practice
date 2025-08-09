package Graph;

import java.util.List;

public class IsGraphATree {
// Graph is a tree when
//	1) it has N-1 edges => can be covered in 2)
//	2) every node can be reached. No disjoint graphs => can be verified if all nodes are visited
//	3) There are no cycles -> need to check

	public static void isGraphATree() {
		int V = 5;
//		Input:
//			n = 5
//			edges = [[0, 1], [0, 2], [0, 3], [1, 4]]

//		3
//		|
//		0 -- 1 -- 4
//		|  /
//		2
		// Create graph
		Graph graph = new Graph(V);
		graph.addEdgeUnDirected(0, 1);
		graph.addEdgeUnDirected(0, 2);
		graph.addEdgeUnDirected(0, 3);
		graph.addEdgeUnDirected(1, 4);
//		graph.addEdgeUnDirected(1, 2);
		boolean[] visited = new boolean[5];
		if (hasCycle(graph, 0, -1, visited)) {
			System.out.println("Graph is NOT a tree");
		} else {
			boolean allNodesVisited = true;
			for (int i = 0; i < V; i++) {
				if (!visited[i]) {
					allNodesVisited = false;
					break;
				}
			}
			if (allNodesVisited)
				System.out.println("Graph is a tree");
			else
				System.out.println("Graph is NOT a tree");

		}
	}

	public static boolean hasCycle(Graph graph, int source, int parent, boolean[] visited) {
		visited[source] = true;
		List<Integer> vertices = graph.adjList.get(source);

		for (int i : vertices) {
			if (i == parent)
				continue;
			if (visited[i])
				return true;
			if (hasCycle(graph, i, source, visited))
				return true;
		}
		return false;
	}

}
