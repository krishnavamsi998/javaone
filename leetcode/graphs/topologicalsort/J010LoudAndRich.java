package graphs.topologicalsort;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

/*
https://leetcode.com/problems/loud-and-rich/description/?envType=problem-list-v2&envId=graph
 */
class LoudAndRich {
    class Solution {
        public int[] loudAndRich(int[][] richer, int[] quiet) {
            int n = quiet.length;
            List<List<Integer>> adjList = getAdjList(richer, n);
            int[] inDegree = new int[n];
            for(int[] edge : richer) {
                inDegree[edge[1]]++;
            }

            int[] answer = new int[n];
            for(int i = 0; i<n; i++)answer[i] = i;

            Queue<Integer> q = new ArrayDeque<>();
            for(int i = 0; i<n; i++) {
                if(inDegree[i] == 0){
                    q.add(i);
                }
            }


            while(!q.isEmpty()) {
                int size = q.size();
                while(size-- > 0) {
                    int node = q.poll();
                    for(int child : adjList.get(node)) {
                        if(quiet[answer[node]] < quiet[answer[child]]) {
                            answer[child] = answer[node];
                        }
                        inDegree[child]--;
                        if(inDegree[child] == 0) {
                            q.add(child);
                        }
                    }
                }
            }
            return answer;

        }

        public List<List<Integer>> getAdjList(int[][] edges, int V) {
            List<List<Integer>> adjList = new ArrayList<>(V);
            for(int i = 0; i<V; i++)adjList.add(new ArrayList<>());
            for(int[] edge : edges) {
                int u = edge[0], v = edge[1];
                adjList.get(u).add(v);
            }
            return adjList;
        }
    }
}
