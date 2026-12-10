// bfs - each level should be of different color
// dfs - parent and child should not be of same color

// 0 - not visited, 1 - green, 2 - red

class Solution {
    public boolean isBipartite(int[][] graph) {
        int[] color = new int[graph.length];

        for(int i=0;i<graph.length;i++){
            if(color[i] == 0){
                color[i] = 1;
                if(!dfs(graph, i, color))return false;
            }
        }

        return true;
    }
    public boolean dfs(int[][] graph, int node, int[] color){
        for(int i=0;i<graph[node].length;i++){
            if(color[graph[node][i]] == 0){
                int parentColor = color[node];
                int childColor = parentColor == 1 ? 2 : 1;

                color[graph[node][i]] = childColor;
                if(!dfs(graph, graph[node][i], color))return false;
            }
            else if(color[node] == color[graph[node][i]]){
                return false;
            }
        }

        return true;
    }
}