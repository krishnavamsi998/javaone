package graphs.cycles;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/*
https://www.geeksforgeeks.org/problems/negative-weight-cycle3504/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card

In a directed graph, if selecting a vertex and doing traversing the graph visited k nodes,
then traversing the graph starting from any of those k visited nodes will either visit those same k nodes
or a subset of those k nodes.

Proof:
If there is a SCC graph, traversing from any vertex will visit all the nodes.
If we create a new vertex and add an edge from this new vertex to the SCC, then traversing from the new vertex
will visit n + 1 nodes (all nodes + 1).
From step 2, it is clear that, traversing from any of the visited nodes will visit a subset of those nodes only.
 */
class J003BellmanFord {

    private boolean bellmanFord(int[][] edges, int src, int[] dist) {
        int V = dist.length;
        dist[src] = 0;
        for(int i = 0; i < V; i++) {
            for(int[] edge : edges) {
                int u = edge[0], v = edge[1], w = edge[2];
                if(dist[u] != Integer.MAX_VALUE && dist[v] > dist[u] + w) {
                    if(i == V - 1)return true;
                    dist[v] = dist[u] + w;
                }
            }
        }
        return false;
    }
    public int isNegativeWeightCycle(int V, int[][] edges) {
        int[] dist = new int[V];
        Arrays.fill(dist, Integer.MAX_VALUE);
        for(int i = 0; i<V; i++) {
            if(dist[i] == Integer.MAX_VALUE && bellmanFord(edges, i, dist))
                return 1;
        }
        return 0;
    }
}


class J003FloydWarshall {
    public int isNegativeWeightCycle(int V, int[][] edges) {
        int[][] adjMat = getAdjMat(edges, V);
        int INF = Integer.MAX_VALUE;
        for(int k = 0; k<V; k++) {
            for(int i = 0; i<V; i++) {
                for(int j = 0; j<V; j++) {
                    if((adjMat[i][k] != INF && adjMat[k][j] != INF) && (adjMat[i][j] == INF || adjMat[i][j] > adjMat[i][k] + adjMat[k][j])
                    ) {
                        adjMat[i][j] = adjMat[i][k] + adjMat[k][j];
                    }
                }
            }
        }

        for(int i =0 ; i<V; i++) {
            if(adjMat[i][i] < 0)return 1;
        }
        return 0;
    }

    private int[][] getAdjMat(int[][] edges, int V) {
        int[][] adjMat = new int[V][V];
        for(int[] arr : adjMat) Arrays.fill(arr, Integer.MAX_VALUE);
        for(int[] edge : edges) {
            int u = edge[0], v = edge[1], w = edge[2];
            adjMat[u][v] = w;
        }
        return adjMat;
    }
}