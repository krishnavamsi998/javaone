package graphs.shortestpath;

import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;

/*
https://www.geeksforgeeks.org/widest-path-problem-practical-application-of-dijkstras-algorithm/
 */
class J007WidestPathModifiedDijkstra {
    public int widestPath(List<List<int[]>> adjList, int V, int src, int dest) {
        int[] width = new int[V];
        Arrays.fill(width, Integer.MIN_VALUE);
        //Max heap
        Queue<int[]> pq = new PriorityQueue<>((a, b) -> b[1] - a[1]);
        pq.add(new int[]{src, Integer.MAX_VALUE});
        width[src] = Integer.MAX_VALUE;
        //imagine a dummy node connecting to src node with an infinite edge
        while(!pq.isEmpty()) {
            int node = pq.peek()[0];
            int currentWidth = pq.peek()[1];
            pq.poll();

            if(node == dest) return currentWidth;
            if(width[node] > currentWidth)continue; //stale edge
            for(int[] v : adjList.get(node)) {
                int child = v[0], weight = v[1];
                int newWidth = Math.min(currentWidth, weight);
                if(newWidth > width[child]) {
                    width[child] = newWidth;
                    pq.add(new int[]{child, newWidth});
                }
            }
        }
        return -1;
    }
}


class J007Kruskal {

    private class DSU {
        int[] parent, rank;
        DSU(int n) {
            parent = new int[n];
            rank = new int[n];
            Arrays.fill(parent, -1);
        }

        int find(int x) {
            if(parent[x] != -1)return parent[x] = find(parent[x]);
            return x;
        }

        boolean union(int x, int y) {
            int xroot = find(x);
            int yroot = find(y);
            if(xroot == yroot)return false;
            if(rank[xroot] == rank[yroot]) {
                parent[yroot] = xroot;
                rank[xroot]++;
            } else if(rank[xroot] > rank[yroot]) {
                parent[yroot] = xroot;
            } else {
                parent[xroot] = yroot;
            }
            return true;
        }
    }
    public int widestPath(int[][] edges, int V, int src, int dest) {
        Arrays.sort(edges, (a,b) -> b[2] - a[2]);

        DSU dsu = new DSU(V);

        for(int[] edge : edges) {
            int u = edge[0], v = edge[1];
            dsu.union(u, v);
            if(dsu.find(u)  == dsu.find(v))return edge[2];
        }
        return -1;
    }
}