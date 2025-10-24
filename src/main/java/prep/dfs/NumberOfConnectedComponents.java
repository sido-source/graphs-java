package prep.dfs;

import java.util.ArrayList;
import java.util.List;

public class NumberOfConnectedComponents {

    // O(n+e)

//    Here E = Number of edges, V = Number of vertices.
//
//Time complexity: O(E+V).
//
//Building the adjacency list will take O(E) operations, as we iterate over the list of edges once, and insert each edge into two lists.
//
//During the DFS traversal, each vertex will only be visited once. This is because we mark each vertex as visited as soon as we see it, and then we only visit vertices that are not marked as visited. In addition, when we iterate over the edge list of each vertex, we look at each edge once. This has a total cost of O(E+V).
//
//Space complexity: O(E+V).
//
//Building the adjacency list will take O(E) space. To keep track of visited vertices, an array of size O(V) is required. Also, the run-time stack for DFS will use O(V) space.

    int components = 0;
    public int countComponents(int n, int[][] edges) {

        boolean[] visited = new boolean[n];
        List<List<Integer>> adjList = new ArrayList<>();
        for(int i =0; i < n; i++) {
            adjList.add(new ArrayList<>());
        };

        for (int[] currEdge : edges) {
            int from = currEdge[0];
            int to = currEdge[1];

            adjList.get(from).add(to);
            adjList.get(to).add(from);
        }

        int res = 0;
        // Assuming nodes are labeled 0 to n-1, and adjList has size n
        for (int i = 0; i < adjList.size(); i++) {
            if (!visited[i]) {
                dfs(i, adjList, visited);
                res++; // one DFS = one connected component
            }
        }
        return res;
    }

    void dfs(int i, List<List<Integer>> adj, boolean[] visited) {
        visited[i] = true;

        for (int neighbor : adj.get(i)) {
            if (!visited[neighbor]) {
                dfs(neighbor, adj, visited);
            }
        }
    }
}
