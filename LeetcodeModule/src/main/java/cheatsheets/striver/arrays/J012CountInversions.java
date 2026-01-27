package cheatsheets.striver.arrays;

/*
https://www.geeksforgeeks.org/problems/inversion-of-array-1587115620/1?itm_source=geeksforgeeks&itm_medium=article&itm_campaign=practice_card

*/

public class J012CountInversions {
    public static class Solution1 {
        public int inversionCount(int arr[]) {
            return mergeCount(arr, 0, arr.length-1);
        }

        static int mergeCount(int arr[], int l, int r) {
            if(l >= r)return 0;
            int mid = (l + r)/2;
            int inversions = 0;
            inversions += mergeCount(arr, l, mid);
            inversions += mergeCount(arr, mid + 1, r);
            inversions += merge(arr, l, mid, r);
            return inversions;
        }

        static int merge(int[] arr, int l, int mid, int r) {
            int leftSize = mid - l + 1;
            int rightSize = r - mid;
            int left[] = new int[leftSize], right[] = new int[rightSize];
            for(int k = 0; k<leftSize; k++) {
                left[k] = arr[l + k];
            }
            for(int k = 0; k<rightSize; k++)right[k] = arr[mid + 1 + k];

            int i = 0, j = 0, k = l;
            while(i < leftSize && j < rightSize) {
                if(left[i] <= right[j]) {
                    arr[k++] = left[i++];
                } else {
                    arr[k++] = right[j++];
                }
            }
            while(i<leftSize)arr[k++] = left[i++];
            while(j<rightSize)arr[k++] = right[j++];

            int inversions = 0;
            i = 0; j = 0;
            while(i < leftSize) {
                while(j < rightSize && left[i] > right[j])j++;
                inversions += j; i++;
            }
            return inversions;
        }
    }
}