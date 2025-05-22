package Ztesting;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        for(int i = 0; i<n; i++) {
            String word = br.readLine();
            if(word.length() >= 10) {
                System.out.println(word.charAt(0) + String.valueOf(word.length() - 2) + word.charAt(word.length() - 1) );
            } else {
                System.out.println();
            }
        }

        br.close();
    }
}
//class Solution {
//
//    private Map<String, Integer> memo = new HashMap<>();
//    public int minRaisesInPiano(int[] arr) {
//        int answer = Integer.MAX_VALUE;
//        for(int i = 0; i<5; i++) {
//            answer = Math.min(answer, 1 + rec(arr, 1, arr[0] + 4 - i, arr[0] - i) );
//        }
//        return answer - 1;
//    }
//
//    private int rec(int[] arr, int ind, int maxReachable, int minReachable) {
//        if(ind == arr.length)return 0;
//        String key = ind + "#" + maxReachable + "#" + minReachable;
//        if(memo.containsKey(key))return memo.get(key);
//
//        int answer = Integer.MAX_VALUE;
//        if(arr[ind] >= minReachable && arr[ind] <= maxReachable) answer = Math.min(answer, rec(arr, ind + 1, maxReachable, minReachable) );
//        for(int i = 0; i<5; i++) {
//            answer = Math.min(answer, 1 + rec(arr, ind + 1, arr[ind] + 4 - i, arr[ind] - i) );
//        }
//        memo.put(key, answer);
//        return answer;
//    }
//
//}

public class Nothing {
    public static void main(String[] args) {
        Solution solution  = new Solution();
        int answer = solution.minRaisesInPiano(new int[]{50, 49});
        System.out.println(answer);
    }
}
