package graphs.shortestpath;

import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;

/*
https://www.geeksforgeeks.org/count-ways-to-reach-destination-of-given-graph-in-minimum-time/
 */
public class J008CountNoOfShortestPaths {

    private static int mod = ((int)1e9 + 7);
    public int[] totalShortestPaths(List<List<int[]>> adjList, int V, int src, int dest) {
        long[] dist = new long[V];
        Arrays.fill(dist, Long.MAX_VALUE);
        int[] paths = new int[V];

        dist[src] = 0;
        paths[src] = 1;

        Queue<int[]> pq = new PriorityQueue<>((a, b) -> a[1] - b[1]);
        pq.add(new int[]{src, 0});

        while(!pq.isEmpty()) {
            int node = pq.peek()[0];
            int distance = pq.peek()[1];
            pq.poll();

            if(distance > dist[node])continue;
            // there is lot of difference between using
            // distance > dist[node] and visited[node]
            // for this counting problem, distance > dist[node] is very good and the visited[node] will cause wrong answer.
            for(int[] v : adjList.get(node)) {
                int child = v[0], weight = v[1];
                if(dist[child] > dist[node] + weight) {
                    dist[child] = (dist[node] + weight)%mod;
                    paths[child] = paths[node];
                    pq.add(new int[]{child, (int)dist[child]} );
                } else if(dist[child] == dist[node] + weight) {
                    paths[child] += paths[node];
                }
            }
        }

        return paths;
    }
}
