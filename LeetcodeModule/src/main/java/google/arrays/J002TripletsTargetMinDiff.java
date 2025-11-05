package google.arrays;

import java.util.Arrays;
/*
https://www.geeksforgeeks.org/problems/3-sum-closest/1
 */
class TripletsTargetMinDiff {
    static int closest3Sum(int[] arr, int target) {
        Arrays.sort(arr);
        int n = arr.length;
        int answer = 0, minDiff = Integer.MAX_VALUE;
        for(int i = 0; i < n-2; i++) {
            int a = i + 1, b = n-1;
            int find = target - arr[i];
            while(a < b) {
                if(arr[a] + arr[b] == find)return target;
                if(arr[a] + arr[b] < find) {
                    int diff = find - (arr[a] + arr[b]);
                    if(diff < minDiff) {
                        minDiff = diff;
                        answer = arr[a] + arr[b] + arr[i];
                    }
                    a++;
                } else {
                    int diff = (arr[a] + arr[b]) - find;
                    if(diff <= minDiff) {
                        minDiff = diff;
                        answer = arr[a] + arr[b] + arr[i];
                    }
                    b--;
                }
            }
        }

        return answer;
    }
}
