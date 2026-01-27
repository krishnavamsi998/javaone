package google.googleSDESheet;

import java.util.Map;
import java.util.TreeMap;

import static java.lang.Math.abs;

/*
https://leetcode.com/problems/array-of-doubled-pairs/
 */
class ArrayOfDoublePairs {
    public boolean canReorderDoubled(int[] arr) {
        Map<Integer, Integer> map = new TreeMap<>(), map2 = new TreeMap<>();
        for(int i : arr) {
            map.put(i, map.getOrDefault(i, 0) + 1);
        }
        for(int x : map.keySet()) {
            if(map.get(x) == 0)continue;
            int want = x < 0? x/2: 2*x;
            if(x < 0 && (-x)%2 == 1)return false;
            if(!map.containsKey(want) || map.get(x) > map.get(want)) {
                return false;
            }
            map.put(want, map.get(want) - map.get(x));
        }

        return true;
    }
}
