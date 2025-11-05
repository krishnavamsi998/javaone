package graphs.shortestpath;

import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;

/*
https://www.geeksforgeeks.org/multi-source-shortest-path-in-unweighted-graph/

Q. Suppose there are n towns connected by m bidirectional roads.
There are s towns among them with a police station.
We want to find out the distance of each town from the nearest police station.
If the town itself has one the distance is 0.


 */
public class J012MultiSourceShortestPath {

    public int[] shortestDistance(List<List<int[]>> adjList, int V, int[] sources) {
        int[] dist = new int[V];
        Arrays.fill(dist, Integer.MAX_VALUE);

        Queue<int[]> pq = new PriorityQueue<>((a, b) -> a[1] - b[1]);
        for(int i =0; i<sources.length; i++) {
            pq.add(new int[]{sources[i], 0});
            dist[i] = 0;
        }

        while(!pq.isEmpty()) {
            int node = pq.peek()[0];
            int distance = pq.peek()[1];
            pq.poll();
            if(dist[node] < distance) continue;

            for(int[] v : adjList.get(node)) {
                int child = v[0], weight = v[1];
                if(dist[child] > dist[node] + weight) {
                    dist[child] = dist[node] + weight;
                    pq.add(new int[]{child, dist[child]});
                }
            }
        }

        return dist;
    }
}
