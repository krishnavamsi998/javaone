package meta;

import datastructures.TreeNode;

import java.util.*;

/*
https://leetcode.com/problems/all-nodes-distance-k-in-binary-tree/description/
 */

public class J019NodesAtDistanceKInBinaryTree {
    public static class Solution1 {
        Map<TreeNode, TreeNode> parentMap;
        public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
            parentMap = new HashMap<>();
            makeParentMap(root);

            Queue<TreeNode> q = new ArrayDeque<>();
            q.offer(target);
            Set<TreeNode> visited = new HashSet<>();
            visited.add(target);
            int d = 0;
            while(!q.isEmpty()) {
                if(d==k)break;
                int size = q.size();
                while(size-- !=0) {
                    TreeNode node = q.poll();
                    for(TreeNode neighbour : getNeighbours(node)) {
                        if(visited.contains(neighbour))continue;
                        q.offer(neighbour);
                        visited.add(neighbour);
                    }
                }
                d++;
            }

            List<Integer> answer = new ArrayList<>();
            while(!q.isEmpty())answer.add(q.poll().val);
            return answer;
        }

        private void makeParentMap(TreeNode root) {
            if(root == null)return;
            if(root.left != null)parentMap.put(root.left, root);
            if(root.right != null)parentMap.put(root.right, root);
            makeParentMap(root.left);
            makeParentMap(root.right);
        }

        private List<TreeNode> getNeighbours(TreeNode root) {
            if(root == null)return null;
            List<TreeNode> neighbours = new ArrayList<>();
            if(root.left != null)neighbours.add(root.left);
            if(root.right != null)neighbours.add(root.right);
            if(parentMap.containsKey(root))neighbours.add(parentMap.get(root));
            return neighbours;
        }
    }
}
