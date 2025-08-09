package Graph;
//5. Given a directed graph, check if it is strongly connected or not. 
//A directed graph is said to be strongly
//connected if every vertex is reachable from every other vertex.
//For example, the following graph is strongly connected as a path exists between 
//all pairs of vertices:

public class StronglyConnectedGraph {

    static final int MAX = 100;  // Maximum number of vertices allowed

    static class Graph {
        int V;
        int[][] adjList = new int[MAX][MAX]; // Adjacency list as 2D array
        int[] adjSize = new int[MAX];        // Number of neighbors per node

        public Graph(int v) {
            this.V = v;
            for (int i = 0; i < V; i++) {
                adjSize[i] = 0;
            }
        }

        public void addEdge(int src, int dest) {
            adjList[src][adjSize[src]++] = dest;
        }
    }

    // DFS function using array-based graph
    static void DFS(Graph graph, int v, boolean[] visited) {
        visited[v] = true;
        for (int i = 0; i < graph.adjSize[v]; i++) {
            int u = graph.adjList[v][i];
            if (!visited[u]) {
                DFS(graph, u, visited);
            }
        }
    }

    // Check if the graph is strongly connected
    static boolean isStronglyConnected(Graph graph) {
        for (int i = 0; i < graph.V; i++) {
            boolean[] visited = new boolean[graph.V];  // only use graph.V size
            DFS(graph, i, visited);

            // Check if all vertices were visited
            for (int j = 0; j < graph.V; j++) {
                if (!visited[j]) {
                    return false;
                }
            }
        }
        return true;
    }

    // Example usage
    public static void main() {
        Graph g = new Graph(4);
        g.addEdge(0, 1);
        g.addEdge(1, 2);
        g.addEdge(2, 3);
        g.addEdge(3, 0);

        if (isStronglyConnected(g)) {
            System.out.println("Graph is strongly connected");
        } else {
            System.out.println("Graph is NOT strongly connected");
        }
    }
}
