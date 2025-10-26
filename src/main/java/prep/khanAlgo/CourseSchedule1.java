package prep.khanAlgo;

import java.util.*;

public class CourseSchedule1 {

    //A list of prerequisites where each pair [a, b] means to take course a, you must first take course b (so there’s a directed edge b → a)

    public boolean canFinish(int numCourses, int[][] prerequisites) {
        // Step 1: Build adjacency list
        Map<Integer, List<Integer>> adj = new HashMap<>();
        for (int i = 0; i < numCourses; i++) {
            adj.put(i, new ArrayList<>());
        }

        // Step 2: Build graph and indegree array
        int[] inDegree = new int[numCourses];
        for (int[] pre : prerequisites) {
            int to = pre[0];   // course to take
            int from = pre[1]; // prerequisite course
            adj.get(from).add(to);
            inDegree[to]++;
        }

        // Step 3: Queue for courses with no prerequisites
        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < numCourses; i++) {
            if (inDegree[i] == 0) {
                queue.offer(i);
            }
        }

        // Step 4: BFS (Topological Sort)
        int count = 0;
        while (!queue.isEmpty()) {
            int course = queue.poll();
            count++;

            for (int nextCourse : adj.get(course)) {
                inDegree[nextCourse]--;
                if (inDegree[nextCourse] == 0) {
                    queue.offer(nextCourse);
                }
            }
        }

        // Step 5: Check if all courses processed
        return count == numCourses;
    }

    public static void main(String[] args) {
        CourseSchedule1 sol = new CourseSchedule1();
        int numCourses = 4;
        int[][] prerequisites = {{1,0},{2,1},{3,2}};
        System.out.println(sol.canFinish(numCourses, prerequisites)); // true
    }
}
