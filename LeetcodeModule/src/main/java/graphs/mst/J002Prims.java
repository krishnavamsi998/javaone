package graphs.mst;

import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;

/*
https://www.geeksforgeeks.org/problems/minimum-spanning-tree/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card
1. Best with adjList and priority queue.
2. adjMatrix and findMin can also solve
3. Can start from any vetix
4. Cycle avoiding - by using visited array
5. Suitable for dense graph
6. Time complexity - (V + E)*log(V) = E*log(V) //since E >= V-1 for connected graph
    for(int i = 0; i<V; i++) {
        //pq.poll(); //V*log(V) - log(V) because since a vertix can at most V edges - also can processing of a vertix will add
                     //additional V edges and hence log(nV) ~ log(V*V) ~ log(V)
        for(int child : adjList.get(i)) {
            //this point runs for 2E times in total(outer + inner) for undirected graph.
            //pq.add(child) ~ O(2E*log(V)) - log(V) because since a vertix can at most V edges.
           }
     }
 */
class Prims {
    static int spanningTree(int V, int E, List<List<int[]>> adj) {
        boolean[] visited = new boolean[V];
        Queue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));
        pq.add(new int[]{0, 0});
        int sum = 0;
        for(int i =0; i<V; i++) {
            //Why V and not V-1?
            //assume that we created a vertix dummy and an edge connecting dummy to 0 with weight 0.
            //since there are V + 1 vertices now, we need to add V edges.
            int node = pq.peek()[0];
            int w = pq.peek()[1];
            pq.poll();
            if(visited[node]){
                //Why to check if node is visited if we are only adding edges that are not visited?
                //During the iteration, new unvisited edges being added might have higher weight values but, the older
                //less weight values might become useless because some other previous iteration had picked up the vertix,
                //which this less value edge is trying to pickup.
                i--;
                //Since we are trying to only take v-1 edges and also trying to avoid running the iteration until pq is
                //empty
                continue;
            }
            visited[node] = true;
            sum += w;
            for(int[] child : adj.get(node)) {
                if(visited[child[0]])continue;
                pq.add(child);
            }
        }

        return sum;
    }
}

class Solution2 {

    private static int getMin(int[] key, boolean[] visited) {
        int keyValue = Integer.MAX_VALUE, index = -1;
        for(int i = 0; i<key.length; i++) {
            if(key[i] < keyValue && !visited[i]) {
                keyValue = key[i];
                index = i;
            }
        }
        return index;
    }
    static int spanningTree(int V, int E, List<List<int[]>> adj) {
        int[][] mat = getAdjMatrix(adj, V);

        int[] parent = new int[V], key = new int[V];
        for(int i = 0; i<V; i++) key[i] = Integer.MAX_VALUE;
        boolean[] visited = new boolean[V];

        parent[0] = -1; key[0] = 0;
        for(int i = 0; i<V-1; i++) {
            //Here we are taking a dummy vertix -1 and adding an edge between -1 to 0 with weight 0 (as stated in previous
            //solution). then why only V-1 iterations instead of V iterations used in previous solution?
            //Because, after V-1 iterations, the last vertix's key value will automatically be the sorted and appropriate
            //value.
            int u = getMin(key, visited);

            visited[u] = true;

            for(int v = 0; v<V; v++) {
                if(!visited[v] && mat[u][v] != 0 && mat[u][v] < key[v]) {
                    //why mat[u][v] < key[v]?
                    //say if v is already a fringe vertix and now the selected vertix also hase an edge to this already fringe
                    //vertix. In that case, without this condition, we will be putting a larger key value and there by
                    //taking a larger weighted edge for mst.
                    key[v] = mat[u][v];
                    //here, the populated vertices are fringe vertices
                    parent[v] = u;
                }
            }
        }

        int sum = 0;
        for(int i : key)sum += i;
        return sum;
    }

    private static int[][] getAdjMatrix(List<List<int[]>> adj, int V) {
        int[][] mat = new int[V][V];
        for(int i=0; i<adj.size(); i++) {
            for(int[] edge : adj.get(i)) {
                mat[i][edge[0]] = edge[1];
            }
        }

        return mat;
    }
}
