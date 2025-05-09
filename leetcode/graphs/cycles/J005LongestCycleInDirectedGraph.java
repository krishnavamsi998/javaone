package graphs.cycles;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;


/*
https://leetcode.com/problems/longest-cycle-in-a-graph/description/
 */

class J005DFS {
    private int dfs(int[] edges, int u, int steps, boolean[] visited, boolean[] recVisited, Map<Integer, Integer> map) {
        if(visited[u])return 0;

        visited[u] = true;
        recVisited[u] = true;
        map.put(u, steps);
        int v = edges[u];

        int ans = 0;
        if(v == -1) ans = 0;
        else if(recVisited[v]) ans = (steps - map.get(v) + 1);
        else ans = dfs(edges, v, steps + 1, visited, recVisited, map);

        recVisited[u] = false;
        return ans;
    }
    public int longestCycle(int[] edges) {
        int n = edges.length;
        boolean[] visited = new boolean[n], recVisited = new boolean[n];
        Map<Integer, Integer> map = new HashMap<>();

        int maxCycle = 0;
        for(int i = 0; i<n; i++) {
            if(!visited[i]) {
                int ans = dfs(edges, i, 0, visited, recVisited, map);
                maxCycle = Math.max(maxCycle, ans);
            }
        }

        return maxCycle == 0? -1 : maxCycle;
    }
}


class J005BFSKhan {
    public int longestCycle(int[] edges) {
        int V = edges.length;
        int[] indegree = new int[V];

        for(int u = 0; u<V; u++) {
            int v = edges[u];
            if(v == -1)continue;
            indegree[v]++;
        }

        Queue<Integer> q = new ArrayDeque<>();
        for(int i = 0; i<V; i++) {
            if(indegree[i] == 0)q.offer(i);
        }

        while(!q.isEmpty()) {
            int u = q.poll();
            int v = edges[u];
            if(v == -1)continue;
            indegree[v]--;
            if(indegree[v] == 0)q.offer(v);
        }

        int answer = -1;
        for(int i = 0; i<V; i++) {
            if(indegree[i] == 0)continue;
            int node = edges[i];
            int len = 1;
            indegree[node]--;
            while(node != i) {
                node = edges[node];
                len++;
                indegree[node]--;
            }
            answer = Integer.max(answer, len);
        }

        return answer;
    }
}