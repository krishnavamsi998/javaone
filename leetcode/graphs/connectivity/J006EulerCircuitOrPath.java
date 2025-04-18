package graphs.connectivity;


import java.util.List;

/*
https://www.geeksforgeeks.org/problems/euler-circuit-and-path/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card
*/
public class J006EulerCircuitOrPath {

    private boolean isConnected(List<Integer> [] adj, int n) {
        int i = 0;
        for(; i<n; i++) {
            if(adj.length != 0)break;
        }
        if(i == n)return true;
        boolean[] visited = new boolean[n];
        dfs(adj, i, visited);
        for(i = 0; i<n; i++) {
            if(!visited[i] && adj[i].size() != 0)return false;
        }
        return true;
    }

    void dfs(List<Integer>[] adjList, int i, boolean[] visited) {
        visited[i] = true;
        for(int child : adjList[i]) {
            if(visited[child])continue;
            dfs(adjList, child, visited);
        }
    }
    public int isEulerCircuit(int V, List<Integer>[] adj) {
        if(!isConnected(adj, V))return 0;
        int oddCount =0;
        for(int i = 0; i<V; i++) {
            if(adj[i].size()%2 != 0)oddCount++;
            if(oddCount > 2)return 0;
        }
        if(oddCount == 1)return 0;
        return oddCount == 0? 2: 1;
    }
}
