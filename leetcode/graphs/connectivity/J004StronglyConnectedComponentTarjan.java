package graphs.connectivity;


import java.util.ArrayList;
import java.util.Collections;
import java.util.Stack;

public class J004StronglyConnectedComponentTarjan {

    private void tarjan(ArrayList<ArrayList<Integer>> adj, int node, int time, int[] disc, int[] low, Stack<Integer> stack, boolean[] inStack, ArrayList<ArrayList<Integer>> answer) {
        disc[node] = low[node] = ++time;
        stack.add(node);
        inStack[node] = true;
        for(int child : adj.get(node)) {
            if(disc[child] == -1) {
                tarjan(adj, child, time, disc, low, stack, inStack, answer);
                low[node] = Integer.min(low[node], low[child]);
            }
            else if(inStack[child]) {
                low[node] = Integer.min(low[node], disc[child]);
                //1. can the condition be min(low[node], low[child]]
                //yes, unlike in AP and AE cases, here it can be low[child]
                //Because a branch originating and ending and the child vertix and taking low[child] at ending
                //will only cause issue if the child has a lower low through another branch.
                //However, because of the condition after this for loop,
                //if the child node got a lower low from another branch, taking low[child] won't cause an issue
                //if the child node didn't get a lower low, taking low[child] again also won't cause an issue
            }
        }

        if(low[node] == disc[node]) {
            ArrayList<Integer> component = new ArrayList<>();
            while(stack.peek() != node) {
                component.add(stack.peek());
                inStack[stack.pop()] = false;
            }
            component.add(stack.peek());
            inStack[stack.pop()] = false;
            Collections.sort(component);
            answer.add(component);
        }
    }
    public ArrayList<ArrayList<Integer>> tarjans(int V, ArrayList<ArrayList<Integer>> adj) {
        int[] disc = new int[V], low = new int[V];
        for(int i = 0; i<V; i++) disc[i] = -1;
        Stack<Integer> stack = new Stack<>();
        boolean[] inStack = new boolean[V];
        ArrayList<ArrayList<Integer>> answer = new ArrayList<>();
        for(int i =0; i<V; i++) {
            if(disc[i] == -1) {
                tarjan(adj, i, 0, disc, low, stack, inStack, answer);
            }
        }
        answer.sort((a,b) -> {
            int index = Integer.min(a.size(), b.size());
            int i = 0;
            while(i<index) {
                if(a.get(i) == b.get(i))continue;
                return Integer.compare(a.get(i), b.get(i));
            }
            if(a.size() > b.size())return 1;
            else return -1;
        });
        return answer;
    }
}
