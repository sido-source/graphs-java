package prep.khanAlgo;

import java.util.*;

public class CourseSchedule2 {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        // Step 1: Build adjacency list
        Map<Integer, List<Integer>> adj = new HashMap<>();
        for (int i = 0; i < numCourses; i++) {
            adj.put(i, new ArrayList<>());
        }

        // Step 2: Build graph + in-degree array
        int[] inDegree = new int[numCourses];
        for (int[] pre : prerequisites) {
            int to = pre[0];   // course to take
            int from = pre[1]; // prerequisite
            adj.get(from).add(to);
            inDegree[to]++;
        }

        // Step 3: Queue of courses with no prerequisites
        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < numCourses; i++) {
            if (inDegree[i] == 0) {
                queue.offer(i);
            }
        }

        // Step 4: BFS (Topological Sort)
        int[] order = new int[numCourses];
        int index = 0;

        while (!queue.isEmpty()) {
            int course = queue.poll();
            order[index++] = course;

            for (int next : adj.get(course)) {
                inDegree[next]--;
                if (inDegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        // Step 5: Check for cycle
        if (index != numCourses) {
            return new int[0]; // cycle found → impossible
        }

        return order;
    }

    public static void main(String[] args) {
        CourseSchedule2 courseSchedule2 = new CourseSchedule2();

        int numCourses = 4;
        int[][] prerequisites = {{1,0},{2,0},{3,1},{3,2}};
        System.out.println(Arrays.toString(courseSchedule2.findOrder(numCourses, prerequisites)));
        // Possible output: [0,1,2,3] or [0,2,1,3]
    }
}
