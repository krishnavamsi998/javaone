package cheatsheets.striver.greedy;

import java.util.Arrays;

/*
https://www.geeksforgeeks.org/problems/minimum-platforms-1587115620/1
 */
public class J002NumberOfPlatformsRequired {
    public class Solution1 {
        static int findPlatform(int arr[], int dep[]) {
            Arrays.sort(arr);
            Arrays.sort(dep);
            int i = 0, j = 0, n = arr.length;
            int count = 0, answer = 0;
            while(i<n) {
                if(arr[i] <= dep[j]) {
                    count++;i++;
                } else {
                    count--;j++;
                }
                answer = Math.max(answer, count);
            }
            return answer;
        }
    }
}
