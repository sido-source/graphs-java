package prep.union;

import java.util.Arrays;

public class SimplestDsu {

    int[] parent;
    int nodes; // number of usable nodes (1..nodes)

    public SimplestDsu(int nodes) {
        this.nodes = nodes;
        parent = new int[nodes + 1]; // support 1-indexed nodes
        Arrays.fill(parent, -1);
    }

    int find(int node) {
        if (node <= 0 || node > nodes) {
            throw new IllegalArgumentException("node out of range: " + node);
        }

        // just iterative find without path compression - we focus to get the root
        while (parent[node] != -1) {
            node = parent[node];
        }

        return node;
    }

    void union(int nodeA, int nodeB) {
        int rA = find(nodeA);
        int rB = find(nodeB);

        if (rA == rB) {
            return; // already in same set
        }

        // make root of A point to root of B - so B becomes new ultimate root
        parent[rA] = rB;
    }

    public static void main(String[] args) {
        SimplestDsu dsu = new SimplestDsu(10);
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