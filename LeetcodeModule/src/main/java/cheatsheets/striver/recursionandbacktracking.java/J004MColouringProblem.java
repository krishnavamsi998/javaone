package cheatsheets.striver.recursionandbacktracking.java;
/*
https://leetcode.com/problems/flower-planting-with-no-adjacent/
*/

import java.util.ArrayList;
import java.util.List;

public class J004MColouringProblem {
    public class Solution {
        public int[] gardenNoAdj(int V, int[][] paths) {
            List<List<Integer>> adjList = getAdjList(paths, V);
            int[] answer = new int[V];
            rec(V, adjList, 1, 4, answer);
            return answer;
        }

        private boolean rec(int V, List<List<Integer>> adjList, int node, int colours, int[] answer) {
            if(node == V + 1)return true;
            for(int i = 1; i<=colours; i++) {
                if(isSafe(adjList, node, answer, i)) {
                    answer[node - 1] = i;
                    if(rec(V, adjList, node + 1, colours, answer))return true;
                    answer[node - 1] = -1;
                }
            }
            return false;
        }

        private boolean isSafe(List<List<Integer>> adjList, int node, int[] answer, int colour) {
            for(int v : adjList.get(node)) {
                if(answer[v - 1] == colour)return false;
            }
            return true;
        }

        private List<List<Integer>> getAdjList(int[][] edges, int V) {
            List<List<Integer>> adjList = new ArrayList<>(V + 1);
            for(int i = 0; i<=V; i++) adjList.add(new ArrayList<>());
            for(int[] edge : edges) {
                int u = edge[0], v= edge[1];
                adjList.get(u).add(v);
                adjList.get(v).add(u);
            }
            return adjList;
        }
    }


}
