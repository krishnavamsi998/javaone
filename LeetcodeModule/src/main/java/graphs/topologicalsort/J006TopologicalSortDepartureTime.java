package graphs.topologicalsort;

/*
https://www.geeksforgeeks.org/problems/topological-sort/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card
 */

import java.util.ArrayList;
import java.util.List;

public class J006TopologicalSortDepartureTime {

    private int time = 0;
    private void dfs(List<List<Integer>> adjList, int u, boolean[] visited, int[] departureTime) {
        visited[u] = true;
        for(int child : adjList.get(u)) {
            if(!visited[child])dfs(adjList, child, visited, departureTime);
        }
        departureTime[time++] = u;
    }
    public ArrayList<Integer> topoSort(int V, int[][] edges) {

        List<List<Integer>> adjList = getAdjList(edges, V);
        boolean[] visited = new boolean[V];
        int[] departureTime = new int[V];
        this.time = 0;

        for(int i = 0; i<V; i++) {
            if(!visited[i]) {
                dfs(adjList, i, visited, departureTime);
            }
        }

        ArrayList<Integer> answer = new ArrayList<>();
        for(int i = V-1; i>=0; i--) {
            answer.add(departureTime[i]);
        }

        return answer;
    }

    private static List<List<Integer>> getAdjList(int[][] edges, int V) {
        List<List<Integer>> adjList = new ArrayList<>(V);
        for(int i =0; i<V; i++) adjList.add(new ArrayList<>());

        for(int[] edge : edges) adjList.get(edge[0]).add(edge[1]);

        return adjList;
    }

}
