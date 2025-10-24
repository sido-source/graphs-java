package prep.utils;

import java.util.ArrayList;
import java.util.List;

public class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
//
//class Solution {
//    public int goodNodes(TreeNode root) {
//        if (root == null) return 0;
//        return goodNodesHelper(root, root.val);
//    }
//
//    private int goodNodesHelper(TreeNode node, int currentMax) {
//        if (node == null) return 0;
//
//        int count = 0;
//        if (node.val >= currentMax) {
//            count = 1;
//            currentMax = node.val;
//        }
//
//        count += goodNodesHelper(node.left, currentMax);
//        count += goodNodesHelper(node.right, currentMax);
//
//        return count;
//    }
//}
//
//class Solution {
//    // grid[row][col]
//    // row ∈ [0, grid.length)
//    // col ∈ [0, grid[0].length)
//    public int numIslands(char[][] grid) {
//
//        int row = grid.length;
//        int col = grid[0].length;
//        int island = 0;
//
//        for (int i = 0; i < row; i++) {
//            for (int j = 0; j < col; j++) {
//                if (grid[i][j] == '1') {  // char '1'
//                    dfs(i, j, grid);      // x = j (col), y = i (row)
//                    island++;
//                }
//            }
//        }
//        return island;
//    }
//
//
//    void dfs(int x, int y, char[][] grid) {
//        grid[x][y] = 0;
//        int[][] dir = new int[][]{{1,0},{-1,0},{0,1},{0,-1}};
//        for (int[] currDir: dir) {
//            int newX = x + currDir[0];
//            int newY = y + currDir[1];
//
//            if ( newX >= 0 && newX < grid.length &&
//                    newY >= 0 && newY < grid[0].length &&
//                    grid[newX][newY] == '1'
//            ) {
//                dfs(newX, newY, grid);
//            }
//        }
//    }
//}
//
//class Solution {
//    public void wallsAndGates(int[][] rooms) {
//
//        int r = rooms.length;
//        int c = rooms[0].length;
//        int[][] dir = new int[][]{{1,0},{-1,0}, {0,1}, {0,-1}};
//        int gates = 0;
//
//        LinkedList<int[]> q = new LinkedList<>();
//
//        for (int i =0; i < r ; i++) {
//            for (int j = 0; j < c ; j++) {
//                if (rooms[i][j] == 0) {
//                    gates++;
//                    q.add(new int[]{i,j});
//                }
//            }
//        }
//
//        if (gates == 0) return;
//
//        int time = 1;
//        while(!q.isEmpty()) {
//            int s = q.size();
//
//            for (int i = 0; i < s; i++) {
//                int[] curr = q.poll();
//                for (int[] cDir : dir) {
//                    int newR = curr[0] + cDir[0];
//                    int newC = curr[1] + cDir[1];
//
//                    if (
//                            newR >= 0 && newR<r
//                                    && newC >= 0 && newC < c
//                                    && rooms[newR][newC] > 1000000
//                    ) {
//                        rooms[newR][newC] = time;
//                        q.add(new int[]{newR,newC});
//                    }
//
//                }
//
//            }
//            time++;
//        }
//
//
//        return;
//    }
//}
//
//
//class Solution {
//    public int orangesRotting(int[][] grid) {
//
//        int r = grid.length;
//        int c = grid[0].length;
//        int[][] dir = new int[][]{{1,0},{-1,0},{0,1},{0,-1}};
//        int rotten = 0;
//        int fresh = 0;
//
//        LinkedList<int[]> q = new LinkedList<>();
//
//        for (int i =0; i < r; i++) {
//            for (int j=0; j < c; j++) {
//                if (grid[i][j] == 2) {
//                    rotten++;
//                    q.add(new int[]{i,j});
//                } else if (grid[i][j] == 1) {
//                    fresh++;
//                }
//            }
//        }
//
//
//        if(fresh == 0) return 0;
//
//        if (rotten == 0 && fresh > 0) return -1;
//
//        int res=0;
//        while(!q.isEmpty()) {
//
//            int s = q.size();
//
//            for (int i = 0 ; i < s ; i++) {
//                int[] curr = q.poll();
//
//                for (int[] currD : dir) {
//                    int newR = curr[0] + currD[0];
//                    int newC = curr[1] + currD[1];
//
//                    if (
//                            newR >= 0 && newR < r
//                                    && newC >= 0 && newC < c
//                                    && grid[newR][newC] == 1
//                    ) {
//                        grid[newR][newC] = 2;
//                        fresh--;
//                        q.add(new int[]{newR,newC});
//                    }
//                }
//            }
//
//            res++;
//        }
//
//        if (fresh == 0){
//            return --res; // ???
//        } else {
//            return -1;
//        }
//    }
//}
//
//
//class Solution {
//    private static final int[][] DIRECTIONS = new int[][]{{0, 1}, {1, 0}, {-1, 0}, {0, -1}};
//    private int numRows;
//    private int numCols;
//    private int[][] landHeights;
//
//    public List<List<Integer>> pacificAtlantic(int[][] matrix) {
//        // Check if input is empty
//        if (matrix.length == 0 || matrix[0].length == 0) {
//            return new ArrayList<>();
//        }
//
//        // Save initial values to parameters
//        numRows = matrix.length;
//        numCols = matrix[0].length;
//        landHeights = matrix;
//        boolean[][] pacificReachable = new boolean[numRows][numCols];
//        boolean[][] atlanticReachable = new boolean[numRows][numCols];
//
//        // Loop through each cell adjacent to the oceans and start a DFS
//        for (int i = 0; i < numRows; i++) {
//            // from most left side from top to bottom
//            dfs(i, 0, pacificReachable);
//            // from most right from top to bottom
//            dfs(i, numCols - 1, atlanticReachable);
//        }
//        for (int i = 0; i < numCols; i++) {
//            // from top left to right
//            dfs(0, i, pacificReachable);
//            // from bottom left to right
//            dfs(numRows - 1, i, atlanticReachable);
//        }
//
//        // Find all cells that can reach both oceans
//        List<List<Integer>> commonCells = new ArrayList<>();
//        for (int i = 0; i < numRows; i++) {
//            for (int j = 0; j < numCols; j++) {
//                if (pacificReachable[i][j] && atlanticReachable[i][j]) {
//                    commonCells.add(List.of(i, j));
//                }
//            }
//        }
//        return commonCells;
//    }
//
//    private void dfs(int row, int col, boolean[][] reachable) {
//        // This cell is reachable, so mark it
//        reachable[row][col] = true;
//        for (int[] dir : DIRECTIONS) { // Check all 4 directions
//            int newRow = row + dir[0];
//            int newCol = col + dir[1];
//            // Check if new cell is within bounds
//            if (newRow < 0 || newRow >= numRows || newCol < 0 || newCol >= numCols) {
//                continue;
//            }
//            // Check that the new cell hasn't already been visited
//            if (reachable[newRow][newCol]) {
//                continue;
//            }
//            // Check that the new cell has a higher or equal height,
//            // So that water can flow from the new cell to the old cell
//            if (landHeights[newRow][newCol] < landHeights[row][col]) {
//                continue;
//            }
//            // If we've gotten this far, that means the new cell is reachable
//            dfs(newRow, newCol, reachable);
//        }
//    }
//}