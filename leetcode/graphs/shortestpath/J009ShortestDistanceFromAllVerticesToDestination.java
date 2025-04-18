package graphs.shortestpath;

import java.util.*;

/*
https://www.geeksforgeeks.org/shortest-paths-from-all-vertices-to-a-destination/
 */
public class J009ShortestDistanceFromAllVerticesToDestination {

    public int[] shortestDistance(List<List<int[]>> adjList, int V, int dest) {
        List<List<int[]>> revList = getRevAdjList(adjList, V);

        int[] dist = new int[V];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[dest] = 0;

        boolean[] visited = new boolean[V];

        Queue<int[]> pq = new PriorityQueue<>((a, b) -> a[1] - b[1]);
        pq.add(new int[]{dest, 0});

        for(int i = 0; i<V-1; i++) {
            int node = pq.peek()[0];
            pq.poll();

            if(visited[node]) {
                i--;continue;
            }
            visited[node] = true;

            for(int[] v : revList.get(node)) {
                int child = v[0], weight = v[1];
                if(dist[child] > dist[node] + weight) {
                    dist[child] = dist[node] + weight;
                    pq.add(new int[]{child, dist[child]});
                }
            }
        }

        return dist;
    }

    private List<List<int[]>> getRevAdjList(List<List<int[]>> adjList, int V) {
        List<List<int[]>> revAdjList = new ArrayList<>(V);
        for(int i = 0; i<V; i++)revAdjList.add(new ArrayList<>());
        for(int u = 0; u<V; u++) {
            for(int[] edge : adjList.get(u)) {
                int v = edge[0], w = edge[1];
                revAdjList.get(v).add(new int[]{u, w});
            }
        }
        return revAdjList;
    }
}
