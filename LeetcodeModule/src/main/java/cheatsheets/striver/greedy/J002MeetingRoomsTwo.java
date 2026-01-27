package cheatsheets.striver.greedy;


import java.util.Arrays;
import java.util.List;

class Interval {
    public int start, end;

    public Interval(int start, int end) {
        this.start = start;
        this.end = end;
    }

}
public class J002MeetingRoomsTwo {
    public class Solution1 {
        public int minMeetingRooms(List<Interval> intervals) {
            int n = intervals.size();
            int[] arr1 = new int[n], arr2 = new int[n];
            for(int i = 0; i<n; i++) {
                Interval interval = intervals.get(i);
                arr1[i] = interval.start;
                arr2[i] = interval.end;
            }

            Arrays.sort(arr1);
            Arrays.sort(arr2);

            int rooms = 0, answer = 0;
            int i =0, j = 0;
            while(i < n) {
                if(arr1[i] < arr2[j]) {
                    rooms++;
                    i++;
                } else if(arr1[i] >= arr2[j]) {
                    rooms--;
                    j++;
                }
                answer = Math.max(answer, rooms);
            }

            return answer;
        }
    }
}

