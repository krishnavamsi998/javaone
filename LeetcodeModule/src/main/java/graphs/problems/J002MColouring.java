package graphs.problems;

import java.util.ArrayList;
import java.util.List;


/*
https://leetcode.com/problems/flower-planting-with-no-adjacent/
NP-complete
brute force, backtracking

 */
public class J002MColouring {
    public int[] gardenNoAdj(int V, int[][] paths) {
        List<List<Integer>> adjList = getAdjList(paths, V);
        int[] answer = new int[V];
        rec(adjList, V, 0, 4, answer);
        return answer;
    }

    private List<List<Integer>> getAdjList(int[][] edges, int V) {
        List<List<Integer>> adjList = new ArrayList<>(V);
        for(int i = 0; i<V; i++) adjList.add(new ArrayList<>());
        for(int[] edge : edges) {
            int u = edge[0] - 1, v = edge[1] - 1;
            adjList.get(u).add(v);
            adjList.get(v).add(u);
        }
        return adjList;
    }

    private boolean rec(List<List<Integer>> adjList, int V, int node, int m, int[] colourPainted) {
        if(node == V)return true;
        for(int colour = 1; colour<=m; colour++) {
            if(isSafe(adjList, node, colour, colourPainted)) {
                colourPainted[node] = colour;
                if(rec(adjList, V, node + 1, m, colourPainted))return true;
                colourPainted[node] = 0;
            }
        }
        return false;
    }

    private boolean isSafe(List<List<Integer>> adjList, int node, int colour, int[] colourPainted) {
        for(int child : adjList.get(node)) {
            if(colourPainted[child] == colour)return false;
        }
        return true;
    }
}
