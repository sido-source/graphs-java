package prep.dfs;

public class BattleshipInABoard {

    //419. Battleships in a Board
    // O(n*m) - for each element in matrix we iterate once

    //int[][] dir = new int[][]{{-1,0}, {0,1}};
    int horizontally = 0;
    int vertically = 1;
    int c,r;

    public int countBattleships(char[][] board) {

        r = board.length;
        c = board[0].length;
        int res = 0;

        for (int i=0; i < r; i++) {
            for (int j=0; j<c; j++) {
                if (board[i][j] == '.') continue;

                res++;
                if (j+1 < c && board[i][j+1] == 'X') {
                    dfs(i,j,board, horizontally);
                } else if (i+1 < r && board[i+1][j] == 'X') {
                    dfs(i,j,board, vertically);
                }
            }
        }

        return res;
    }


    void dfs(int row, int col, char[][] board, int directionIdx) {
        board[row][col] = '.';

        if (directionIdx == horizontally) {
            if (col+1 < c && board[row][col+1] == 'X') {
                dfs(row,col+1,board, horizontally);
            }
        }

        if (directionIdx == vertically) {
            if (row+1 < r && board[row+1][col] == 'X') {
                dfs(row+1,col,board, vertically);
            }
        }

        return;
    }
}
