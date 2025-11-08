package cheatsheets.striver.arrays;

/*
https://leetcode.com/problems/search-a-2d-matrix/description/
 */

public class J018SearchIn2DMatrix {

    public static class Solution1 {
        public boolean searchMatrix(int[][] matrix, int target) {
            int matIndex = bsMat(matrix, target);
            if(matIndex == -1)return false;
            int arrIndex = bsArr(matrix[matIndex], target);
            return arrIndex == -1? false : true;
        }

        private int bsMat(int[][] mat, int target) {
            int i = 0, j = mat.length -1;
            while (i <= j) {
                int mid = (i + j)/2;
                int startValue = mat[mid][0];
                if(startValue == target)return mid;
                else if (startValue > target) j = mid - 1;
                else i = mid + 1;
            }
            return j;
        }

        private int bsArr(int[] arr, int target) {
            int l = 0, r = arr.length - 1;
            while(l <= r) {
                int mid = (l + r)/2;
                if(arr[mid] == target)return mid;
                else if(arr[mid] > target)r = mid - 1;
                else l = mid + 1;
            }
            return -1;
        }
    }
}
