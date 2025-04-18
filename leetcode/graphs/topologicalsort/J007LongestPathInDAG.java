package graphs.topologicalsort;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

/*
https://www.geeksforgeeks.org/problems/longest-path-in-a-directed-acyclic-graph/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card
 */
public class J007LongestPathInDAG {

    public static int[] maximumDistance(int v, int e, int src, int[][] edges) {
        List<List<int[]>> adjList = getAdjlist(edges, v);
        int[] topo = getTopo(adjList, v).stream().mapToInt(Integer::intValue).toArray();

        int[] dist = new int[v];
        for(int i=0; i<v; i++) dist[i] = Integer.MIN_VALUE;
        dist[src] = 0;

        for(int u =0; u<v; u++) {
            int parent = topo[u];
            if(dist[parent] != Integer.MIN_VALUE) {
                for(int[] child : adjList.get(parent)) {
                    if(dist[child[0]] < dist[parent] + child[1]) {
                        dist[child[0]] = dist[parent] + child[1];
                    }
                }
            }
        }

        return dist;
    }

    private static List<Integer> getTopo(List<List<int[]>> adjList, int V) {
        int[] indegree = new int[V];
        for(List<int[]> children : adjList) {
            for(int[] child : children) {
                indegree[child[0]]++;
            }
        }

        Queue<Integer> q = new ArrayDeque<>();
        for(int i = 0; i<V; i++) {
            if(indegree[i] == 0)
                q.add(i);
        }

        List<Integer> answer = new ArrayList<>();
        while(!q.isEmpty()) {
            int node = q.poll();
            answer.add(node);
            for(int[] child : adjList.get(node)) {
                indegree[child[0]]--;
                if(indegree[child[0]] == 0)q.add(child[0]);
            }
        }

        return answer;
    }

    private static List<List<int[]>> getAdjlist(int[][] edges, int V) {
        List<List<int[]>> adjList = new ArrayList<>(V);
        for(int i = 0; i<V; i++) adjList.add(new ArrayList<>());
        for(int[] edge : edges) {
            adjList.get(edge[0]).add(new int[]{edge[1], edge[2]});
        }
        return adjList;
    }
}
