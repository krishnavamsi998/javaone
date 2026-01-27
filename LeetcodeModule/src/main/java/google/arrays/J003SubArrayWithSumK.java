package google.arrays;

import java.util.HashMap;
import java.util.Map;

/*
https://www.geeksforgeeks.org/problems/subarrays-with-sum-k/1
 */
class SubArrayWithSumK {
    public int countSubarrays(int arr[], int k) {
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);
        int sum = 0, answer = 0;
        for(int i = 0; i<arr.length; i++) {
            sum += arr[i];
            if(map.containsKey(sum - k)) {
                answer += map.get(sum - k);
            }
            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }
        return answer;
    }
}
