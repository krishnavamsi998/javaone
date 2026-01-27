package graphs.connectivity;

/*
https://www.geeksforgeeks.org/problems/biconnected-graph2528/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card
*/


import java.util.ArrayList;
import java.util.List;

public class J003BiconnectedGraph {
    public static class Solution1 {
        static int count;
        static void tarjan(List<List<Integer>> adjList, int parent, int node, int time, int[] disc, int[] low, boolean[] visited) {
            visited[node] = true;
            disc[node] = low[node] = ++time;
            int children = 0;
            for(int child : adjList.get(node)) {
                if(!visited[child]) {
                    children++;
                    tarjan(adjList, node, child, time, disc, low, visited);
                    low[node] = Integer.min(low[node], low[child]);
                    if(parent != -1 && low[child] >= disc[node])count++;
                }
                else if(child != parent) {
                    low[node] = Integer.min(low[node], disc[child]);
                }
            }

            if(parent == -1 && children > 1)count++;
        }
        static int biGraph(int[] arr, int n, int e) {
            List<List<Integer>> adjList = getAdjList(arr, n);

            int[] disc = new int[n], low = new int[n];
            boolean[] visited = new boolean[n];
            count = 0;
            tarjan(adjList, -1, 0, 0, disc, low, visited);
            if(count > 0)return 0;
            for(int i = 0; i<n; i++) {
                if(!visited[i])return 0;
            }
            return 1;
        }

        static List<List<Integer>> getAdjList(int[] arr, int n) {
            List<List<Integer>> adjList = new ArrayList<>();
            for(int i = 0; i<n; i++) adjList.add(new ArrayList<>());
            for(int i = 0; i<arr.length; i+=2) {
                adjList.get(arr[i]).add(arr[i+1]);
                adjList.get(arr[i+1]).add(arr[i]);
            }
            return adjList;
        }

    }
}
