package prep.union;

public class GraphValidTree {
    public static boolean validTree(int n, int[][] edges) {
        if (edges.length != n - 1) return false;

        UnionFind uf = new UnionFind(n);
        for (int[] edge : edges) {
            if (!uf.union(edge[0], edge[1]))
                return false; // cycle detected
        }

        return uf.components == 1;
    }

    public static void main(String[] args) {

        boolean b = validTree(5, new int[][]{{0, 1}, {1, 2}, {2, 3}, {1, 3}, {1, 4}});
        System.out.println(b);

        //Input: n = 5, edges = [[0,1],[0,2],[0,3],[1,4]]
        //Output: true
    }
}

class UnionFind {
    public int[] parent;
    int[] rank;
    int components; // track number of disjoint sets by decreasing initial value in union method

    public UnionFind(int n) {
        components = n; // initially n separate nodes
        parent = new int[n];
        rank = new int[n];
        for (int i = 0; i < n; i++) parent[i] = i;
    }

    int find(int node) {
        if (node != parent[node]) {
            parent[node] = find(parent[node]);
        }
        return parent[node];
    }

    boolean union(int a, int b) {
        int rA = find(a);
        int rB = find(b);
        if (rA == rB) return false;

        if (rank[rA] < rank[rB]) {
            parent[rA] = rB;
        } else if (rank[rA] > rank[rB]) {
            parent[rB] = rA;
        } else {
            parent[rB] = rA;
            rank[rA]++;
        }
        components--; // ✅ one less component after union
        return true;
    }
}