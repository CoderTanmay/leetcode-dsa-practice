package Graph;
import java.util.*;

public class BipartiteGraph {
    
    // Function to check if a graph is bipartite using DFS
    public static boolean isBipartite(int n, List<List<Integer>> graph) {
        int[] color = new int[n];  // Array to store color of each vertex
        Arrays.fill(color, -1);  // -1 means uncolored
        
        // Check for all components of the graph
        for (int i = 0; i < n; i++) {
            if (color[i] == -1) {  // If the vertex is uncolored, start a DFS from there
                if (!dfs(i, 0, color, graph)) {  // Start coloring with color 0
                    return false;
                }
            }
        }
        
        return true;  // If no conflicts were found, the graph is bipartite
    }
    
    // DFS helper function to check for bipartite graph
    private static boolean dfs(int vertex, int c, int[] color, List<List<Integer>> graph) {
        color[vertex] = c;
        for (int neighbor : graph.get(vertex)) {
            if (color[neighbor] == -1) {
                // If neighbor is not colored, color it with opposite color and continue DFS
                if (!dfs(neighbor, 1 - c, color, graph)) {
                    return false;
                }
            } else if (color[neighbor] == color[vertex]) {
                // If neighbor has the same color, graph is not bipartite
                return false;
            }
        }
        return true;
    }
    
    public static void main() {
        // Example usage
        
        // Create an adjacency list representation of the graph
        int n = 4;  // Number of vertices
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }
        
        // Add edges to the graph
        graph.get(0).add(1);
        graph.get(0).add(3);
        graph.get(1).add(0);
        graph.get(1).add(2);
        graph.get(2).add(1);
        graph.get(2).add(3);
        graph.get(3).add(0);
        graph.get(3).add(2);
        
        // Check if the graph is bipartite
        boolean result = isBipartite(n, graph);
        System.out.println("The graph is bipartite: " + result);
    }
}
