package cheatsheets.striver.heap;

/*
https://www.geeksforgeeks.org/problems/convert-min-heap-to-max-heap-1666385109/1
 */
public class J002MinHeapToMaxHeap {

    public static class Solution {
        static void convertMinToMaxHeap(int N, int arr[]) {
            for(int i = N/2 - 1; i>=0; i--) {
                maxHeapify(arr, i);
            }
        }

        private static void maxHeapify(int[] arr, int i) {
            int largest = i, left = 2*i + 1, right = 2*i + 2;
            if(left < arr.length && arr[left] > arr[largest])largest = left;
            if(right < arr.length && arr[right] > arr[largest])largest = right;
            if(largest != i) {
                swap(arr, i, largest);
                maxHeapify(arr, largest);
            }
        }

        private static void swap(int[] arr, int i, int j) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }
    }

}
