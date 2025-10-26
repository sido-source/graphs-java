package prep;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");
    }
}

class Solution {

    // 1 2 3
    // 4 5 6
    // 7 8 9

    // 1 4 7
    // 2 5 8
    // 3 6 9

    // 7 4 1
    // 8 5 2
    // 9 6 3


    public void rotate(int[][] matrix) {
        int row = matrix.length;
        int col = matrix[0].length;

        // dwa obroty na skos  a ponizej wedlug osi oY
        for (int i = 0; i < row; i++) {
            for(int j = i + 1; j < col; j++) {

                if (i == j ) continue; // can be skipped

                // [1,3] => 3,1
                int tmp = matrix[j][i];
                matrix[j][i] = matrix[i][j];
                matrix[i][j] = tmp;
            }
        }


        for (int i =0 ; i<row ; i++) {
            for (int j=0; j < col/2 ; j++) {
                int tmp = matrix[i][j];
                matrix[i][j] = matrix[i][row-1-j];
                matrix[i][row-1-j] = tmp;
            }
        }
    }
}