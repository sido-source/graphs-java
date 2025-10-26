package prep.union;

public class SimplestDsu_WithPathCompression {
    int[] parent;
    int nodes; // number of usable nodes (1..nodes)

    public SimplestDsu_WithPathCompression(int nodes) {
        this.nodes = nodes;
        parent = new int[nodes + 1]; // support 1-indexed nodes
        for (int i = 0; i <= nodes; i++) {
            parent[i] = i; // each node is its own parent initially
        }
    }

    int find(int node) {
        if (node <= 0 || node > nodes) {
            throw new IllegalArgumentException("node out of range: " + node);
        }
        if (parent[node] != node) {
            // path compression ; make parent of node point to the ultimate component root directly (we can have many components))
            parent[node] = find(parent[node]);
        }
        return parent[node];
    }

    void union(int nodeA, int nodeB) {
        int rA = find(nodeA);
        int rB = find(nodeB);

        if (rA == rB) {
            return; // already in same set
        }

        parent[rA] = rB;
    }

    public static void main(String[] args) {
        SimplestDsu_WithPathCompression dsu = new SimplestDsu_WithPathCompression(10);
        dsu.union(1,2);
        dsu.union(2,3);
        dsu.union(4,5);
        dsu.union(6,7);
        dsu.union(5,6);
        dsu.union(3,7);

        System.out.println(dsu.find(1)); // root of set containing 1
        System.out.println(dsu.find(4)); // root of set containing 4
        System.out.println(dsu.find(8)); // 8 is its own root
    }
}
