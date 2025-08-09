package Graph;

import java.util.*;

//­Given a Graph2, find the arrival and departure time of its vertices in DFS. 
//The arrival time is the time at which the vertex was explored for the first time in the DFS,
//and departure time is the time at which we have explored all the neighbors
//of the vertex, and we are ready to backtrack.
//A class to store a Graph2 edge
class Edge {
	int source, dest;

	public Edge(int source, int dest) {
		this.source = source;
		this.dest = dest;
	}
}

//A class to represent a Graph2 object
class Graph2 {
	// A list of lists to represent an adjacency list
	List<List<Integer>> adjList;

	// Constructor
	Graph2(List<Edge> edges, int n) {
		adjList = new ArrayList<>();

		for (int i = 0; i < n; i++) {
			adjList.add(new ArrayList<>());
		}

		// Add edges to the directed Graph2
		for (Edge edge : edges) {
			adjList.get(edge.source).add(edge.dest);
		}
	}
}

public class ArrivalDep {
	// Function to perform DFS traversal on the Graph2
	public static int DFS(Graph2 Graph2, int v, boolean[] discovered, int[] arrival, int[] departure, int time) {

		// Set the arrival time of vertex `v`
		arrival[v] = ++time;

		// Mark vertex as discovered
		discovered[v] = true;

		// Recur for all the vertices adjacent to this vertex
		for (int i : Graph2.adjList.get(v)) {
			if (!discovered[i]) {
				time = DFS(Graph2, i, discovered, arrival, departure, time);
			}
		}

		// Set departure time of vertex `v`
		departure[v] = ++time;

		return time;
	}

	public static void main() {
		// List of Graph2 edges as per the example
		List<Edge> edges = Arrays.asList(new Edge(0, 1), new Edge(0, 2), new Edge(2, 3), new Edge(2, 4), new Edge(3, 1),
				new Edge(3, 5), new Edge(4, 5), new Edge(6, 7));

		// Total number of nodes in the Graph2 (labeled from 0 to 7)
		int n = 8;

		// Build a Graph2 from the given edges
		Graph2 Graph2 = new Graph2(edges, n);

		// Arrays to store arrival and departure times of vertices
		int[] arrival = new int[n];
		int[] departure = new int[n];

		// Mark all the vertices as not discovered
		boolean[] discovered = new boolean[n];
		int time = -1;

		// Perform DFS traversal from all undiscovered nodes
		for (int i = 0; i < n; i++) {
			if (!discovered[i]) {
				time = DFS(Graph2, i, discovered, arrival, departure, time);
			}
		}

		// Print arrival and departure time of each vertex
		for (int i = 0; i < n; i++) {
			System.out.println("Vertex " + i + " (" + arrival[i] + ", " + departure[i] + ")");
		}
	}
}
