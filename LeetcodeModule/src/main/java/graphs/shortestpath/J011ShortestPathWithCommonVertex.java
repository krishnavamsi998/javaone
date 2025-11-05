package graphs.shortestpath;

import java.util.*;

/*
https://www.geeksforgeeks.org/sum-of-shortest-distance-on-source-to-destination-and-back-having-at-least-a-common-vertex/

Q. Find the shortest path from src to dest and back to src from dest with at least one common vertex between those
two paths.

intuition: d[src][dest] + d[dest][src] = d[src][v] + d[v][dest] + d[dest][v] + d[v][src].
those d[v][dest] and d[v][src] can be found using Dijkstra in reverseAdjList
Why only search for one common vertex with the question says at least one common vertex?
if there are more than one common vertex, they will be included in the shortest paths from src to dest and dest to src.

 */
public class J011ShortestPathWithCommonVertex {

    private int[] dijkstra(List<List<int[]>> adjList, int V, int src) {
        int[] dist = new int[V];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;

        Queue<int[]> pq = new PriorityQueue<>((a, b) -> a[1] - b[1]);
        pq.add(new int[]{src, 0});

        while(!pq.isEmpty()) {
            int node = pq.peek()[0];
            int distance = pq.peek()[1];
            if(dist[node] < distance)continue;
            for(int[] v : adjList.get(node)) {
                int child = v[0], weight = v[1];
                if(dist[child] > dist[node] + weight) {
                    dist[child] = dist[node] + weight;
                }
            }
        }

        return dist;
    }
    public int shortestPath(List<List<int[]>> adjList, int V, int src, int dest) {
        List<List<int[]>> revAdjList = getRevAdjList(adjList, V);
        int[] d1 = dijkstra(adjList, V, src);
        int[] d2 = dijkstra(revAdjList, V, dest);
        int[] d3 = dijkstra(adjList, V, dest);
        int[] d4 = dijkstra(revAdjList, V, src);

        int answer = Integer.MAX_VALUE;
        for(int v = 0; v < V; v++) {
            if(v == src || v == dest)continue;
            answer = Math.min(answer, d1[v] + d2[v] + d3[v] + d4[v]);
        }
        return answer;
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
