package graphs.shortestpath;

import java.util.*;

/*
https://www.geeksforgeeks.org/problems/implementing-dijkstra-set-1-adjacency-matrix/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card

1. SPT - shortest path tree, won't have cycles
2. MST - minimum spanning tree (tree with least total weight) - only for undirected graph
3. DAG - Directed acyclic graph - directed graph with no cycles - either a tree with only a single parent or multiple parents - diamond like pattern
4. Dijkstra won't work if graph contanis negative weights
5. For negative weight - use Bellman ford
6. For unweighted graph - use BFS or DFS
7. Time complexity:
    1. outer for loop runs for V times and each poll takes logV = VlogV
    2. for each edge loop - since each time only a new vertix is processed, all the edges will be covered one time
       so, in inner for each loop runs for E times and the add operation to heap takes logV - ElogV
    3. VlogV + ElogV = (V + E)logV


1. Weighted directed graph with positive cycles - Dijkstra (Bellman Ford)
2. Weighted directed graph with no cycles (DAG) - Topological sort (Dijkstra, Bellman Ford)
3. Weighted directed graph with negative weights/cycles - Bellman ford
4. Unweighted directed graph with positive cycles - BFS (Dijkstra, Bellman Ford)
5. Unweighted directed graph with no cycles (DAG) - BFS (Dijkstra, Bellman Ford, Topological)

1. Weighted undirected graph with positive cycles - Dijkstra (Bellman Ford)
2. Weighted undirected graph with negative weights/cycles - Bellman Ford
3. Unweighted undirected graph with positive cycles - BFS (Dijkstra, Bellman Ford)

Summary:
1. Bellman ford - any graph but better used for negative weighted graph
2. Dijkstra - any positive weighted graph unless DAG (Topological)
3. BFS - any unweighted graph
 */
class Dijkstra {
    public int[] dijkstra(int V, int[][] edges, int src) {
        List<List<int[]>> adjList = getAdjList(edges, V);
        Queue<int[]> q = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));

        boolean[] visited = new boolean[V];
        int[] dist = new int[V];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;
        q.offer(new int[]{src, 0});

        for(int i = 0; i<V - 1; i++) {
            int u = q.peek()[0];
            int w = q.peek()[1];
            //w here is only for pq to get the least distant fringe vertix
            q.poll();
            if(visited[u]) {
                i--;continue;
            }
            visited[u] = true;

            for(int[] child : adjList.get(u)) {
                int v = child[0], weight = child[1];
                if(visited[v])continue;

                if(dist[v] > dist[u] + weight) {
                    dist[v] = dist[u] + weight;
                    //we can either take dist[u] or w from the pair we got from pq.
                    q.offer(new int[]{v, dist[v]});
                    //Unlike Prim's algorithm for MST, we need to put the total distance from u to the fringe vertices
                    //in the queue along with the vertix.
                    //Basically from the current tree (tree fromed by the permanent members or visited members), we
                    //will be picked up the closest vertix to the src vertix from all the neighbours of the tree.
                }
            }
        }

        return dist;
    }


    private List<List<int[]>> getAdjList(int[][] edges, int V) {
        List<List<int[]>> adjList = new ArrayList<>(V);
        for(int i = 0; i<V; i++) adjList.add(new ArrayList<>());
        for(int[] edge : edges) {
            int u = edge[0], v = edge[1], w = edge[2];
            adjList.get(u).add(new int[]{v, w});
            adjList.get(v).add(new int[]{u, w});
        }
        return adjList;
    }
}

class DijkstraWithoutVisitedArray {
    public int[] dijkstra(int V, int[][] edges, int src) {
        List<List<int[]>> adjList = getAdjList(edges, V);

        int[] dist = new int[V];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;

        Queue<int[]> pq = new PriorityQueue<>((a,b) -> a[1] - b[1]);
        pq.add(new int[]{src, 0});

        for(int i =0 ; i<V-1; i++) {
            int u = pq.peek()[0];
            int distance = pq.peek()[1];
            pq.poll();

            if(distance > dist[u]){
                i--;
                continue;
            }
            for(int[] child : adjList.get(u)) {
                int v = child[0], w = child[1];
                if(dist[v] > dist[u] + w) {
                    dist[v] = dist[u] + w;
                    pq.add(new int[]{v, dist[v]});
                }
            }
        }

        return dist;

    }

