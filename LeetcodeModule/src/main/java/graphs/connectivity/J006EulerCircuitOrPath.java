package graphs.connectivity;


import java.util.ArrayList;
import java.util.List;

/*
https://www.geeksforgeeks.org/problems/euler-circuit-and-path/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card
*/
public class J006EulerCircuitOrPath {

    private boolean isConnected(List<List<Integer>> adjList) {
        int n = adjList.size();
        boolean[] visited = new boolean[n];

        int start = 0;
        for(int i = 0; i<n; i++){
            if(adjList.get(i).size() == 0){
                visited[i] = true;
            } else {
                start = i;
            }
        }

        dfs(adjList, start, visited);
        for(int i = 0; i<n; i++)if(!visited[i])return false;
        return true;

    }

    private void dfs(List<List<Integer>> adjList, int node, boolean[] visited) {
        visited[node] = true;
        for(int child : adjList.get(node)) {
            if(visited[child])continue;
            dfs(adjList, child, visited);
        }
    }


    public int isEulerCircuit(int V, List<Integer>[] adj) {
        List<List<Integer>> adjList = getAdjList(adj, V);

        if(!isConnected(adjList))return 0;

        int oddCount = 0, evenCount = 0;
        for(int i = 0; i<V; i++) {
            if(adjList.get(i).size()%2 == 0) evenCount++;
            else oddCount++;
        }

        if(oddCount == 0)return 2;
        else if(oddCount == 2)return 1;
        return 0;

    }


    private List<List<Integer>> getAdjList(List<Integer>[] adj, int n) {
        List<List<Integer>> adjList = new ArrayList<>(n);
        for(int i = 0; i<n; i++)adjList.add(adj[i]);
        return adjList;
    }
}
