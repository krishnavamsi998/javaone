package trees.bottomup;

import java.util.ArrayList;
import java.util.List;

public class J009MinimumTimeToCollectAllApplesInATree {

    public static class Solution1 {
        public int minTime(int n, int[][] edges, List<Boolean> hasApple) {
            List<List<Integer>> adjList = new ArrayList<>(n);
            for(int i = 0; i<n; i++)adjList.add(new ArrayList<>());
            for(int[] edge : edges) {
                int u = edge[0], v = edge[1];
                adjList.get(u).add(v);
                adjList.get(v).add(u);
            }

            return rec(adjList, 0, -1, hasApple);
        }

        private int rec(List<List<Integer>> adjList, int node, int parent, List<Boolean> hasApple) {
            int answer = 0;
            for(int child : adjList.get(node)) {
                if(child == parent)continue;
                int temp = rec(adjList, child, node, hasApple);
                if(temp != 0 || hasApple.get(child))answer += temp + 2;
            }

            return answer;
        }
    }
}
