package graphs.topologicalsort;

import java.util.*;


/*
https://www.geeksforgeeks.org/maximum-edges-can-added-dag-remains-dag/
 */
public class J005MaximumNoOfEdgesPreservingDAG {
    public AbstractMap.SimpleEntry<List<int[]>, Integer> maxEdges(List<List<Integer>> adjList, int V) {
        List<Integer> topo = getTopologicalSort(adjList, V);

        boolean[] visited = new boolean[V];
        List<int[]> edges = new ArrayList<>();
        for(int i=0; i<topo.size(); i++) {
            for(int child : adjList.get(topo.get(i))) {
                visited[child] = true;
            }
            for(int j = i + 1; j<V; j++) {
                if(!visited[topo.get(j)]) {
                    edges.add(new int[]{topo.get(i), topo.get(j)});
                }
                visited[topo.get(j)] = false;
            }
        }

        int count = (V*(V + 1))/2; //total no. of edges

        return new AbstractMap.SimpleEntry<List<int[]>, Integer>(edges, count);
    }

    private List<Integer> getTopologicalSort(List<List<Integer>> adjList, int V) {
        int[] indegree = new int[V];
        for(List<Integer> children : adjList) {
            for(int child : children) {
                indegree[child]++;
            }
        }

        Queue<Integer> q = new ArrayDeque<>();
        for(int i = 0; i<V; i++) {
            if(indegree[i] == 0) {
                q.add(i);
            }
        }

        List<Integer> answer = new ArrayList<>();
        while(!q.isEmpty()) {
            int node = q.poll();
            answer.add(node);
            for(int child : adjList.get(node)) {
                indegree[child]--;
                if(indegree[child] == 0) {
                    q.add(child);
                }
            }
        }

        return answer;
    }
}
