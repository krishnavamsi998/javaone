package cheatsheets.striver.heap;

import java.util.*;

/*
https://www.geeksforgeeks.org/problems/maximum-sum-combination/1
 */
public class J004MaximumSumCombination {
    public static class Solution {
        static List<Integer> maxCombinations(int n, int k, int a[], int b[]) {
            Arrays.sort(a);
            Arrays.sort(b);
            for(int i = 0; i<n/2; i++){
                int temp = a[i];
                a[i] = a[n-1-i];
                a[n-1-i] = temp;

                temp = b[i];
                b[i] = b[n-1-i];
                b[n-1-i] = temp;
            }

            PriorityQueue<int[]> pq = new PriorityQueue<>((x, y) -> y[0] - x[0]);
            pq.add(new int[]{a[0] + b[0], 0, 0});
            HashSet<String> visited = new HashSet<>();
            visited.add(0 + "+" + 0);
            List<Integer> answer = new ArrayList<>();
            while(k-- != 0) {
                int[] comb = pq.poll();
                int sum = comb[0];
                int i = comb[1], j = comb[2];
                answer.add(sum);

                String key1 = (i + 1) + "+" + j, key2 = i + "+" + (j+1);
                if(i + 1 < n && !visited.contains(key1)){
                    pq.add(new int[]{a[i+1] + b[j], i + 1, j});
                    visited.add(key1);
                }
                if(j + 1 < n && !visited.contains(key2)){
                    pq.add(new int[]{a[i] + b[j+1], i, j+1});
                    visited.add(key2);
                }
            }

            return answer;

        }
    }
}
