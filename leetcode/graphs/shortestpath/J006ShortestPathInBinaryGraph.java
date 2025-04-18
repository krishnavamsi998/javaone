package graphs.shortestpath;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;

/*
https://www.geeksforgeeks.org/0-1-bfs-shortest-path-binary-graph/

Question: Given an unweighted, undirected graph (can contain positive cycles), find the shortest path from source
vertex to all other vertices.

 */
public class J006ShortestPathInBinaryGraph {

    public int[] shortestPath(int V, List<List<int[]>> adjList, int src) {
        int[] dist = new int[V];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;

        Deque<Integer> deque = new ArrayDeque<>();
        deque.add(src);

        while(!deque.isEmpty()) {
            int node = deque.pollFirst();
            for(int[] child : adjList.get(node)) {
                int v = child[0], w = child[1];
                if(dist[v] != Integer.MAX_VALUE) continue;
                dist[v] = dist[node] + w;
                if(w == 0)deque.addFirst(v);
                else deque.addLast(v);
            }
        }

        return dist;
    }
}
