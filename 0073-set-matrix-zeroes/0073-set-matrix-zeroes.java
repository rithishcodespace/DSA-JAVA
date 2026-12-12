// instead of creating a new marker matrix
// use first row (as row marker)
// use first col (as col marker)

// space: O(1)

class Solution {
    public void setZeroes(int[][] matrix) {
        boolean firstRow = false, firstCol = false;

        // check if first row and col has any zeros

        for(int i=0;i<matrix[0].length;i++){
            if(matrix[0][i] == 0)firstRow=true;
        }

        for(int i=0;i<matrix.length;i++){
            if(matrix[i][0] == 0)firstCol=true;
        }

        // mark rows and cols with 0, using first row and col
        for(int i=1;i<matrix.length;i++){
            for(int j=1;j<matrix[0].length;j++){
                if(matrix[i][j] == 0){
                    // mark row and col
                    matrix[i][0] = 0;
                    matrix[0][j] = 0;
                }
            }
        }

        // fill 0's
        for(int i=1;i<matrix.length;i++){
            for(int j=1;j<matrix[0].length;j++){
                if(matrix[i][0] == 0 || matrix[0][j] == 0){
                    matrix[i][j] = 0;
                }
            }
        }

        // if first or last row had 0, fill them
        if(firstRow){
            for(int i=0;i<matrix[0].length;i++){
                matrix[0][i] = 0;
            }
        }

        if(firstCol){
            for(int i=0;i<matrix.length;i++){
                matrix[i][0] = 0;
            }
        }
    }
}