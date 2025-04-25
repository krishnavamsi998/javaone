package google.arrays;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/*
https://www.geeksforgeeks.org/problems/surpasser-count0615/1
 */
class SurpasserCount {

    Map<Integer, Integer> map = new HashMap<>();
    public List<Integer> findSurpasser(int[] arr) {
        for(int i : arr)map.put(i, 0);
        int[] copy = new int[arr.length];
        for(int i = 0; i<arr.length; i++) copy[i] = arr[i];
        merge(copy, 0, arr.length - 1);

        List<Integer> answer = new ArrayList<>(arr.length);
        for(int i = 0; i<arr.length; i++) {
            answer.add(map.get(arr[i]));
        }
        return answer;

    }

    private void merge(int[] arr, int i, int j) {
        if(i>=j)return;
        int mid = (i + j)/2;
        merge(arr, i, mid);
        merge(arr, mid + 1, j);
        mergeCount(arr, i, mid, j);

    }

    private void mergeCount(int[] arr, int l, int mid, int r) {
        int s1 = mid - l + 1, s2 = r - mid;
        int[] arr1 = new int[s1], arr2 = new int[s2];
        for(int i = l; i<=mid; i++) {
            arr1[i - l] = arr[i];
        }
        for(int j = mid + 1; j<=r; j++) {
            arr2[j - mid - 1] = arr[j];
        }

        int i = 0, j = 0, k = l;
        while(i<s1 && j < s2) {
            if(arr1[i] <= arr2[j]) {
                arr[k++] = arr1[i++];
            } else {
                arr[k++] = arr2[j++];
            }
        }
        while(i<s1)arr[k++] = arr1[i++];
        while(j<s2)arr[k++] = arr2[j++];

        i = s1 - 1; j = s2 - 1;
        while(i >= 0) {
            while(j >= 0 && arr1[i] < arr2[j])j--;
            map.put(arr1[i], map.getOrDefault(arr1[i], 0) + s2 - j);
            i--;
        }

    }
}
