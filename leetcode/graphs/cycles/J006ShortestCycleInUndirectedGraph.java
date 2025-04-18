package graphs.cycles;

import java.util.*;

class J006BFSEachNode {
    public int findShortestCycle(int V, int[][] edges) {
        List<List<Integer>> adjList = getAdjList(edges, V);
        int answer = Integer.MAX_VALUE;
        for(int i = 0; i<V; i++) {
            int[] parent = new int[V], dist = new int[V];
            Arrays.fill(parent, -1);
            Arrays.fill(dist, -1);

            Queue<Integer> q = new ArrayDeque<>();
            q.offer(i);
            dist[i] = 0;

            while(!q.isEmpty()) {
                int node = q.poll();
                for(int child : adjList.get(node)) {
                    if(dist[child] == -1) {
                        dist[child] = dist[node] + 1;
                        parent[child] = node;
                        q.offer(child);
                    } else if(parent[node] != child) {
                        answer = Math.min(answer, dist[node] + dist[child] + 1);
                    }
                }
            }
        }
        return answer == Integer.MAX_VALUE ? -1 : answer;
    }

    private List<List<Integer>> getAdjList(int[][] edges, int V) {
        List<List<Integer>> adjList = new ArrayList<>(V);
        for(int i = 0; i<V; i++) adjList.add(new ArrayList<>());
        for(int[] edge : edges) {
            int u = edge[0], v = edge[1];
            adjList.get(u).add(v);
            adjList.get(v).add(u);
        }
        return adjList;
    }
}


class J006BFSEachEdge {

    private int minDistance(List<List<Integer>> adjList, int V, int src, int dest) {
        boolean[] visited = new boolean[V];
        Queue<Integer> q = new ArrayDeque<>();
        q.offer(src);
        visited[src] = true;
        int distance = 0;
        while(!q.isEmpty()) {
            int size = q.size();
            //Remember to use size while finding the shortest distance from src to dest
            while(size-- != 0) {
                int node = q.poll();
                if(node == dest)return distance;
                for(int child : adjList.get(node)) {
                    if(visited[child] || (node == src && child == dest)) continue;
                    visited[child] = true;
                    q.add(child);
                }
            }
            distance++;
        }
        return Integer.MAX_VALUE;
    }
    public int findShortestCycle(int V, int[][] edges) {
        List<List<Integer>> adjList = getAdjList(edges, V);
        int answer = Integer.MAX_VALUE;
        for(int[] edge : edges) {
            answer = Math.min(answer, minDistance(adjList, V, edge[0], edge[1]));
        }
        return answer == Integer.MAX_VALUE? -1 : answer + 1;
    }

    private List<List<Integer>> getAdjList(int[][] edges, int V) {
        List<List<Integer>> adjList = new ArrayList<>(V);
        for(int i = 0; i<V; i++) adjList.add(new ArrayList<>());
        for(int[] edge : edges) {
            int u = edge[0], v = edge[1];
            adjList.get(u).add(v);
            adjList.get(v).add(u);
        }
        return adjList;
    }
}
