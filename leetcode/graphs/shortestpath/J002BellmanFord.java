package graphs.shortestpath;

import java.nio.channels.Pipe;
import java.util.*;

/*
https://www.geeksforgeeks.org/problems/distance-from-the-source-bellman-ford-algorithm/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card

1. edge list is best for bellman ford.
2. for some reason, the bfs approach for bellman ford is working for cpp but not for java. Check if bfs for bellman ford is even possible or not.
3. Time complexity - O(VE)
4. For directed negative weight graph - for negative cycle, it will detect the presence of negative cycle.
5. Works for both directed and undirected graphs with negative weights
6. If the graph is unweighted, it is between to use bfs
7. If the graph doesn't have negative weights, it's better to use Dijkstra
 */

public class J002BellmanFord {

    public int[] bellmanFord(int V, int[][] edges, int src) {
        int[] dist = new int[V];
        Arrays.fill(dist, (int) 1e8);
        dist[src] = 0;

        for(int i=0; i<V; i++) {
            for(int[] edge : edges) {
                int u = edge[0], v = edge[1], w = edge[2];
                if(dist[u] != 1e8 && dist[v] > dist[u] + w) {
                    if(i == V - 1)return new int[]{-1};
                    dist[v] = dist[u] + w;
                }
            }
        }
        return dist;

    }
}


//class Solution {
//    int[] bellmanFord(int V, int[][] edges, int src) {
//        List<List<int[]>> adjList = getAdjList(edges, V);
//
//        int[] dist = new int[V];
//        Arrays.fill(dist, (int)1e8);
//        dist[src] = 0;
//
//        Queue<Integer> pq = new ArrayDeque<>();
//        pq.offer(src);
//
//        for(int i = 0; i<V; i++) {
//            int size = pq.size();
//            while(size-- != 0) {
//                int u = pq.poll();
//                for(int[] child : adjList.get(u)) {
//                    int v = child[0], weight = child[1];
//                    if(dist[v] > dist[u] + weight) {
//                        if(i == V-1)return new int[]{-1};
//                        dist[v] = dist[u] + weight;
//                        pq.add(v);
//                    }
//                }
//            }
//        }
//
//        return dist;
//    }
//    static private List<List<int[]>> getAdjList(int[][] edges, int V) {
//        List<List<int[]>> adjList = new ArrayList<>(V);
//        for(int i = 0; i<V; i++) adjList.add(new ArrayList<>());
//        for(int[] edge : edges) {
//            int u = edge[0], v = edge[1], w = edge[2];
//            adjList.get(u).add(new int[]{v, w});
//        }
//        return adjList;
//    }
//}
