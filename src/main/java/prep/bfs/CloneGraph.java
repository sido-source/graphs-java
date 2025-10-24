package prep.bfs;

import prep.utils.Node;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;

public class CloneGraph {

    // copied from leetcode
    public static Node cloneGraph(Node node) {
        if (node == null) {
            return node;
        }

        // Hash map to save the visited node and it's respective clone
        // as key and value respectively. This helps to avoid cycles.
        HashMap<Node, Node> visited = new HashMap();

        // Put the first node in the queue
        LinkedList<Node> queue = new LinkedList<Node>();
        queue.add(node);
        // Clone the node and put it in the visited dictionary.
        visited.put(node, new Node(node.val, new ArrayList()));

        // Start BFS traversal
        while (!queue.isEmpty()) {

            Node parent = queue.remove();

            // Iterate through all the neighbors of the node "n"
            for (Node neighbor : parent.neighbors) {

                // 1. Clone the neighbor and put in the visited, if not present already
                // we have to add node1 -> node2 as child and then in node2 we have to add node1 as child
                if (!visited.containsKey(neighbor)) {
                    visited.put(neighbor, new Node(neighbor.val, new ArrayList()));
                    queue.add(neighbor);
                }

                // 2. Add the clone of the neighbor to the neighbors of the clone node "n".
                List<Node> clonedNeighbor = visited.get(parent).neighbors;
                clonedNeighbor.add(visited.get(neighbor));
            }
        }

        // Return the clone of the node from visited.
        return visited.get(node);
    }

    public static void main(String[] args) {
        Node node = new Node(1);
        Node node2 = new Node(2);
        Node node3 = new Node(3);
        Node node4 = new Node(4);

        node.neighbors = List.of(node2, node4);
        node2.neighbors = List.of(node, node3);
        node3.neighbors = List.of(node2, node4);
        node4.neighbors = List.of(node3, node);

        Node res = cloneGraph(node);
        System.out.println("res");
    }
}
