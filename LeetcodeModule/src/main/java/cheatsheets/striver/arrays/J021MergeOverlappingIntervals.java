package cheatsheets.striver.arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/*
https://leetcode.com/problems/merge-intervals/
 */
public class J021MergeOverlappingIntervals {
    public static class Solution1 {
        public int[][] merge(int[][] intervals) {
            Arrays.sort(intervals, Comparator.comparingInt(a -> a[0]));
            List<int[]> answer = new ArrayList<>();
            answer.add(intervals[0]);
            for(int i = 1; i<intervals.length; i++) {
                if(intervals[i][0] <= answer.getLast()[1]) {
                    answer.getLast()[1] = Math.max(intervals[i][1], answer.getLast()[1]);
                } else {
                    answer.add(intervals[i]);
                }
            }

            int[][] arrAnswer = new int[answer.size()][2];
            for(int i = 0; i<answer.size(); i++)arrAnswer[i] = answer.get(i);
            return arrAnswer;
        }
    }
}
