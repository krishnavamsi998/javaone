package trees.bottomup;

import java.util.ArrayList;
import java.util.List;


/**
 * Very Very Very good question practice again.
 *  * Very Very Very good question practice again.
 *   * Very Very Very good question practice again.
 *    * Very Very Very good question practice again.
 *     * Very Very Very good question practice again.
 *      * Very Very Very good question practice again.
 */

public class J026NumberOfNodesInTheSubtreeWithSameLabel {

    public static class Solution1 {

        private int[] answer;
        public int[] countSubTrees(int n, int[][] edges, String labels) {
            answer = new int[n];
            List<List<Integer>> adjList = new ArrayList<>(n);
            for(int i = 0; i<n; i++)adjList.add(new ArrayList<>());
            for(int[] edge : edges) {
                int u = edge[0], v = edge[1];
                adjList.get(u).add(v);
                adjList.get(v).add(u);
            }

            int[] freq = new int[123];
            rec(adjList, 0, -1, labels.toCharArray(), freq);
            return answer;
        }

        private void rec(List<List<Integer>> adjList, int node, int parent, char[] labels, int[] freq) {
            int startValue = freq[labels[node]];
            for(int child : adjList.get(node)) {
                if(child == parent)continue;
                rec(adjList, child, node, labels, freq);
            }
            freq[labels[node]]++;
            answer[node] = freq[labels[node]] - startValue;
            return;
        }
    }
}
