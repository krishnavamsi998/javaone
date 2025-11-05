package graphs.connectivity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Stack;

public class J010HeirholzerEulerTrail {

    private int startVertex(List<List<Integer>> adjList) {
        int n = adjList.size();
        int[] indegree = new int[n], outdegree = new int[n];

        for(int i = 0; i<n; i++) {
            for(int j : adjList.get(i)) {
                indegree[j]++;
                outdegree[i]++;
            }
        }

        int oddCount = 0, startVertex = -1;
        for(int i = 0; i<n; i++) {
            if(indegree[i] == outdegree[i])continue;
            if(indegree[i] - outdegree[i] == 1)oddCount++;
            else if(outdegree[i] - indegree[i] == 1){
                oddCount++;
                startVertex = i;
            } else {
                return -1;
            }
        }

        return startVertex;
    }
    public List<Integer> heirholzer(List<List<Integer>> adjList) {
        List<Integer> answer = new ArrayList<>();

        int start = startVertex(adjList);
        if(start == -1)return answer;

        Stack<Integer> stack = new Stack<>();
        stack.push(start);
        while(!stack.isEmpty()) {
            int node = stack.peek();
            if(!adjList.get(node).isEmpty()) {
                int lastNode = adjList.get(node).removeLast();
                stack.push(lastNode);
            } else {
                answer.add(stack.pop());
            }
        }

        Collections.reverse(answer);
        return answer;
    }
}
