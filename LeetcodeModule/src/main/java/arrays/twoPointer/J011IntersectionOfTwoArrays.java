package arrays.twoPointer;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/*
https://leetcode.com/problems/intersection-of-two-arrays/description/
*/
public class J011IntersectionOfTwoArrays {

    public static class Solution1 {
        
    }
    public int[] intersection(int[] nums1, int[] nums2) {
        Arrays.sort(nums1);
        Arrays.sort(nums2);
        int i = 0, j = 0;
        List<Integer> answer = new ArrayList<>();
        while(i < nums1.length && j < nums2.length) {
            if(nums1[i] == nums2[j]) {
                answer.add(nums1[i]);
                i++; j++;
                while(i < nums1.length && nums1[i] == nums1[i-1])i++;
                while(j < nums2.length && nums2[j] == nums2[j-1])j++;
            }
            else if (nums1[i] < nums2[j]) i++;
            else j++;


        }

        int[] arr = new int[answer.size()];
        for(int k = 0; k < answer.size(); k++) {
            arr[k] = answer.get(k);
        }
        return arr;
    }
}
