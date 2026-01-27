package trees.bottomup;

import datastructures.TreeNode;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class J018FindDuplicateSubtrees {

    public List<TreeNode> findDuplicateSubtrees(TreeNode root) {
        List<TreeNode> answer = new ArrayList<>();
        Map<String, Integer> map = new HashMap<>();

        rec(root, answer, map);
        return answer;
    }

    private String rec(TreeNode root, List<TreeNode> answer, Map<String, Integer> map) {
        if(root == null) return "";
        String key = root.val + "#" + rec(root.left, answer, map) + "#" + rec(root.right, answer, map);
        map.put(key, map.getOrDefault(key, 0) + 1);
        if(map.get(key) == 2)answer.add(root); // beware of this condition
        return key;
    }
}
