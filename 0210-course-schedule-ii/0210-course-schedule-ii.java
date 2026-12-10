// ques: Can I arrange all the courses so every prerequisite comes first?
// dfs topo sort

// 0,1,2

class Solution {
    Stack<Integer> stack = new Stack<>();
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        // create adj list
        List<List<Integer>> adj = new ArrayList<>();
        for(int i=0;i<numCourses;i++)adj.add(new ArrayList<>());
        for(int i=0;i<prerequisites.length;i++){
            adj.get(prerequisites[i][1]).add(prerequisites[i][0]);
        }

        int[] visited = new int[numCourses];

        for(int i=0;i<numCourses;i++){
            if(visited[i] == 0){
                dfs(i, adj, visited);
            }
        }

        // extract order from stack
        int[] result = new int[numCourses];

        if(stack.size() != numCourses)return new int[]{};

        int idx=0;
        while(!stack.isEmpty()){
            result[idx++] = stack.pop();
        }        

        return result;
    }
    public void dfs(int node, List<List<Integer>> adj, int[] visited){
        visited[node] = 1;

        for(int i=0;i<adj.get(node).size();i++){
            if(visited[adj.get(node).get(i)] == 0){
                dfs(adj.get(node).get(i), adj, visited);
            }
            else if(visited[adj.get(node).get(i)] == 1)return; // cycle
        }

        visited[node] = 2;
        stack.add(node);
    }
}