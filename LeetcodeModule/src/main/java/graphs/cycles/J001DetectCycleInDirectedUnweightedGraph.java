package graphs.cycles;

import java.util.*;

/*
https://www.geeksforgeeks.org/problems/detect-cycle-in-a-directed-graph/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card

 */
class J001DFS {

    private boolean dfs(List<List<Integer>> adjList, int u, boolean[] visited, boolean[] recVisited) {
        visited[u] = true;
        recVisited[u] = true;
        for(int child : adjList.get(u)) {
            if(!visited[child]){
                if(dfs(adjList, child, visited, recVisited)) {
                    return true;
                }
            }
            else if(recVisited[child])return true;
        }
        recVisited[u] = false;
        return false;
    }
    public boolean isCyclic(int V, int[][] edges) {
        List<List<Integer>> adjList = getAdjList(edges, V);
        boolean[] visited = new boolean[V], recVisited = new boolean[V];

        for(int i = 0; i<V; i++) {
            if(!visited[i] && dfs(adjList, i, visited, recVisited)) {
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
        }
        return adjList;
    }
}

/*
Time complexity : V + E
 */
class J001BFSKhan {
    public boolean isCyclic(int V, int[][] edges) {
        List<List<Integer>> adjList = getAdjList(edges, V);
        int[] indegree = new int[V];

        for(int i = 0; i<V; i++) {
            for(int child : adjList.get(i)) {
                indegree[child]++;
            }
        }

        Queue<Integer> q = new ArrayDeque<>();
        for(int i = 0; i<V; i++) {
            if(indegree[i] == 0) q.offer(i);
        }

        int visited = 0;
        while(!q.isEmpty()) {
            int node = q.poll();
            visited++;
            for(int child : adjList.get(node)) {
                indegree[child]--;
                if(indegree[child] == 0)
                    q.offer(child);
            }
        }

        return visited != V;
    }

    private List<List<Integer>> getAdjList(int[][] edges, int V) {
        List<List<Integer>> adjList = new ArrayList<>(V);
        for(int i = 0; i<V; i++)adjList.add(new ArrayList<>());
        for(int[] edge : edges) {
            int u = edge[0], v = edge[1];
            adjList.get(u).add(v);
        }
        return adjList;
    }
}

class J001Colours {

    private boolean dfs(List<List<Integer>> adjList, int u, int[] colour) {
        colour[u] = 1;
        for(int v : adjList.get(u)) {
            if(colour[v] == 2)continue;
            if(colour[v] == 1)return true;
            if(dfs(adjList, v, colour))return true;
        }
        colour[u] = 2;
        return false;
    }
    public boolean isCyclic(int V, int[][] edges) {
        List<List<Integer>> adjList = getAdjList(edges, V);
        int[] colour = new int[V];
        for(int i = 0; i<V; i++) {
            if(colour[i] == 0 && dfs(adjList, i, colour))return true;
        }
        return false;
    }

    private List<List<Integer>> getAdjList(int[][] edges, int V) {
        List<List<Integer>> adjList = new ArrayList<>(V);
        for(int i = 0; i<V; i++)adjList.add(new ArrayList<>());
        for(int[] edge : edges) {
            int u = edge[0], v = edge[1];
            adjList.get(u).add(v);
        }
        return adjList;
    }
}
