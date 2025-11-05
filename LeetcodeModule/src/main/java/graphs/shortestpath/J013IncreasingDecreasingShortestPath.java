package graphs.shortestpath;

import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;

/*
https://www.geeksforgeeks.org/shortest-path-from-source-to-destination-such-that-edge-weights-along-path-are-alternatively-increasing-and-decreasing/

Intuition:
Do the shortest path Dijkstra as usual but with a condition.
condition: Before taking the edge, check if the check is increasing/decreasing relative to the previous edge based on a flag.
 */
public class J013IncreasingDecreasingShortestPath {

    private class Node {
        int dest, distance, weight, flag;
        Node(int dest, int distance, int w, int flag) {
            this.dest = dest;
            this.distance = distance;
            this.weight = w;
            this.flag = flag;
        }
    }
    public int shortestAlternatingPath(List<List<int[]>> adjList, int V, int src, int dest) {
        int[][] dist = new int[2][V];
        Arrays.fill(dist[0], Integer.MAX_VALUE);
        Arrays.fill(dist[1], Integer.MAX_VALUE);
        dist[0][src] = 0; dist[1][src] = 0;
        
        Queue<Node> pq = new PriorityQueue<>((a, b) -> a.weight - b.weight);
        pq.add(new Node(src, 0, 0, -1));
        //flag 0 mean decreasing, next edge should be less than w (ignore for src node)
        //flag 1 mean increasing, next edge should be greater than w (ignore for src node)

        while(!pq.isEmpty()) {
            Node node = pq.poll();
            int u = node.dest, distance = node.distance, weight = node.weight, flag = node.flag;
            if(u == dest) return distance;
            for(int[] child : adjList.get(u)) {
                int v = child[0], w = child[1];
                if(flag == -1) {
                    if(dist[0][v] > distance + w) {
                        dist[0][v] = distance + w;
                        pq.add(new Node(v, dist[0][v], w, 0));
                    }
                    if(dist[1][v] > distance + w) {
                        dist[1][v] = distance + w;
                        pq.add(new Node(v, dist[1][v], w, 1));
                    }
                } else {
                    if(flag == 0 && w < weight) {
                        if(dist[0][v] > distance + w) {
                            dist[0][v] = distance + w;
                            pq.add(new Node(v, dist[0][v], w, 1));
                        }
                    } else if(flag == 1 && w > weight) {
                        if(dist[1][v] > distance + w) {
                            dist[1][v] = distance + w;
                            pq.add(new Node(v, dist[1][v], w, 0));
                        }
                    }
                }
            }
        }

        return -1;
    }
}
