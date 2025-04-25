package graphs.connectivity;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Stack;

/*
https://www.geeksforgeeks.org/problems/strongly-connected-components-kosarajus-algo/0

1. global time is essential for directed graphs, optional for undirected graphs
    So, global time is standard.
 */
public class J004StronglyConnectedComponentTarjan {

    private int time = 0;
    private void tarjan(ArrayList<ArrayList<Integer>> adjList, int node, int[] disc, int[] low, Stack<Integer> stack, boolean[] inStack, ArrayList<ArrayList<Integer>> answer) {
        disc[node] = low[node] = ++time;
        inStack[node] = true;
        stack.push(node);
        for(int child : adjList.get(node)) {
            if(disc[child] == -1) {
                tarjan(adjList, child, disc, low, stack, inStack, answer);
                low[node] = Math.min(low[node], low[child]);
            } else if(inStack[child]) {
                low[node] = Math.min(low[node], disc[child]);
            }
        }

        if(disc[node] == low[node]) {
            ArrayList<Integer> component = new ArrayList<>();
            while(stack.peek() != node) {
                component.add(stack.peek());
                inStack[stack.peek()] = false;
                component.add(stack.pop());
            }
            component.add(stack.peek());
            inStack[stack.peek()] = false;
            component.add(stack.pop());
            answer.add(component);
        }
    }
    public int SCC(ArrayList<ArrayList<Integer>> adj) {
        int V = adj.size();
        int[] disc = new int[V], low = new int[V];
        Arrays.fill(disc, -1);
        Stack<Integer> stack = new Stack<>();
        boolean[] inStack = new boolean[V];
        ArrayList<ArrayList<Integer>> answer = new ArrayList<>();
        this.time = 0;
        for(int i =0 ; i<V; i++) {
            if(disc[i] == -1) {
                tarjan(adj, i, disc, low, stack, inStack, answer);
            }
        }

        return answer.size();
    }
}
