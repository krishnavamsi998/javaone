package trees.bottomup;

import datastructures.TreeNode;

import java.util.ArrayList;
import java.util.List;

public class J005NumberOfGoodLeafNodePairs {

    public static class Solution1 {
        private int answer = 0;

        public int countPairs(TreeNode root, int distance) {
            rec(root, distance);
            return answer;
        }

        private List<Integer> rec(TreeNode root, int distance) {
            if(root == null)return new ArrayList<>();
            if(root.left == null && root.right == null)return List.of(1);
            List<Integer> left = rec(root.left, distance);
            List<Integer> right = rec(root.right, distance);

            for(int i : left) {
                for(int j : right) {
                    if(i + j <= distance) answer++;
                }
            }

            List<Integer> list = new ArrayList<>();
            for(int i : left) if(i + 1 < distance)list.add(i + 1);
            for(int j : right) if(j + 1 < distance)list.add(j + 1);
            return list;
        }
    }

    public static class Solution2 {

        private int count = 0;
        private int distance;
        public int countPairs(TreeNode root, int distance) {
            if(distance <= 1)return 0;
            this.distance = distance;
            this.count = 0;

            rec(root);

            return this.count;
        }

        private int[] rec(TreeNode root) {
            int[] arr = new int[distance];
            if(root == null)return arr;

            if(root.left == null && root.right == null){
                arr[1] = 1;
                return arr;
            }

            int[] left = rec(root.left);
            int[] right = rec(root.right);

            for(int i = 1; i + 1<distance; i++) {
                arr[i + 1] = left[i] + right[i];
            }

            for(int i = 1; i<distance; i++) {
                left[i] += left[i-1];
            }

            for(int i = 1; i<distance; i++) {
                count += left[i]*right[distance - i];
            }

            return arr;
        }
    }
}
