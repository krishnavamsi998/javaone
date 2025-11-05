package graphs.connectivity;

import java.util.*;

public class J012Hierholzer {

    private int getStartVertex(List<ArrayList<Integer>> adjList, int V) { //Better to use ArrayList to avoid ImmutableList
        int[] inDegree = new int[V], outDegree = new int[V];
        for(int u = 0; u<V; u++) {
            for(int v : adjList.get(u)){
                inDegree[v]++;
                outDegree[u]++;
            }
        }

        int oddCount = 0, startVertex = -1;
        for(int i = 0; i<V; i++) {
            if(inDegree[i] - outDegree[i] == 0)continue;
            else if(outDegree[i] - inDegree[i] == 1) {
                oddCount++;
                startVertex = i; //possible start vertex;
            } else if (inDegree[i] - outDegree[i] == 1) {
                oddCount++;
            } else {
                return -1;
            }

        }

        if(oddCount > 2)return -1;
        if(oddCount == 2)return startVertex;

        for(int i = 0; i<V; i++) if(outDegree[i] != 0)return i; //can also use inDegree;
        return 0; //no edges in the graph and hence taking 0.
    }
    public List<Integer> findEulerPath(List<ArrayList<Integer>> adjList, int V) { //Better to use ArrayList to avoid ImmutableList
        List<Integer> answer = new ArrayList<>();

        int startVertex = getStartVertex(adjList, V);
        if(startVertex == -1)return answer; // no path or circuit

        Stack<Integer> stack = new Stack<>();
        stack.push(startVertex);

        while(!stack.isEmpty()) {
            int current = stack.peek();
            if(current < adjList.size() &&  !adjList.get(current).isEmpty()) {
                int lastNode = adjList.get(current).removeLast();
                stack.push(lastNode);
            } else {
                answer.add(stack.pop());
            }
        }

        Collections.reverse(answer); //not required if it is euler circuit.
        return answer;
    }
}
