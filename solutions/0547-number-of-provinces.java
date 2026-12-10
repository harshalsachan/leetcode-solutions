class Solution {

    public void dfs(int n, int[][] graph , int u , boolean[] visited){
        visited[u] = true;
        for(int v = 0 ; v<n ; v++ ) {
            if(graph[u][v] == 1 && !visited[v] ) {
                dfs(n,graph,v,visited);
            }
        }
    }
    public int findCircleNum(int[][] graph) {
        int n = graph.length;
        boolean[] visited = new boolean[n];
        int count = 0;
        for(int i = 0 ; i < n; i++) {
            if(!visited[i]){
                 dfs(n,graph,i,visited);
                 count++;
            }
        }
        return count;
    }
}
