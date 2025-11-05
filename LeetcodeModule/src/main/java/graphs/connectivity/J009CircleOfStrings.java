package graphs.connectivity;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class J009CircleOfStrings {

    private boolean isEvenDegree(Map<Character, List<Character>> adj) {
        int[] indegree = new int[127], outdegree = new int[127];
        Map<Integer, Integer> ma = new HashMap<>();
        ma.valu
        for(Map.Entry<Character, List<Character>> each : adj.entrySet()) {
            outdegree[each.getKey()] = each.getValue().size();
            for(Character v : each.getValue()) {
                indegree[v]++;
            }
        }

        for(int i=0; i<127; i++) {
            if(indegree[i] != outdegree[i])return false;
        }
        return true;
    }

    private boolean isConnected(Map<Character, List<Character>> adj) {
        Character u = adj.keySet().iterator().next();
        boolean visited[] = new boolean[127];
        dfs(adj, u, visited);

        for(char c : adj.keySet()) {
            if(!visited[c])return false;
        }
        return true;
    }

    private void dfs(Map<Character, List<Character>> adj, char u, boolean[] visited) {
        visited[u] = true;
        for(char v: adj.get(u)) {
            if(!visited[v])dfs(adj, v, visited);
        }
    }
    public int isCircle(String arr[]) {
        Map<Character, List<Character>> adj = new HashMap<>();
        for(String s : arr) {
            if(!adj.containsKey(s.charAt(0))) adj.put(s.charAt(0), new ArrayList<>());
            adj.get(s.charAt(0)).add(s.charAt(s.length() - 1));
        }

        if(isEvenDegree(adj) && isConnected(adj))return 1;
        return 0;
    }
}
