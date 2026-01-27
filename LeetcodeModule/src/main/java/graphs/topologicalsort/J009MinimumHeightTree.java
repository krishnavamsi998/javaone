package graphs.topologicalsort;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

/*
https://leetcode.com/problems/minimum-height-trees/description/?envType=problem-list-v2&envId=graph
 */

class MinimumHeightTree {
    class Solution {
        public List<Integer> findMinHeightTrees(int n, int[][] edges) {
            if(n == 1)return List.of(0);
            List<List<Integer>> adjList = getAdjList(edges, n);
            int[] degree = new int[n];
            for(int[] edge : edges) {
                degree[edge[0]]++;
                degree[edge[1]]++;
            }

            Queue<Integer> q = new ArrayDeque<>();
            for(int i =0 ; i<n; i++) if(degree[i] == 1)q.add(i);

            int remainingNodes = n;

            while(remainingNodes > 2) {
                int size = q.size();
                remainingNodes -= size;
                while(size-- > 0) {
                    int node = q.poll();
                    for(int child : adjList.get(node)) {
                        degree[child]--;
                        if(degree[child] == 1)q.add(child);
                    }
                }
            }

            List<Integer> answer = new ArrayList<>(q);
            return answer;

        }

        private List<List<Integer>> getAdjList(int[][] edges, int V) {
            List<List<Integer>> adjList = new ArrayList<>(V);
            for(int i = 0; i<V; i++) adjList.add(new ArrayList<>());
            for(int[] edge : edges) {
                int u = edge[0], v = edge[1];
                adjList.get(u).add(v);
                adjList.get(v).add(u);
            }
            return adjList;
        }
    }
}
