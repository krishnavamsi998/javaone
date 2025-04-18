package graphs.shortestpath;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Stack;

/*
https://www.geeksforgeeks.org/problems/shortest-path-in-undirected-graph/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card

1. shortest path in undirected weighted acyclic graph - Dijkstra
2. shortest path in directed weighted acyclic graph (DAG) - topological sort
3. shortest path in DAG with negative weights - bellman ford
3. shortest path in undirected unweighted acyclic graph - bfs/dfs
 */
public class J004ShortestPathInDAG {

    private void dfs(List<List<int[]>> adjList, int u, boolean[] visited, Stack<Integer> stack) {
        visited[u] = true;

        for(int[] child : adjList.get(u)) {
            if(!visited[child[0]])dfs(adjList, child[0], visited, stack);
        }
        stack.push(u);
    }
    public int[] shortestPath(int V, int E, int[][] edges) {
        List<List<int[]>> adjList = getAdjList(edges, V);
        boolean[] visited = new boolean[V];
        Stack<Integer> stack = new Stack<>();

        for(int i = 0; i<V; i++) {
            if(!visited[i])dfs(adjList, i, visited, stack);
        }

        int[] dist = new int[V];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[0] = 0;

        while(!stack.isEmpty()) {
            int u = stack.pop();
            if(dist[u] != Integer.MAX_VALUE) {
                for(int[] child : adjList.get(u)) {
                    int v = child[0], w = child[1];
                    if(dist[v] > dist[u] + w) {
                        dist[v] = dist[u] + w;
                    }
                }
            }
        }

        for(int i = 0; i<V; i++) if(dist[i] == Integer.MAX_VALUE) dist[i] = -1;
        return dist;
    }

    private List<List<int[]>> getAdjList(int[][] edges, int V) {
        List<List<int[]>> adjList = new ArrayList<>(V);
        for(int i = 0; i<V; i++) adjList.add(new ArrayList<>());
        for(int[] edge : edges) {
            int u = edge[0], v = edge[1], w = edge[2];
            adjList.get(u).add(new int[]{v, w});
        }

        return adjList;
    }
}
