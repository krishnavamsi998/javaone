package trees.bottomup;

import datastructures.TreeNode;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class J016MostFrequentSubtreeSum {

    public static class Solution1 {

        public int[] findFrequentTreeSum(TreeNode root) {
            Map<Integer, Integer> freq = new HashMap<>();
            rec(root, freq);
            int maxFreq = 0;
            for(Integer value : freq.values()) maxFreq = Math.max(maxFreq, value);
            List<Integer> answer = new ArrayList<>();
            for(Map.Entry<Integer, Integer> entry : freq.entrySet()) {
                if(entry.getValue() == maxFreq) answer.add(entry.getKey());
            }

            return answer.stream().mapToInt(Integer::intValue).toArray();
        }

        private int rec(TreeNode root, Map<Integer, Integer> freq) {
            if(root == null) return 0;
            int total = root.val + rec(root.left, freq) + rec(root.right, freq);
            freq.put(total, freq.getOrDefault(total, 0) + 1);
            return total;
        }
    }
}
