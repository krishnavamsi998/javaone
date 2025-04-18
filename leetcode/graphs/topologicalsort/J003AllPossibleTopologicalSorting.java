package graphs.topologicalsort;

import java.util.*;

/*
https://www.geeksforgeeks.org/all-topological-sorts-of-a-directed-acyclic-graph/
 */
public class J003AllPossibleTopologicalSorting {
    public List<List<Integer>> allPossibleTopologicalSorting(List<List<Integer>> adjList, int V) {
        int[] indegree = new int[V];
        for(List<Integer> children : adjList) {
            for(int child : children) {
                indegree[child]++;
            }
        }

        Stack<Integer> stack = new Stack<>();
        boolean[] visited = new boolean[V];
        List<List<Integer>> answer = new ArrayList<>();

        dfs(adjList, indegree, visited, stack, answer);
        return answer;
    }

    private void dfs(List<List<Integer>> adjList, int[] indegree, boolean[] visited, Stack<Integer> stack, List<List<Integer>> answer) {
        boolean flag = false;
        for(int i = 0; i<visited.length; i++) {
            if(!visited[i] && indegree[i] == 0) {
                stack.push(i);
                for(int child : adjList.get(i)) {
                    indegree[child]--;
                }

                dfs(adjList, indegree, visited, stack, answer);

                stack.pop();
                for(int child : adjList.get(i)) {
                    indegree[child]++;
                }

                flag = true;
            }
        }

        if(!flag){
            answer.add(new ArrayList<>(stack));
            Collections.reverse(answer.getLast());
        }
    }
}
