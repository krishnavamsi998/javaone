package google.arrays;

/*
https://www.geeksforgeeks.org/largest-sum-contiguous-subarray/
 */
class Kadane {
    int maxSubarraySum(int[] arr) {
        int currMax = arr[arr.length - 1], answer = currMax;
        for(int i = arr.length - 2; i >= 0; i--) {
            currMax = Math.max(arr[i], currMax + arr[i]);
            answer = Math.max(answer, currMax);
        }
        return answer;
    }
}
