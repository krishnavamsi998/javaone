package google.googleSDESheet;

import java.util.TreeMap;

/*
https://leetcode.com/problems/find-original-array-from-doubled-array/
 */
class OriginalArrayFromDoubleArray {
    public int[] findOriginalArray(int[] changed) {
        if(changed.length%2 == 1)return new int[]{};
        TreeMap<Integer, Integer> map = new TreeMap<>();
        for(int i : changed)map.put(i, map.getOrDefault(i, 0) + 1);
        int[] arr = new int[changed.length/2];
        int j = 0;
        for(int x : map.keySet()) {
            if(map.get(x) == 0)continue;
            int want = 2*x;
            if(!map.containsKey(want) || map.get(x) > map.get(want))return new int[]{};
            map.put(want, map.get(want) - map.get(x));
            int size = map.get(x);
            while(size-- != 0)arr[j++] = x;
        }
        return arr;
    }
}
