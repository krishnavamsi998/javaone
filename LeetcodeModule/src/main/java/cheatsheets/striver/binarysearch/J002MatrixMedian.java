package cheatsheets.striver.binarysearch;
/*
https://www.geeksforgeeks.org/problems/median-in-a-row-wise-sorted-matrix1527/1?utm_source=youtube&utm_medium=collab_striver_ytdescription&utm_campaign=median-in-a-row-wise-sorted-matrix
*/


public class J002MatrixMedian {
    public static class Solution1 {
        int median(int mat[][]) {
            int low = Integer.MAX_VALUE, high = Integer.MIN_VALUE;
            int m = mat.length;
            int n = mat[0].length;
            for(int i =0; i<m; i++) {
                low = Integer.min(low, mat[i][0]);
                high = Integer.max(high, mat[i][n-1]);
            }

            int req = ((n*m)/2);
            while(low <= high) {
                int mid = (low + high)/2;
                int lowerCount = getLowerCount(mat, mid);
                if(lowerCount <= req)low = mid + 1;
                else high = mid - 1;
            }
            return low;
        }

        private int getLowerCount(int mat[][], int target) {
            int count =0 ;
            for(int i = 0; i<mat.length; i++) {
                count += bs(mat[i], 0, mat[i].length - 1, target);
            }
            return count;
        }

        private int bs(int arr[], int l, int r, int target) {
            while (l <= r) {
                int mid = (l + r)/2;
                if(arr[mid] <= target)l = mid + 1;
                else r = mid -1;
            }
            return l;
        }
    }

}