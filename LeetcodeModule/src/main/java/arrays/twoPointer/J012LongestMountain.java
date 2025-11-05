package arrays.twoPointer;


/*
https://leetcode.com/problems/longest-mountain-in-array/description/
 */
public class J012LongestMountain {
    public int longestMountain(int[] arr) {
        int answer = 0;
        int n = arr.length;
        for(int i = 1; i < n;) {
            int up = 0, down = 0;
            while(i < n && arr[i] > arr[i-1]){
                up++;
                i++;
            }
            while(i < n && arr[i] < arr[i-1]){
                down++;
                i++;
            }
            if(up > 0 && down > 0) {
                answer = Math.max(answer, up + down + 1);
            }

            while(i < n && arr[i] == arr[i-1])i++;
        }
        return answer;
    }
}
