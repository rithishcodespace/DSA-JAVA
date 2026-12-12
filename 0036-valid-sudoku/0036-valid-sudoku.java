class Solution {
    public boolean isValidSudoku(char[][] board) {
        // check each row and col
        for(int i=0;i<board.length;i++){
            for(int j=0;j<board[0].length;j++){
                if(check(board, i, j))return false;
            }
        }

        return true;
    }
    public boolean check(char[][] matrix, int r, int c){
        if(matrix[r][c] == '.') return false;

        // check row and col
        for(int i=0;i<9;i++){
            if(i!=c && matrix[r][i] == matrix[r][c])return true;
            if(i!=r && matrix[i][c] == matrix[r][c])return true;
        }

        // check 3*3
        int nr = (r/3)*3;
        int nc = (c/3)*3;

        for(int i=nr;i<nr+3;i++){
            for(int j=nc;j<nc+3;j++){
                if(i!=r && j!=c && matrix[i][j] == matrix[r][c])return true;
            }
        }

        return false;
    }
}