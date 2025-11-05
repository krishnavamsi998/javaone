package graphs.cycles;

import java.util.*;

/*
https://www.geeksforgeeks.org/problems/detect-cycle-in-an-undirected-graph/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card

The detection of positive cycles works irrespective of weights(non-negative).
 */
class J002DFS {

    private boolean dfs(List<List<Integer>> adjList, int parent, int u, boolean[] visited) {
        visited[u] = true;
        for(int v : adjList.get(u)) {
            if(v == parent)continue;
            if(visited[v])return true;
            if(dfs(adjList, u, v, visited))return true;
        }

        return false;
    }
    public boolean isCycle(int V, int[][] edges) {
        List<List<Integer>> adjList = getAdjList(edges, V);
        boolean[] visited = new boolean[V];
        for(int i = 0; i<V; i++) {
            if(!visited[i] && dfs(adjList, -1, i, visited)) {
                return true;
            }
        }

        return false;
    }

    private List<List<Integer>> getAdjList(int[][] edges, int V) {
        List<List<Integer>> adjList = new ArrayList<>(V);
        for(int i = 0; i<V; i++)adjList.add(new ArrayList<>());
        for(int[] edge : edges) {
            int u = edge[0], v = edge[1];
            adjList.get(u).add(v);
            adjList.get(v).add(u);
        }
        return adjList;
    }
}

class J002BFS {

    private boolean bfs(List<List<Integer>> adjList, int src, boolean[] visited) {
        visited[src] = true;
        Queue<int[]> q = new ArrayDeque<>();
        q.offer(new int[]{src, -1});

        while(!q.isEmpty()) {
            int node = q.peek()[0], parent = q.peek()[1];
            q.poll();
            for(int child : adjList.get(node)) {
                if(child == parent)continue;
                if(visited[child])return true;
                visited[child] = true;
                q.offer(new int[]{child, node});
            }
        }

        return false;
    }
    public boolean isCycle(int V, int[][] edges) {
        List<List<Integer>> adjList = getAdjList(edges, V);
        boolean[] visited = new boolean[V];

        for(int i = 0; i<V; i++) {
            if(!visited[i] && bfs(adjList, i, visited)) return true;
        }

        return false;
    }

    private List<List<Integer>> getAdjList(int[][] edges, int V) {
        List<List<Integer>> adjList = new ArrayList<>(V);
        for(int i = 0; i<V; i++)adjList.add(new ArrayList<>());
        for(int[] edge : edges) {
            int u = edge[0], v = edge[1];
            adjList.get(u).add(v);
            adjList.get(v).add(u);
        }
        return adjList;
    }
}

//For undirected graph with or without weights
class J002DSU {
    class DSU {
        int[] parent, rank;
        DSU(int V) {
            parent = new int[V];
            Arrays.fill(parent, -1);
            rank = new int[V];
        }

        int find(int node) {
            if(parent[node] != -1)return parent[node] = find(parent[node]);
            return node;
        }

        boolean union(int x, int y) {
            int xroot = find(x);
            int yroot = find(y);

            if(xroot == yroot)return false;
            if(rank[xroot] == rank[yroot]) {
                parent[yroot] = xroot;
                rank[xroot]++;
            }
            else if(rank[xroot] > rank[yroot]) {
                parent[yroot] = xroot;
            } else {
                parent[xroot] = yroot;
            }

            return true;
        }
    }

    public boolean isCycle(int V, int[][] edges) {
        DSU dsu = new DSU(V);
        for(int[] edge : edges) {
            int u = edge[0], v = edge[1];
            if(!dsu.union(u,v))return true;
        }
        return false;
    }
}