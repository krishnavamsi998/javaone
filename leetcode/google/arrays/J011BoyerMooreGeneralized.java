package google.arrays;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/*
https://www.geeksforgeeks.org/print-all-array-elements-appearing-more-than-n-k-times/
 */
class BoyerMooreGeneralized {

    public List<Integer> boyerMoore(int[] arr, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        for(int i : arr) {
            if(map.containsKey(i)) map.put(i, map.get(i) + 1);
            else if (map.size() < k-1)map.put(i, 1);
            else {
                for(int key : map.keySet()) {
                    map.put(key, map.get(key) - 1);
                    if(map.get(key) == 0)map.remove(key);
                }
            }
        }

        Map<Integer, Integer> actualCount = new HashMap<>();
        for(int i : arr) {
            if(map.containsKey(i))actualCount.put(i, actualCount.getOrDefault(i, 0) + 1);
        }

        List<Integer> answer = new ArrayList<>();
        for(int key : actualCount.keySet()) {
            if(actualCount.get(key) > arr.length/k)answer.add(key);
        }
        return answer;
    }
}
