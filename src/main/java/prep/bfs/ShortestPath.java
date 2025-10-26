package prep.bfs;

import java.util.LinkedList;
import java.util.Queue;

public class ShortestPath {
    // You might visit the same cell multiple times, each with a different number of obstacles removed.
    // state is only depend on : (row, col, obstaclesUsed)

    // Time Complexity: O(Row × Col × K)
    // Space Complexity: O(Row × Col × K)

    public int shortestPath(int[][] grid, int k) {
        int row = grid.length;
        int col = grid[0].length;

        // Optimization: if k is large enough, return Manhattan distance
        if (k >= row + col - 2) {
            return row + col - 2;
        }

        // 3D visited: [row][col][obstaclesUsed]
        boolean[][][] visited = new boolean[row][col][k + 1];
        int[][] dir = {{1,0}, {-1,0}, {0,1}, {0,-1}};

        Queue<Cell> q = new LinkedList<>();
        q.add(new Cell(0, 0, 0, 0));
        visited[0][0][0] = true;

        while (!q.isEmpty()) {
            Cell cell = q.poll();

            // First time reaching bottom-right is shortest path
            if (cell.row == row - 1 && cell.col == col - 1) {
                return cell.path;
            }

            for (int[] cDir : dir) {
                int newR = cell.row + cDir[0];
                int newC = cell.col + cDir[1];
                int newObstacles = cell.obstaclesSkiped;

                if (newR < 0 || newR >= row || newC < 0 || newC >= col) continue;

                if (grid[newR][newC] == 1) {
                    newObstacles++;
                }

                // Only proceed if within k and state not visited
                if (newObstacles <= k && !visited[newR][newC][newObstacles]) {
                    visited[newR][newC][newObstacles] = true;
                    q.add(new Cell(newR, newC, newObstacles, cell.path + 1));
                }
            }
        }
        return -1;
    }

    class Cell {
        int row, col, obstaclesSkiped, path;
        Cell(int row, int col, int obstaclesSkiped, int path) {
            this.row = row;
            this.col = col;
            this.obstaclesSkiped = obstaclesSkiped;
            this.path = path;
        }
    }
}
