package graphs.connectivity;

import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.HashSet;

/*
https://www.geeksforgeeks.org/problems/articulation-point-1/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card

1. For undirected graph, the time can be local
2. For directed graph, the time should be global for AP, AE and SCC
3. For cycles and AP, AE, SCC related things, weight of the graph won't matter
4. Tarjan algorithm facts:
    1. Visited array can be removed if we use disc filled with -1 (AE, AP, SCC)
    2. children (AP)
    3. child != parent (optional for directed AE)
    4. inStack for SCC

*/


class J001ArticulationPointsTarjan {
    private void tarjan(ArrayList<ArrayList<Integer>> adj, int parent, int node, int time, int[] disc, int[] low, boolean[] visited, Set<Integer> ap) {
        visited[node] = true;
        disc[node] = low[node] = ++time;

        int children = 0;
        for(int child : adj.get(node)) {
            if(!visited[child]) {
                children++;
                tarjan(adj, node, child, time, disc, low, visited, ap);
                low[node] = Integer.min(low[node], low[child]);
                if(parent != -1 && low[child] >= disc[node]) {
                    ap.add(node);
                }
                //1. why parent != -1 is required?
                //because what if the selected node(through for loop)
                //has only one branch? In that case even if low[child] >= disc[node], the node
                //will not be an ap point.
                //2. Okay what if the selected node(through for loop) has multiple branch which can only be visited though this node?
                //That is where the last statement in this function comes.
                //3. Why not low[child] >= low[node]?
                //because of the statement before the if condition.
                //Also, if the node got lower low through one branch and another branch got low lower than disc
                //but higher than the first branch, then current node would be considered as an AP which is not the case
            } else {
                if(child != parent) {
                    //1. For directed or undirected graph, this condition is essential for calculating APs

                    low[node] = Integer.min(low[node], disc[child]);
                    //1. why min(low[node], disc[child]) and not min(low[node], low[child]) ?
                    //disc because child is not parent, the current branch has started from child and ending at child.
                    //this child(start vertix of the current branch) might have it's low lowered because of another branch
                    //starting from the itself.
                    //2. is child != parent necessary?
                    //Won't matter for calculating AP points in directed and undirected graph
                    //For AE, it is required.
                }
            }
        }

        if(parent == -1 && children > 1) ap.add(node);
        //if a node has two branches and both of them can only be visited through this node
        //then this node will always be a ap point
        //if the node has only one branch, the if condition low[child] >= disc[node]
        //will make the node an ap point which is not the case
        //if parent is -1 and the node is part of a loop and has another branch originating from it
        //which can only be traversed though this node, then this node will be an ap point
        //however, this case can be caught at low[child] >= disc[node] condition, but
        //it is caught here.
    }
    public ArrayList<Integer> articulationPoints(int V,ArrayList<ArrayList<Integer>> adj)
    {
        int[] disc = new int[V], low = new int[V];
        boolean[] visited = new boolean[V];
        Set<Integer> ap = new HashSet<>();
        for(int i = 0; i<V; i++) {
            if(!visited[i]) tarjan(adj, -1, i, 0, disc, low, visited, ap);
        }
        ArrayList<Integer> answer = new ArrayList<>(ap);
        Collections.sort(answer);
        if(answer.size() == 0)answer.add(-1);
        return answer;
    }
}