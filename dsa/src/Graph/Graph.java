package Graph;

import java.util.ArrayList;
import java.util.List;

public class Graph {
	int V;
	List<List<Integer>> adjList = new ArrayList<>();
	List<List<GraphEdge>> weightedAdjList = new ArrayList<>();

	public Graph(int vertex) {
		this.V = vertex;
		for (int i = 0; i < vertex; i++) {
			adjList.add(new ArrayList<>());
	        weightedAdjList.add(new ArrayList<>()); // Add this to initialize weightedAdjList

		}
	}

	public void addEdge(int source, int dest) {
		this.adjList.get(source).add(dest);
	}

	public void addEdgeUnDirected(int source, int dest) {
		this.adjList.get(source).add(dest);
		this.adjList.get(dest).add(source);
	}

	public void addWeightedEdgeUnDirected(int source, int dest, int weight) {
		this.weightedAdjList.get(source).add(new GraphEdge(dest, weight));
		this.weightedAdjList.get(dest).add(new GraphEdge(source, weight));
	}

}

class GraphEdge {
	int dest;
	int weight;

	public GraphEdge(int dest, int weight) {
		this.dest = dest;
		this.weight = weight;
	}
}