package cheatsheets.striver.trees;

import datastructures.TreeNode;
import java.util.*;
import java.util.AbstractMap.SimpleEntry;

/*
https://leetcode.com/problems/vertical-order-traversal-of-a-binary-tree/
*/

public class J004VerticalOrderTraversal {
    public static class Solution1 {
        private class Pair {
            TreeNode node;
            int row, col;
            Pair(TreeNode node, int row, int col) {
                this.node = node;
                this.row = row;
                this.col = col;
            }
        }
        public List<List<Integer>> verticalTraversal(TreeNode root) {
            PriorityQueue<Pair> pq = new PriorityQueue<>((a,b) -> {
                if(a.row == b.row) {
                    if(a.col == b.col) {
                        return Integer.compare(a.node.val, b.node.val);
                    } else {
                        return Integer.compare(a.col, b.col);
                    }
                } else {
                    return Integer.compare(a.row, b.row);
                }
            });

            pq.add(new Pair(root, 0, 0));

            Map<Integer, List<Integer>> map = new HashMap<>();
            int leftMost = 0;
            while(!pq.isEmpty()) {
                Pair p = pq.poll();
                TreeNode node = p.node;
                int col = p.col;
                leftMost = Math.min(leftMost, col);
                if(!map.containsKey(col)) {
                    map.put(col, new ArrayList<>());
                }
                map.get(col).add(node.val);

                if(node.left != null)pq.add(new Pair(node.left, p.row + 1, col -1 ));
                if(node.right != null)pq.add(new Pair(node.right, p.row + 1, col + 1));
            }

            List<List<Integer>> answer = new ArrayList<>(map.size());
            for(int i = 0; i<map.size(); i++)answer.add(null);
            for(int key : map.keySet()) {
                answer.set(key - leftMost, map.get(key));
            }

            return answer;
        }
    }
}
