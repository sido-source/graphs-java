package prep.dfs;

import java.util.ArrayList;
import java.util.List;

public class PacificAtlanticWaterFlow {

    static int[][] dir = new int[][]{{-1,0},{1,0},{0,-1},{0,1}};
    static int row = 0;
    static int col = 0;
    static int[][] orgMatrix;

    public static List<List<Integer>> pacificAtlantic(int[][] matrix) {

        orgMatrix = matrix;
        row = matrix.length;
        col = matrix[0].length;

        if (row == 0 || col == 0) {
            return List.of();
        }

        boolean[][] pacificReachable = new boolean[row][col];
        boolean[][] atlanticReachable = new boolean[row][col];

        // now we have to fill out the pacificReachable and atlanticReachable matrices
        // so we have to go from border to center and pay attention that flow from border
        // can flow if the next element is greater as we change the logic

        for (int i =0 ; i < row; i++) {
            dfs(i, 0, pacificReachable);
            dfs(i, col - 1, atlanticReachable);
        }

        for(int i =0; i < col; i++) {
            dfs(0, i, pacificReachable);
            dfs(row - 1, i, atlanticReachable);
        }


        // summing up common part
        List<List<Integer>> res = new ArrayList<>();
        for (int i =0; i < row ; i++) {
            for (int j = 0; j<col; j++) {
                if (pacificReachable[i][j] == true && atlanticReachable[i][j]==true) {
                    res.add(List.of(i,j));
                }
            }
        }

        return res;
    }

    static void dfs(int r, int c, boolean[][] reachable) {
        reachable[r][c] = true;

        for (int[] currDir : dir) {
            int newR = r + currDir[0];
            int newC = c + currDir[1];

            if (
                    newR >= 0 && newR < row &&
                            newC >= 0 && newC < col &&
                            !reachable[newR][newC] &&
                            orgMatrix[newR][newC] >= orgMatrix[r][c]
            ) {
                dfs(newR, newC, reachable);
            }
        }
    }


    public static void main(String[] args) {
        int[][] m = new int[][]{{1,2,2,3,5},{3,2,3,4,4},{2,4,5,3,1},{6,7,1,4,5},{5,1,1,2,4}};
        List<List<Integer>> res = pacificAtlantic(m);
        System.out.println(res);

        // res expected : [[0,4],[1,3],[1,4],[2,2],[3,0],[3,1],[4,0]]
    }
}
