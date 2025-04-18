package graphs.topologicalsort;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;


/*
https://www.geeksforgeeks.org/problems/topological-sort/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card
 */

public class J002KhansBFS {
    public static ArrayList<Integer> topoSort(int V, int[][] edges) {
        int[] indegree = new int[V];
        List<List<Integer>> adjList = new ArrayList<>(V);
        for(int i = 0; i<V; i++) adjList.add(new ArrayList<>());
        for(int[] edge : edges) {
            indegree[edge[1]]++;
            adjList.get(edge[0]).add(edge[1]);
        }
        Queue<Integer> q = new ArrayDeque<>();

        for(int i=0; i<V; i++)
            if(indegree[i] == 0)q.add(i);

        ArrayList<Integer> answer = new ArrayList<>();
        while(!q.isEmpty()) {
            int node = q.poll();
            answer.add(node);
            for(int child : adjList.get(node)) {
                indegree[child]--;
                if(indegree[child] == 0)q.add(child);
            }
        }

        if(answer.size() != V)return new ArrayList<>();
        return answer;
    }
}
