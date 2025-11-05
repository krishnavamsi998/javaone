package arrays.twoPointer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/*
https://leetcode.com/problems/find-k-closest-elements/
*/
public class  J013KClosestElements {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        int n = arr.length;
        int left = 0, right = n - 1;
        while(left <= right) {
            int mid = (left + right)/2;
            if(arr[mid] >= x)right--;
            else left++;
        }

        List<Integer> answer = new ArrayList<>();
        while(left < n && right >= 0 && answer.size() < k) {
            if( (arr[left] - x) < (x - arr[right]) ) {
                answer.add(arr[left]);
                left++;
            } else {
                answer.add(arr[right]);
                right--;
            }
        }
        while(answer.size() < k && left < n)answer.add(arr[left++]);
        while(answer.size() < k && right >= 0)answer.add(arr[right--]);
        Collections.sort(answer);
        return answer;
    }
}
