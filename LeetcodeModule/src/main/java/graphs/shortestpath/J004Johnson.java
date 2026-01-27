package graphs.shortestpath;

import java.util.*;

/*
https://www.geeksforgeeks.org/problems/implementing-floyd-warshall2042/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card

1. Learn: https://www.geeksforgeeks.org/johnsons-algorithm/
2. time complexity: bellman ford + n times Dijkstra + V^2 iterations = VE + v^2 + V(V + E)logV = V(V + E)logV
 */
public class J004Johnson {
    public void shortestDistance(int[][] mat) {
        int V = mat.length;
        List<int[]> edges = new ArrayList<>();
        for(int i = 0; i<V; i++) {
            for(int j = 0; j<V; j++) {
                if(mat[i][j] != -1)edges.add(new int[]{i, j, mat[i][j]});
            }
        }

        int[] dist = bellmanFord(edges, V);
        nDijkstra(mat, dist);
    }

    private int[] bellmanFord(List<int[]> edges, int V) {
        for(int i =0; i<V; i++) edges.add(new int[]{V, i, 0});
        int[] dist = new int[V + 1];
        dist[V] = 0;

        for(int i = 0; i<V; i++) {
            for(int[] edge : edges) {
                int u = edge[0], v = edge[1], w = edge[2];
                if(dist[u] != Integer.MAX_VALUE && dist[v] > dist[u] + w) {
                    dist[v] = dist[u] + w;
                }
            }
        }
        return dist;
    }

    private void nDijkstra(int[][] mat, int[] dist) {
        int V = mat.length;
        List<List<int[]>> adjList = new ArrayList<>(V);
        for(int i = 0; i<V; i++)adjList.add(new ArrayList<>());
        for(int i = 0 ; i<V; i++) {
            for(int j = 0; j<V; j++) {
                if(mat[i][j] != -1) {
                    adjList.get(i).add(new int[]{j, mat[i][j] + dist[i] - dist[j]});
                }
            }
        }

        for(int i = 0; i<V; i++) {
            dijkstra(adjList, i, mat);
        }

        for(int i = 0 ; i<V; i++) {
            for(int j = 0; j<V; j++) {
                if(mat[i][j] != Integer.MAX_VALUE) {
                    mat[i][j] += dist[j] - dist[i];
                } else {
                    mat[i][j] = -1;
                }
            }
        }
    }

    private void dijkstra(List<List<int[]>> adjList, int src, int[][] mat) {
        int V = mat.length;
        boolean[] visited = new boolean[V];
        int[] dist = mat[src];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;

        Queue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));
        pq.offer(new int[]{src, 0});

        for(int i =0 ; i<V; i++) {
            if(pq.isEmpty())break;
            int u = pq.poll()[0];
            if(visited[u])continue;
            visited[u] = true;

            for(int[] child : adjList.get(u)) {
                int v = child[0], w = child[1];
                if(visited[v])continue;
                if(dist[v] > dist[u] + w) {
                    dist[v] = dist[u] + w;
                    pq.offer(new int[]{v, dist[v]});
                }
            }
        }
    }
}
