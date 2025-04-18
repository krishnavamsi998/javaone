package cheatsheets.striver.trees;

import datastructures.TreeNode;
import java.util.*;
import java.util.AbstractMap.SimpleEntry;

/*
https://leetcode.com/problems/vertical-order-traversal-of-a-binary-tree/
*/
class Solution {
    public List<List<Integer>> verticalTraversal(TreeNode root) {
        List<List<Integer>> left = new ArrayList<>(), right = new ArrayList<>();
        Comparator<SimpleEntry<TreeNode, Integer>> customComparator = (a,b) -> {
            if(a.getValue() == b.getValue()) {
                return Integer.compare(a.getKey().val, b.getKey().val);
            }
            return Integer.compare(a.getValue(), b.getValue());
        };
        Queue<SimpleEntry<TreeNode, Integer>> q = new PriorityQueue<>(customComparator);
        q.add(new SimpleEntry<>(root, 0));
        while(!q.isEmpty()) {
            int size = q.size();
            Queue<SimpleEntry<TreeNode, Integer>> tempQ = new PriorityQueue<>(customComparator);
            while(size-- != 0) {
                TreeNode node = q.peek().getKey();
                int pos = q.peek().getValue();
                q.poll();
                if(pos >= 0) {
                    if(pos >= right.size()) {
                        right.add(new ArrayList<>());
                    }
                    right.get(pos).add(node.val);
                } else {
                    int tempPos = -pos - 1;
                    if(tempPos >= left.size()) {
                        left.add(new ArrayList<>());
                    }
                    left.get(tempPos).add(node.val);
                }

                if(node.left != null) {
                    tempQ.add(new SimpleEntry<>(node.left, pos - 1));
                }
                if(node.right != null) {
                    tempQ.add(new SimpleEntry<>(node.right, pos + 1));
                }
            }
            q = tempQ;
        }

        Collections.reverse(left);
        left.addAll(right);
        return left;
    }
}