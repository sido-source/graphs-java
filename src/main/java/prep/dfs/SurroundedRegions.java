package prep.dfs;

public class SurroundedRegions {

    int[][] dir = new int[][]{{1,0}, {-1,0}, {0,-1},{0,1}};
    int row,col;
    char unchange = 'N';

    public void solve(char[][] board) {

        row = board.length;
        col = board[0].length;
        //boolean[][] visited = new boolean[row][col]; - we dont need this but we have to mark using unchange = 'N';

        for (int i=0; i<row ; i++) {
            dfs(i,0,board);
            dfs(i, col-1,board);
        }

        for (int i=0 ; i<col; i++) {
            dfs(0,i,board);
            dfs(row-1,i,board);
        }


        for(int i=0; i<row ; i++) {
            for(int j=0; j<col; j++) {
                if(board[i][j] == unchange) board[i][j] = 'O';
                else if(board[i][j] == 'O') board[i][j] = 'X';
            }
        }
    }

    void dfs(int r, int c, char[][] board) {
        if (board[r][c] != 'O') return;

        board[r][c] = unchange;
        for (int[] cdir : dir) {
            int newR = r + cdir[0];
            int newC = c + cdir[1];

            if (
                    newR >= 0 && newR < row &&
                            newC >= 0 && newC < col &&
                            board[newR][newC] == 'O'
            ) {
                dfs(newR, newC, board);
            }
        }
    }
}
