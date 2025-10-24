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
    int[] parent;
    int[] size;

    private int getParent(int node)
    {
        if(node != parent[node])
        {
            node = getParent(parent[node]);
        }

        return node;
    }

    private void union(int nodeA, int nodeB)
    {
        int parentA = getParent(nodeA);
        int parentB = getParent(nodeB);

        if(size[parentA] >= size[parentB])
        {
            size[parentA] += size[parentB];
            parent[parentB] = parentA;
        }
        else
        {
            size[parentB] += size[parentA];
            parent[parentA] = parentB;
        }
    }


    public int countComponents(int n, int[][] edges) {

        parent = new int[n];
        size = new int[n];
        for(int i = 0; i < n;i++)
        {
            parent[i] = i;
            size[i] = 1;
        }

        int e = edges.length;
        for(int i = 0;i < e;i++)
        {
            union(edges[i][0], edges[i][1]);
        }

        int cnt = 0;

        for(int i = 0;i < n;i++)
        {
            if(parent[i] == i){
                cnt++;
            }
        }

        return cnt;

    }
}
