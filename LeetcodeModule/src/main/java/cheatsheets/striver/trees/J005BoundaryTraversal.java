package cheatsheets.striver.trees;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/*
https://www.geeksforgeeks.org/problems/boundary-traversal-of-binary-tree/1
 */
public class J005BoundaryTraversal {

    private class Node {
        int data;
        Node left, right;
        Node(int data) {
            this.data= data;
        }
        Node(int data, Node left, Node right) {
            this.left = left;
            this.right = right;
        }
    }
    public static class Solution1 {

        ArrayList<Integer> boundaryTraversal(Node root) {
            ArrayList<Integer> answer = new ArrayList<>();
            answer.add(root.data);
            if(isLeaf(root))return answer;

            List<Integer> left = new ArrayList<>(), right = new ArrayList<>(), bottom = new ArrayList<>();
            leftBoundary(root.left, left);
            rightBoundary(root.right, right);
            bottomBoundary(root, bottom);
            for(int i : left)answer.add(i);
            for(int i : bottom)answer.add(i);
            Collections.reverse(right);
            for(int i : right)answer.add(i);
            return answer;
        }

        private void leftBoundary(Node root, List<Integer> left) {
            while(!isLeaf(root)) {
                left.add(root.data);
                if(root.left != null)root = root.left;
                else root = root.right;
            }
        }

        private void rightBoundary(Node root, List<Integer> right) {
            while(!isLeaf(root)) {
                right.add(root.data);
                if(root.right != null)root = root.right;
                else root = root.left;
            }
        }

        private void bottomBoundary(Node root, List<Integer> bottom) {
            if(root == null) return;
            if(isLeaf(root))bottom.add(root.data);
            bottomBoundary(root.left, bottom);
            bottomBoundary(root.right, bottom);
        }

        private boolean isLeaf(Node root) {
            return root.left == null && root.right == null;
        }
    }
}
