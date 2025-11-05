package graphs.topologicalsort;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;


/*
https://www.geeksforgeeks.org/problems/topological-sort/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card
 */
public class J001TopologicalSortDFS {

    private static void dfs(List<List<Integer>> adjList, int u, Stack<Integer> stack, boolean[] visited) {
        visited[u] = true;
        for(int child : adjList.get(u)) {
            if(!visited[child])dfs(adjList, child, stack, visited);
        }
        stack.add(u);
    }
    public static ArrayList<Integer> topoSort(int V, int[][] edges) {
        List<List<Integer>> adjList = getAdjList(edges, V);
        Stack<Integer> stack = new Stack<>();
        boolean[] visited = new boolean[V];

        for(int i =0 ; i<V; i++) {
            if(!visited[i])dfs(adjList, i, stack, visited);
        }

        ArrayList<Integer> answer = new ArrayList<>();
        while(!stack.isEmpty())answer.add(stack.pop());
        return answer;

    }

    private static List<List<Integer>> getAdjList(int[][] edges, int V) {
        List<List<Integer>> adjList = new ArrayList<>(V);
        for(int i =0; i<V; i++) adjList.add(new ArrayList<>());

        for(int[] edge : edges) adjList.get(edge[0]).add(edge[1]);

        return adjList;
    }
}
