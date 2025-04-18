package graphs.shortestpath;

/*
learn: https://www.geeksforgeeks.org/shortest-path-unweighted-graph/

1. Time complexity -
    The inner for loop runs for 2E times - O(E)
    The outer while loop runs for V times - O(V)
    total - O(V + E)
    If the inner for loop's total iteration count is calculated, the outer while loop count should still need to be calculated
    It's as if the inner for loop has been taken out of the outer while loop
 */

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.List;
import java.util.Queue;

public class J005ShortestPathInUnweightedGraph {

    public void shortestPath(int V, List<List<Integer>> adjList, int src) {
        int[] parent = new int[V], dist = new int[V];
        Arrays.fill(parent, -1);
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;

        Queue<Integer> q = new ArrayDeque<>();
        q.offer(src);

        while(!q.isEmpty()) {
            int node = q.poll();
            //we are not checking visited[node] (dist[node]) because, no visited node will be added in the below for loop
            for(int child : adjList.get(node)) {
                if(dist[child] != Integer.MAX_VALUE)continue;
                //In bfs, we don't need to do if(dist[child] > dist[node] + w) since if the dist of child
                // is not Integer.MAX_VALUE, then the child is processed and no other path can give shorter distance.
                dist[child] = dist[node] + 1;
                parent[child] = node;
                q.offer(child);
            }
        }


    }
}
