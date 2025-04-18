package graphs.shortestpath;

/*
https://www.geeksforgeeks.org/problems/implementing-floyd-warshall2042/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card

1. All pair shortest path.
2. If the shortest path from i to j passes through some vertex k, then the path from i to k and the path from k to j must also be shortest paths.
3. Best for dense graph
4. Time complexity - O(V^3)
5. Directed weighted (negative) graph.
 */
public class J003FloydWarshall {
    public void shortestDistance(int[][] mat) {
        int V = mat.length;
        for(int k = 0; k<V; k++) {
            for(int i = 0; i<V; i++) {
                for(int j = 0; j<V; j++) {
                    if ((mat[i][k] != -1 && mat[k][j] != -1) && (mat[i][j] == -1 || mat[i][j] > mat[i][k] + mat[k][j])) {
                        mat[i][j] = mat[i][k] + mat[k][j];
                    }
                }
            }
        }
    }
}
