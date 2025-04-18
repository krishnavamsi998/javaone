package graphs.connectivity;

import java.util.ArrayList;
import java.util.List;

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
                low[node] = Integer.min(low[node], disc[child]);
            }
        }
    }
    public List<List<Integer>> criticalConnections(int n, List<List<Integer>> connections) {
        List<List<Integer>> adjList = makeAdjList(connections, n);
        int[] disc = new int[n], low = new int[n];
        boolean[] visited = new boolean[n];
        List<List<Integer>> ae = new ArrayList<>();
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
