package prep.union;

public class NumberOfConnectedComponents {

    //Time complexity: O(V+E⋅α(n)).
    //
    //Iterating over every edge requires O(E) operations, and for every operation, we are performing the combine method which is O(α(n)), where α(n) is the inverse Ackermann function. We also require O(V) time to initialize the DSU arrays.
    //
    //Space complexity: O(V).
    //
    //Storing the representative/immediate-parent of each vertex takes O(V) space. Furthermore, storing the size of components also takes O(V) space.
    // copied from leetcode
    static int[] parent;
    static int[] rank;

    public static int getParent(int node) {
        if (node != parent[node]) {
            parent[node] = getParent(parent[node]); // path compression
        }

        // This bug is super common , returning node instead of ultimate root
        // that we calculated above using recursion, we did it to return it
        return parent[node];
    }

    public static void union(int nodeA, int nodeB) {
        int rootA = getParent(nodeA);
        int rootB = getParent(nodeB);

        if (rootA == rootB) return;

        if (rank[rootA] < rank[rootB]) {
            parent[rootA] = rootB;
        } else if (rank[rootA] > rank[rootB]) {
            parent[rootB] = rootA;
        } else {
            parent[rootB] = rootA;
            rank[rootA]++; // increase rank when two equal-height trees merge / two sets with same size
        }
    }

    public static int countComponents(int n, int[][] edges) {
        parent = new int[n];
        rank = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            rank[i] = 0;
        }

        for (int[] e : edges) {
            union(e[0], e[1]);
        }

        int cnt = 0;
        for (int i = 0; i < n; i++) {
            if (getParent(i) == i) {
                cnt++;
            }
        }
        return cnt;
    }

    public static void main(String[] args) {
        countComponents(5, new int[][]{{0,1},{1,2},{3,4}});
    }
}