    private List<List<int[]>> getAdjList(int[][] edges, int V) {
        List<List<int[]>> adjList = new ArrayList<>(V);
        for(int i = 0; i<V; i++) adjList.add(new ArrayList<>());
        for(int[] edge : edges) {
            int u = edge[0], v = edge[1], w = edge[2];
            adjList.get(u).add(new int[]{v, w});
            adjList.get(v).add(new int[]{u, w});
        }
        return adjList;
    }
}

class StandardDijkstraImplementation {
    public int[] dijkstra(int V, int[][] edges, int src) {
        List<List<int[]>> adjList = getAdjList(edges, V);

        int[] dist = new int[V];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;

        Queue<int[]> pq = new PriorityQueue<>((a,b) -> a[1] - b[1]);
        pq.add(new int[]{src, 0});

        while(!pq.isEmpty()) {
            int node = pq.peek()[0];
            int distance = pq.peek()[1];
            pq.poll();
            if(dist[node] < distance) continue;
            // This shouldn't be <= as you might think (if the node was reached before with the same distance, why process it twice)
            // The dist array will be updating the distance to fringe vertices, so when a vertex is initially processed to a new distance
            // d from the initial Integer.MAX_VALUE, the dist[vertex] is updated to d. Now when the pq pop's this vertex, and if we put
            // the condition <=, the loop will continue without processing the vertex's children!
            // Don't worry that a vertex might get two entries with same distances
            // because an entry will only be made if dist[child] > dist[node] + weight
            for(int[] v : adjList.get(node)) {
                int child = v[0], weight = v[1];
                if(dist[child] > dist[node] + weight) {
                    dist[child] = dist[node] + weight;
                    pq.add(new int[]{child, dist[child]});
                }
            }
        }

        return dist;
    }

    private List<List<int[]>> getAdjList(int[][] edges, int V) {
        List<List<int[]>> adjList = new ArrayList<>(V);
        for(int i = 0; i<V; i++) adjList.add(new ArrayList<>());
        for(int[] edge : edges) {
            int u = edge[0], v = edge[1], w = edge[2];
            adjList.get(u).add(new int[]{v, w});
            adjList.get(v).add(new int[]{u, w});
        }
        return adjList;
    }
}
class DijkstraAdjMatrix {

    private int getMin(int[] dist, boolean[] visited) {
        int distance = Integer.MAX_VALUE, u = -1;
        for(int i = 0; i<dist.length; i++) {
            if(!visited[i] && dist[i] < distance) {
                distance = dist[i];
                u = i;
            }
        }
        return u;
    }
    public int[] dijkstra(int V, int[][] edges, int src) {
        int[][] mat = getAdjMatrix(edges, V);

        int[] dist = new int[V];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;
        boolean[] visited = new boolean[V];

        for(int i = 0; i<V; i++) {
            int u = getMin(dist, visited);
            visited[u] = true;
            //This of this as
            //1. taking that vertix which is not visited and has the least distance from u

            for(int v = 0; v < V; v++) {
                if(visited[v])continue;
                if(mat[u][v] != 0 && dist[v] > dist[u] + mat[u][v]) {
                    dist[v] = dist[u] + mat[u][v];
                }
            }
            //Think of this for loop as
            //We need to have distance to all those vertices that are approachable from currently visited
            // (or) permanently taken vertices.
            //Since the newly taken verix from the preceding getMin() function is the only vertix whose neighbours
            // are not know yet, we will only check the newly added vertix's neighbours.
        }

        return dist;
    }

    private int[][] getAdjMatrix(int[][] edges, int V) {
        int[][] mat = new int[V][V];
        for(int[] edge : edges) {
            int u = edge[0], v = edge[1], w = edge[2];
            mat[u][v] = w;
            mat[v][u] = w;
        }
        return mat;
    }
}