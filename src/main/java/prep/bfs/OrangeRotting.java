package prep.bfs;

import java.util.LinkedList;

public class OrangeRotting {

    public int orangesRotting(int[][] grid) {

        int r = grid.length;
        int c = grid[0].length;
        int[][] dir = new int[][]{{1,0},{-1,0},{0,1},{0,-1}};
        int rotten = 0;
        int fresh = 0;

        LinkedList<int[]> q = new LinkedList<>();

        for (int i =0; i < r; i++) {
            for (int j=0; j < c; j++) {
                if (grid[i][j] == 2) {
                    rotten++;
                    q.add(new int[]{i,j});
                } else if (grid[i][j] == 1) {
                    fresh++;
                }
            }
        }


        if(fresh == 0) return 0;

        if (rotten == 0) return -1;

        int res=-1; // important !!

        while(!q.isEmpty()) {

            int s = q.size();

            for (int i = 0 ; i < s ; i++) {
                int[] curr = q.poll();

                for (int[] currD : dir) {
                    int newR = curr[0] + currD[0];
                    int newC = curr[1] + currD[1];

                    if (
                            newR >= 0 && newR < r
                                    && newC >= 0 && newC < c
                                    && grid[newR][newC] == 1
                    ) {
                        grid[newR][newC] = 2;
                        fresh--;
                        q.add(new int[]{newR,newC});
                    }
                }
            }

            res++;
        }

        if (fresh == 0){
            return res;
        } else {
            return -1;
        }
    }
}
