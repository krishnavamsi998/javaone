package cheatsheets.striver.trees;

import datastructures.TreeNode;
import org.w3c.dom.Node;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class J002PreInPostOrderInOneTraversal {

    public static class Solution1 {
        private class Pair{
            TreeNode node;
            int visit;

            Pair(TreeNode node, int visit) {
                this.node = node;
                this.visit = visit;
            }
        }
        public List<List<Integer>> preInPost(TreeNode root) {
            Stack<Pair> stack = new Stack<>();
            stack.push(new Pair(root, 1));

            List<Integer> pre = new ArrayList<>(), in = new ArrayList<>(), post = new ArrayList<>();

            while(!stack.isEmpty()) {
                Pair p = stack.peek();
                TreeNode node = p.node;
                int visit = p.visit;

                if(visit == 1) {
                    pre.add(node.val);
                    if(node.left != null) stack.push(new Pair(node.left, 1));
                    p.visit++;
                }
                else if(visit == 2) {
                    in.add(node.val);
                    if(node.right != null)stack.push(new Pair(node.right, 1));
                    p.visit++;
                } else {
                    post.add(node.val);
                    stack.pop();
                }
            }

            return List.of(pre, in, post);
        }
    }
}
