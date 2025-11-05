package graphs.connectivity;

import java.util.ArrayList;
import java.util.List;

/*
https://leetcode.com/problems/critical-connections-in-a-network/description/

 */
public class J002ArticulationEdgesTarjan {

    private void tarjan(List<List<Integer>> adjList, int parent, int node, int time, int[] disc, int[] low, boolean[] visited, List<List<Integer>> ae) {
        visited[node] = true;
        disc[node] = low[node] = ++time;
        for(int child : adjList.get(node)) {
            if(!visited[child]) {
                tarjan(adjList, node, child, time, disc, low, visited, ae);
                low[node] = Integer.min(low[node], low[child]);
                if(low[child] > disc[node]) {
                    ae.add(List.of(node, child));
                }
            }
            else if(child != parent) {
                //1. In directed graph, if there is a back edge, this condition should be removed.
                //2. If it is a directed graph, this condition is optional unless there are back edges.
                //3. In directed graph, ideally this condition should not exist for AE.
                //4. For undirected graph, this condition is essential.
                low[node] = Integer.min(low[node], disc[child]);
            }
        }
    }
    public List<List<Integer>> criticalConnections(int n, List<List<Integer>> connections) {
        List<List<Integer>> adjList = makeAdjList(connections, n);
        int[] disc = new int[n], low = new int[n];
        boolean[] visited = new boolean[n];
        List<List<Integer>> ae = new ArrayList<>();
        //We don't require Set here because every edge is processed only one time.
        for(int i = 0; i<n; i++) {
            if(!visited[i]) {
                tarjan(adjList, -1, i, 0, disc, low, visited, ae);
            }
        }

        return ae;
    }

    private List<List<Integer>> makeAdjList(List<List<Integer>> edges, int n) {
        List<List<Integer>> adjList = new ArrayList<>(); //never do new ArrayList<>(Collections.nCopies(n, new ArrayList<>());
        for(int i = 0; i<n; i++)adjList.add(new ArrayList<>());
        for(List<Integer> edge : edges) {
            adjList.get(edge.get(0)).add(edge.get(1));
            adjList.get(edge.get(1)).add(edge.get(0));
        }
        return adjList;
    }
}
