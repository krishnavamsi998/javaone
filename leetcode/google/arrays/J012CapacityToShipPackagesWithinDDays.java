package google.arrays;

/*
https://www.geeksforgeeks.org/problems/capacity-to-ship-packages-within-d-days/1
 */
class CapacityToShipPackagesWithinDDays {
    static int leastWeightCapacity(int[] arr, int n, int d) {
        int high = 0, low = Integer.MIN_VALUE;
        for(int i : arr) {
            high += i;
            low = Math.max(low, i);
        }


        while(low <= high) {
            int mid = (low + high)/2;
            int days = getDays(arr, mid);
            if(days > d)low = mid + 1;
            else high = mid-1;
        }
        return low;
    }

    private static int getDays(int[] arr, int cap) {
        int days = 1, curr = 0;
        for(int i = 0; i<arr.length; i++) {
            if(curr + arr[i] <= cap) curr += arr[i];
            else {
                curr = arr[i];
                days++;
            }
        }
        return days;
    }
}
