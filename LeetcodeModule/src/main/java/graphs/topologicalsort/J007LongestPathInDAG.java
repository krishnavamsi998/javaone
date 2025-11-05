package graphs.topologicalsort;

import java.util.*;

/*
https://www.geeksforgeeks.org/problems/longest-path-in-a-directed-acyclic-graph/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card
 */

class LongestPathInDAG1 {

    private void dfs(List<List<int[]>> adjList, int u, boolean[] visited, Stack<Integer> stack) {
        visited[u] = true;

        for(int[] child : adjList.get(u)) {
            if(!visited[child[0]])dfs(adjList, child[0], visited, stack);
        }
        stack.push(u);
    }
    public int[] longestPath(int V, int E, int[][] edges, int src) {
        List<List<int[]>> adjList = getAdjList(edges, V);
        boolean[] visited = new boolean[V];
        Stack<Integer> stack = new Stack<>();

        for(int i = 0; i<V; i++) {
            if(!visited[i])dfs(adjList, i, visited, stack);
        }

        int[] dist = new int[V];
        Arrays.fill(dist, Integer.MIN_VALUE);
        dist[src] = 0;

        while(!stack.isEmpty()) {
            int u = stack.pop();
            if(dist[u] != Integer.MIN_VALUE) {
                for(int[] child : adjList.get(u)) {
                    int v = child[0], w = child[1];
                    if(dist[v] < dist[u] + w) {
                        dist[v] = dist[u] + w;
                    }
                }
            }
        }

        for(int i = 0; i<V; i++) if(dist[i] == Integer.MIN_VALUE) dist[i] = -1;
        return dist;
    }

    private List<List<int[]>> getAdjList(int[][] edges, int V) {
        List<List<int[]>> adjList = new ArrayList<>(V);
        for(int i = 0; i<V; i++) adjList.add(new ArrayList<>());
        for(int[] edge : edges) {
            int u = edge[0], v = edge[1], w = edge[2];
            adjList.get(u).add(new int[]{v, w});
        }

        return adjList;
    }
}

class LongestPathInDAG2 {

    public static int[] maximumDistance(int v, int e, int src, int[][] edges) {
        List<List<int[]>> adjList = getAdjlist(edges, v);
        int[] topo = getTopo(adjList, v).stream().mapToInt(Integer::intValue).toArray();

        int[] dist = new int[v];
        for(int i=0; i<v; i++) dist[i] = Integer.MIN_VALUE;
        dist[src] = 0;

        for(int u =0; u<v; u++) {
            int parent = topo[u];
            if(dist[parent] != Integer.MIN_VALUE) {
                for(int[] child : adjList.get(parent)) {
                    if(dist[child[0]] < dist[parent] + child[1]) {
                        dist[child[0]] = dist[parent] + child[1];
                    }
                }
            }
        }

        return dist;
    }

    private static List<Integer> getTopo(List<List<int[]>> adjList, int V) {
        int[] indegree = new int[V];
        for(List<int[]> children : adjList) {
            for(int[] child : children) {
                indegree[child[0]]++;
            }
        }

        Queue<Integer> q = new ArrayDeque<>();
        for(int i = 0; i<V; i++) {
            if(indegree[i] == 0)
                q.add(i);
        }

        List<Integer> answer = new ArrayList<>();
        while(!q.isEmpty()) {
            int node = q.poll();
            answer.add(node);
            for(int[] child : adjList.get(node)) {
                indegree[child[0]]--;
                if(indegree[child[0]] == 0)q.add(child[0]);
            }
        }

        return answer;
    }

    private static List<List<int[]>> getAdjlist(int[][] edges, int V) {
        List<List<int[]>> adjList = new ArrayList<>(V);
        for(int i = 0; i<V; i++) adjList.add(new ArrayList<>());
        for(int[] edge : edges) {
            adjList.get(edge[0]).add(new int[]{edge[1], edge[2]});
        }
        return adjList;
    }
}


class LongestPathInDAG3 {
    public static int[] maximumDistance(int v, int e, int src, int[][] edges) {
        List<List<int[]>> adjList = getAdjlist(edges, v);
        int[] topo = getTopo(adjList, v).stream().mapToInt(Integer::intValue).toArray();

        int[] dist = new int[v];
        for(int i=0; i<v; i++) dist[i] = Integer.MIN_VALUE;
        dist[src] = 0;

        Queue<int[]> dq = new PriorityQueue<>((a,b) -> b[1] - a[1]);
        dq.add(new int[]{src, 0});
        while(!dq.isEmpty()) {
            int node = dq.peek()[0];
            int weight = dq.peek()[1];
            dq.poll();
            if(weight < dist[node])continue;
            for(int[] child : adjList.get(node)) {
                int V = child[0], w = child[1];
                if(dist[V] < dist[node] + w) {
                    dist[V] = dist[node] + w;
                    dq.add(new int[]{V, dist[V]});
                }
            }
        }



        return dist;
    }

    private static List<Integer> getTopo(List<List<int[]>> adjList, int V) {
        int[] indegree = new int[V];
        for(List<int[]> children : adjList) {
            for(int[] child : children) {
                indegree[child[0]]++;
            }
        }

        Queue<Integer> q = new ArrayDeque<>();
        for(int i = 0; i<V; i++) {
            if(indegree[i] == 0)
                q.add(i);
        }

        List<Integer> answer = new ArrayList<>();
        while(!q.isEmpty()) {
            int node = q.poll();
            answer.add(node);
            for(int[] child : adjList.get(node)) {
                indegree[child[0]]--;
                if(indegree[child[0]] == 0)q.add(child[0]);
            }
        }

        return answer;
    }

    private static List<List<int[]>> getAdjlist(int[][] edges, int V) {
        List<List<int[]>> adjList = new ArrayList<>(V);
        for(int i = 0; i<V; i++) adjList.add(new ArrayList<>());
        for(int[] edge : edges) {
            adjList.get(edge[0]).add(new int[]{edge[1], edge[2]});
        }
        return adjList;
    }
}