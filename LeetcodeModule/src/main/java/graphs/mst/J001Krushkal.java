package graphs.mst;

import java.util.Arrays;
import java.util.Comparator;

/*
https://www.geeksforgeeks.org/problems/minimum-spanning-tree-kruskals-algorithm/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card

1. Best when graph is represented as list of edges
2. Solved with DSU and sorting the edges by weight
3. Cycle avoiding - union find will avoid it
4. Best used for sparse graph
5. Time complexity - Elog(E) + E*alpha(V) = Elog(E) + E ~ ElogE
6. alpha(V) = inverse Ackermann function - basically constant for most operations.
 */
public class J001Krushkal {

    static private class DSU {
        int[] parent, rank;
        int n;
        DSU(int n) {
            this.n = n;
            this.parent = new int[n];
            this.rank = new int[n];
            for(int i = 0; i<n; i++) this.parent[i] = i;
        }

        int find(int x) {
            if(parent[x] == x)return x;
            return parent[x] = find(parent[x]);
        }

        void union(int x, int y) {
            int xroot = find(x);
            int yroot = find(y);

            if(xroot == yroot)return;
            //xroot == yroot condition check is not required for this particular Krushkal's case because
            //before calling union, we are checking if find(u) != find(v)
            
            if(rank[xroot] == rank[yroot]) {
                parent[yroot] = xroot;
                rank[xroot]++;
            } else if(rank[xroot] > rank[yroot]) {
                parent[yroot] = xroot;
            } else {
                parent[xroot] = yroot;
            }
        }
    }
    static int kruskalsMST(int V, int[][] edges) {
        Arrays.sort(edges, Comparator.comparingInt(a -> a[2]));
        int cost = 0, count = 0;
        DSU dsu = new DSU(V);
        for(int[] edge : edges) {
            int u = edge[0], v = edge[1], w = edge[2];
            if(dsu.find(u) != dsu.find(v)) {
                dsu.union(u, v);
                cost += w;
                if(++count == V - 1)break;
            }
        }

        return cost;
    }
}
