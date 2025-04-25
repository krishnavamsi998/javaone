package google.arrays;

/*
https://www.geeksforgeeks.org/problems/minimum-element-in-a-sorted-and-rotated-array3611/1
 */

class SortedAndRotatedMinimum {
    public int findMin(int[] arr) {
        int l = 0, r = arr.length - 1;
        while(l < r) {
            int mid = (l + r)/2;
            if(arr[l] > arr[r]) {
                if(arr[mid] > arr[r]) l = mid + 1;
                else if(arr[mid] < arr[r]) r = mid;
            } else {
                return arr[l];
            }
        }
        return l;
    }
}
