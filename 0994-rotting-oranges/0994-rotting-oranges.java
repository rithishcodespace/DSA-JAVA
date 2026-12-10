// multi-source bfs

class Solution {
    public int orangesRotting(int[][] grid) {
        int minutes = 0, fresh = 0;
        int[][] dir = {{-1,0},{1,0},{0,-1},{0,1}};

        int[][] visited = new int[grid.length][grid[0].length];
        Queue<int[]> q = new LinkedList<>();

        // add rotten oranges to queue
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j] == 2){
                    q.add(new int[]{i, j});
                    visited[i][j] = 1;
                }
                if(grid[i][j] == 1)fresh++;
            }
        }

        if(fresh == 0)return 0;

        // rot other oranges via bfs
        while(!q.isEmpty()){
            int n = q.size();
            minutes++;

            for(int i=0;i<n;i++){
                int[] cell = q.poll();
                int r = cell[0], c = cell[1];

                for(int[] d : dir){
                    int nr = r+d[0];
                    int nc = c+d[1];

                    if(nr >= 0 && nr < grid.length && nc >= 0 && nc < grid[0].length && grid[nr][nc] == 1 && visited[nr][nc] == 0){
                        grid[nr][nc] = 2;
                        visited[nr][nc] = 1;

                        q.add(new int[]{nr, nc});
                        fresh--;
                    }
                }
            }
        }

        return (fresh != 0) ? -1 : minutes-1; // reduce last level, when no new oranges rott
    }
}