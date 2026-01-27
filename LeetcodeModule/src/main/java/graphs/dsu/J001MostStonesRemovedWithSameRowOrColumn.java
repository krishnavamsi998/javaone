package graphs.dsu;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/*
https://leetcode.com/problems/most-stones-removed-with-same-row-or-column/?envType=problem-list-v2&envId=graph
 */
class MostStonesRemovedWithSameRowOrColumn {
    public int removeStones(int[][] stones) {
        Map<Integer, Integer> parent = new HashMap<>();
        for(int[] stone : stones) {
            int x = stone[0], y = ~stone[1];
            union(parent, x, y);
        }

        Set<Integer> uniqueParents = new HashSet<>();
        for(int key : parent.keySet()){
            uniqueParents.add(find(parent, key));
        }

        return stones.length - uniqueParents.size();

    }

    private int find(Map<Integer, Integer> parent, int x) {
        parent.putIfAbsent(x, x);
        if(parent.get(x) != x)parent.put(x, find(parent, parent.get(x)));
        return parent.get(x);
    }

    private void union(Map<Integer, Integer> parent, int x, int y) {
        parent.put(find(parent, x), find(parent, y));
    }
}
