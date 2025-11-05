package graphs.cycles;


import java.util.*;

/*
https://leetcode.com/problems/clone-graph/

Q. clone a undirected connected graph.
 */
class Node {
    int val;
    List<Node> neighbors;
    Node (int val) {
        this.val = val;
        neighbors = new ArrayList<>();
    }
}
class J004DFS {
    public Node cloneGraph(Node node) {
        if(node == null)return null;
        Map<Node, Node> map = new HashMap<>();
        return dfs(node, null, map);
    }

    private Node dfs(Node node, Node parent, Map<Node, Node> map) {
        if(map.containsKey(node))return map.get(node);
        Node clone = new Node(node.val);
        clone.neighbors = new ArrayList<>();
        map.put(node, clone);

        for(Node child : node.neighbors) {
            clone.neighbors.add(dfs(child, node, map));
        }

        return clone;
    }
}


class J004BFS {
    public Node cloneGraph(Node node) {
        if(node == null)return null;
        Map<Node, Node> map = new HashMap<>();
        Queue<Node> q = new ArrayDeque<>();
        q.add(node);
        map.put(node, new Node(node.val));

        while(!q.isEmpty()) {
            Node current = q.poll();
            for(Node child : current.neighbors) {
                if(!map.containsKey(child)) {
                    map.put(child, new Node(child.val));
                    q.offer(child);
                }
                map.get(current).neighbors.add(map.get(child));
            }
        }
        return map.get(node);
    }

}