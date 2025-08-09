package Graph;

public class FloydWarshallNegativeCycle {

    // Number of vertices in the graph
    static final int V = 4;

    // Define Infinite as a large enough value. This will be used for vertices not connected to each other
    static final int INF = 99999;

    // Returns true if graph has negative weight cycle, else false.
    static boolean negCycleFloydWarshall(int graph[][]) {
        int[][] dist = new int[V][V];

        // Initialize the solution matrix same as input graph matrix
        for (int i = 0; i < V; i++)
            for (int j = 0; j < V; j++)
                dist[i][j] = graph[i][j];

        // Add all vertices one by one to the set of intermediate vertices
        for (int k = 0; k < V; k++) {
            for (int i = 0; i < V; i++) {
                for (int j = 0; j < V; j++) {
                    if (dist[i][k] + dist[k][j] < dist[i][j])
                        dist[i][j] = dist[i][k] + dist[k][j];
                }
            }
        }

        // Check for negative weight cycle
        for (int i = 0; i < V; i++)
            if (dist[i][i] < 0)
                return true;

        return false;
    }

    public static void checkNegCycle() {
        int[][] graph = {
            {0, 1, INF, INF},
            {INF, 0, -1, INF},
            {INF, INF, 0, -1},
            {-1, INF, INF, 0}
        };

        if (negCycleFloydWarshall(graph))
            System.out.println("Graph contains negative weight cycle");
        else
            System.out.println("Graph does not contain negative weight cycle");
    }
}

