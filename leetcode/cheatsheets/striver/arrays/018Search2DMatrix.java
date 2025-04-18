package leetcode.cheatsheets.striver.arrays;


/*
https://leetcode.com/problems/search-a-2d-matrix/
*/


class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int arrIndex = searchMatrix(matrix, target, 0, matrix.length - 1);
        if(arrIndex < 0)return false; //imp imp imp imp imp imp imp imp imp imp imp
        return searchArray(matrix[arrIndex], target, 0, matrix[arrIndex].length-1);
    }

    int searchMatrix(int[][] matrix, int target, int l, int r) {
        if(l>r)return r;
        int mid = (l + r)/2;
        if(matrix[mid][0] <= target) return searchMatrix(matrix, target, mid + 1, r);
        else return searchMatrix(matrix, target, l, mid - 1);
    }

    boolean searchArray(int[] arr, int target, int l, int r) {
        if(l > r)return false;
        int mid = (l + r)/2;
        if(arr[mid] == target)return true;
        if(arr[mid] > target)return searchArray(arr, target, l, mid - 1);
        else return searchArray(arr, target, mid + 1, r);        
    }
}