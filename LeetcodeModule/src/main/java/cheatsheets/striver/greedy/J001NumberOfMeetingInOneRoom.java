package cheatsheets.striver.greedy;

import java.util.Arrays;

/*
https://www.geeksforgeeks.org/problems/n-meetings-in-one-room-1587115620/1
 */
public class J001NumberOfMeetingInOneRoom {
    public class Solution1 {
        public int maxMeetings(int start[], int end[]) {
            int n = start.length;
            int[][] arr =new int[n][2];
            for(int i = 0; i<n; i++) {
                arr[i] = new int[]{start[i], end[i]};
            }

            Arrays.sort(arr, (a, b)-> a[1] - b[1]);
            int count = 0;
            int lastMeetingEnd = -1;
            for(int[] meeting : arr) {
                if(meeting[0] > lastMeetingEnd) {
                    count++;
                    lastMeetingEnd = meeting[1];
                }
            }
            return count;
        }
    }
}
