class Solution {
    int[][] dir = {{-1,0},{1,0},{0,-1},{0,1}};
    public boolean exist(char[][] board, String word) {
        int[][] visited = new int[board.length][board[0].length];
        for(int i=0;i<board.length;i++){
            for(int j=0;j<board[0].length;j++){
                if(board[i][j] == word.charAt(0)){
                    visited[i][j] = 1;
                    if(bfs(i, j, 0, board, word, visited)){
                        return true;
                    }
                    visited[i][j] = 0;
                }
            }
        }

        return false;
    }
    public boolean bfs(int r, int c, int idx, char[][] board, String word, int[][] visited){
        if (board[r][c] != word.charAt(idx)) return false;

        // We have matched the final character
        if (idx == word.length() - 1) return true;

        boolean result = false;

        if(board[r][c] == word.charAt(idx)){
            for(int[] d : dir){
                int nr = r+d[0];
                int nc = c+d[1];

                if(nr >= 0 && nr < board.length && nc >= 0 && nc < board[0].length && visited[nr][nc] == 0){
                    visited[nr][nc] = 1;
                    result = result || bfs(nr, nc, idx+1, board, word, visited);
                    // backtrack
                    visited[nr][nc] = 0;
                }
            }
        }
        
        return result;
    }
}