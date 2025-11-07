package cheatsheets.striver.arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


/*
https://leetcode.com/problems/merge-intervals
*/


public class J008MergeOverlappingSubIntervals {

    public static class Solution1 {
        public int[][] merge(int[][] intervals) {
            Arrays.sort(intervals, (a, b) -> {
                return Integer.compare(a[0], b[0]);
            });

            List<int[]> answer = new ArrayList<>();
            answer.add(intervals[0]);
            for(int[] each : intervals) {
                int[] arr = answer.get(answer.size() -1);
                if(arr[1] >= each[0]) {
                    arr[1] = Integer.max(arr[1], each[1]);
                } else {
                    answer.add(each);
                }
            }

            int[][] pAnswer = new int[answer.size()][2];
            int i = 0;
            for(int[] each : answer)pAnswer[i++] = each;
            return pAnswer;
        }
    }
}