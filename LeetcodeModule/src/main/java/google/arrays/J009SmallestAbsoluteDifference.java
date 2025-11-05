package google.arrays;

import java.util.Arrays;

/*
https://www.geeksforgeeks.org/problems/smallest-absolute-difference4320/1
 */
class SmallestAbsoluteDifference {
    private long countPairs(int[] arr, int n, int value) {
        long count = 0;
        int left = 0;
        for(int right = 0; right <n; right++) {
            while(left < right && arr[right] - arr[left] > value){
                //left < right is not required for > case. For >= case it is required.is
                left++;
            }
            count += right - left;
        }
        return count;
    }

    public long kthDiff(int arr[], int n, int k){
        Arrays.sort(arr);
        int high = arr[n - 1] - arr[0];
        int low = 0;
        while(low <= high) {
            int mid = (low + high)/2;
            long pairs = countPairs(arr, n, mid);
            if(pairs >= k)high = mid - 1;
            else low = mid + 1;
        }
        return low;
    }
}


class SmallestAbsoluteDifference2 {
    private long countPairs(int[] arr, int n, int value) {
        long count = 0;
        int left = 0;
        for(int right = 0; right <n; right++) {
            while(left < right && arr[right] - arr[left] >= value){
                left++;
            }
            count += right - left;
        }
        return count;
    }

    public long kthDiff(int arr[], int n, int k){
        Arrays.sort(arr);
        int high = arr[n - 1] - arr[0];
        int low = 0;
        while(low <= high) {
            int mid = (low + high)/2;
            long pairs = countPairs(arr, n, mid);
            if(pairs >= k)high = mid - 1;
            else low = mid + 1;
        }
        return high;
    }
}