package graphs.shortestpath;

import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;

/*
https://www.geeksforgeeks.org/path-with-smallest-product-of-edges-with-weight-1/
 */
public class J010SmallestProductPath {

    public int[] smallestProduct(List<List<int[]>> adjList, int V, int src, int dest) {
        int[] dist = new int[V];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 1; //since product

        Queue<int[]> pq = new PriorityQueue<>((a, b) -> a[1] - b[1]);
        pq.add(new int[]{src, 1});

        while(!pq.isEmpty()) {
            int node = pq.peek()[0];
            int distance = pq.peek()[1];
            if(dist[node] < distance)continue;
            for(int[] v : adjList.get(node)) {
                int child = v[0], weight = v[1];
                if(dist[child] > dist[node]*weight) {
                    dist[child] = dist[node]*weight;
                    pq.add(new int[]{child, dist[child]});
                }
            }
        }
        return dist;
    }
}
