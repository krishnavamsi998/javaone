package arrays.twoPointer;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/*
https://leetcode.com/problems/fruit-into-baskets/description/
 */
public class J028FruitsInBasket {

    public static class Solution1 {
        public int totalFruit(int[] fruits) {
            Map<Integer, Integer> map = new HashMap<>();
            int l = 0, r = 0, answer = 0;
            while(r < fruits.length) {
                map.put(fruits[r], map.getOrDefault(fruits[r], 0) + 1);

                while(map.size() > 2) {
                    if(map.get(fruits[l]) == 1)map.remove(fruits[l]);
                    else map.put(fruits[l], map.get(fruits[l]) -1);
                    l++;
                }
                r++;
                answer = Math.max(answer, r - l);
            }
            return answer;
        }
    }
}
