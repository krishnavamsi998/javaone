package graphs.problems;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;
import java.util.Stack;

/*
adjList
BFS or DFS
int[] colourPainted, Arrays.fill(colourPainted, -1)
in bfs, colourPainted[src] = 0, q.add(src)
 */
class BipartiteGraphBFS {
    public boolean isBipartite(int[][] graph) {
        int V = graph.length;
        int[] colourPainted = new int[V];
        Arrays.fill(colourPainted, -1);
        for(int i = 0; i<V; i++) {
            if(colourPainted[i] == -1) {
                if(!isBipartite(graph, i, colourPainted))return false;
            }
        }
        return true;
    }

    private boolean isBipartite(int[][] graph, int src, int[] colourPainted) {
        Queue<Integer> q = new ArrayDeque<>();
        q.add(src);
        colourPainted[src] = 0;
        while(!q.isEmpty()) {
            int node = q.poll();
            for(int child : graph[node]) {
                if(colourPainted[child] == -1) {
                    q.add(child);
                    colourPainted[child] = 1 - colourPainted[node];
                } else if(colourPainted[child] == colourPainted[node]) return false;
            }
        }
        return true;
    }
}

class BipartiteGraphDFS {
    public boolean isBipartite(int[][] graph) {
        int n = graph.length;
        int[] colourPainted = new int[n];
        Arrays.fill(colourPainted, -1);
        for(int i = 0; i<n; i++) {
            if(colourPainted[i] == -1) {
                if(!dfs(graph, i, 0, colourPainted))return false;
            }
        }
        return true;
    }

    private boolean dfs(int[][] graph, int u, int colour, int[] colourPainted) {
        colourPainted[u] = colour;
        for(int child : graph[u]) {
            if(colourPainted[child] == -1) {
                if(!dfs(graph, child, 1 - colour, colourPainted))return false;
            } else if(colourPainted[child] == colour) return false;
        }
        return true;
    }
}
