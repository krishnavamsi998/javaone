package graphs.shortestpath;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;

/*
https://leetcode.com/problems/minimum-weighted-subgraph-with-the-required-paths/
 */
class MinimumWeightedSubgraphWithRequiredPaths {
    private static long MX = Long.MAX_VALUE;
    public long minimumWeight(int n, int[][] edges, int src1, int src2, int dest) {
        List<List<int[]>> adjList = getAdjList(edges, n);
        long[] dist1 = dijkstra(adjList, n, src1);
        long[] dist2 = dijkstra(adjList, n, src2);

        List<List<int[]>> reverseAdjList = getReverseAdjList(edges, n);
        long[] dist3 = dijkstra(reverseAdjList, n, dest);

        long answer = MX;
        for(int k = 0; k < n; k++) {
            if(dist1[k] == MX || dist2[k] == MX || dist3[k] == MX)continue;
            answer = Math.min(answer, dist1[k] + dist2[k] + dist3[k]);
        }
        return answer == MX ? -1 : answer;
    }


    private List<List<int[]>> getAdjList(int[][] edges, int V) {
        List<List<int[]>> adjList =new ArrayList<>(V);
        for(int i = 0; i<V; i++) adjList.add(new ArrayList<>());
        for(int[] edge : edges) {
            int u = edge[0], v = edge[1], w = edge[2];
            adjList.get(u).add(new int[]{v, w});
        }
        return adjList;
    }

    private List<List<int[]>> getReverseAdjList(int[][] edges, int V) {
        List<List<int[]>> adjList =new ArrayList<>(V);
        for(int i = 0; i<V; i++) adjList.add(new ArrayList<>());
        for(int[] edge : edges) {
            int u = edge[0], v = edge[1], w = edge[2];
            adjList.get(v).add(new int[]{u, w});
        }
        return adjList;
    }


    private long[] dijkstra(List<List<int[]>> adjList, int V, int src) {
        long[] dist = new long[V];
        Arrays.fill(dist, MX);
        dist[src] = 0;

        PriorityQueue<long[]> pq = new PriorityQueue<long[]>( (a, b) -> Long.compare(a[1], b[1]));
        pq.offer(new long[]{src, 0});

        while(!pq.isEmpty()) {
            long[] node = pq.poll();
            int u = (int)node[0];
            long distToU = node[1];
            if(distToU > dist[u])continue;
            for(int[] child : adjList.get(u)) {
                int v = child[0];
                long w = child[1];
                if(dist[v] > dist[u] + w) {
                    dist[v] = dist[u] + w;
                    pq.offer(new long[]{v, dist[v]});
                }
            }
        }

        return dist;
    }
}
