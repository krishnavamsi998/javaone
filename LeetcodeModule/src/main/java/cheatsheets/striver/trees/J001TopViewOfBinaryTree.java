package cheatsheets.striver.trees;

import java.util.*;

/*
https://www.geeksforgeeks.org/problems/top-view-of-binary-tree/1
 */
public class J001TopViewOfBinaryTree {
    public static class Solution1 {

        private class Node {
            int data;
            Node left, right;
            Node(int data) {
                this.data = data;
                this.left = null;
                this.right = null;
            }
            Node(int data, Node left, Node right) {
                this.data = data;
                this.left = left;
                this.right = right;
            }
        }
        private class Pair {
            Node node;
            int pos;
            Pair(Node node, int pos) {
                this.node = node;
                this.pos = pos;
            }
        }

        public ArrayList<Integer> topView(Node root) {

            Map<Integer, Integer> map = new HashMap<>();
            int leftMost = 0;
            Queue<Pair> q = new ArrayDeque<>();

            q.add(new Pair(root, 0));

            while(!q.isEmpty()) {
                Pair p = q.poll();
                Node node = p.node;
                int pos = p.pos;
                leftMost = Math.min(leftMost, pos);
                if(!map.containsKey(pos))map.put(pos, node.data);
                if(node.left != null)q.add(new Pair(node.left, pos -1));
                if(node.right != null)q.add(new Pair(node.right, pos + 1));
            }

            ArrayList<Integer> answer = new ArrayList<>(map.size());
            for(int i = 0; i<map.size(); i++) answer.add(null);
            for(int key : map.keySet()) {
                answer.set(key - leftMost, map.get(key));
            }

            return answer;
        }
    }
}
