package trees.bottomup;

/*
https://leetcode.com/problems/count-pairs-of-connectable-servers-in-a-weighted-tree-network/description/?envType=problem-list-v2&envId=tree&difficulty=MEDIUM
 */
import java.util.ArrayList;
import java.util.List;

public class J033CountPairsOfConnectableServers {

    public static class Solution1 {
        public int[] countPairsOfConnectableServers(int[][] edges, int signalSpeed) {
            int n = edges.length + 1;
            int[] answer = new int[n];
            List<List<int[]>> adjList = new ArrayList<>(n);
            for(int i =0 ; i<n; i++) adjList.add(new ArrayList<>());
            for(int[] edge : edges) {
                int u = edge[0], v = edge[1], w= edge[2];
                adjList.get(u).add(new int[]{v, w});
                adjList.get(v).add(new int[]{u, w});
            }

            for(int i = 0; i<n; i++) {
                answer[i] = dfs(adjList, i, -1, 0, signalSpeed);
            }

            return answer;
        }

        private int dfs(List<List<int[]>> adjList, int node, int parent, int dist, int ss) {
            if(parent == -1) {
                int pairs = 0, count = 0;
                for(int[] child : adjList.get(node)) {
                    if(child[0] == parent)continue;
                    int cc = dfs(adjList, child[0], node, dist + child[1], ss);
                    pairs += cc*count;
                    count += cc;
                }
                return pairs;
            } else {
                int count = dist > 0 && dist%ss == 0? 1 : 0;
                for(int[] child : adjList.get(node)) {
                    if(child[0] == parent)continue;
                    int cc = dfs(adjList, child[0], node, dist + child[1], ss);
                    count += cc;
                }
                return count;
            }
        }
    }
}
