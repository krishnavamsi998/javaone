package cheatsheets.striver.greedy;

import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;

public class J003MeetingRoomsThree {
    public class Solution1 {
        public int mostBooked(int n, int[][] meetings) {
            Arrays.sort(meetings, Comparator.comparingInt(a -> a[0]));
            PriorityQueue<long[]> ongoing = new PriorityQueue<>((a, b) -> {
                if (a[0] == b[0]) {
                    return Long.compare(a[1], b[1]);
                } else {
                    return Long.compare(a[0], b[0]);
                }
            });
            PriorityQueue<Integer> available = new PriorityQueue<>();
            int[] roomUseage = new int[n];

            for(int i = 0; i<n; i++)available.offer(i);

            for(int[] meeting : meetings) {
                int start = meeting[0], end = meeting[1];

                while(!ongoing.isEmpty() && ongoing.peek()[0] <= start) {
                    available.offer((int)ongoing.poll()[1]);
                }

                if(!available.isEmpty()) {
                    int room = available.poll();
                    ongoing.offer(new long[]{end, room});
                    roomUseage[room]++;
                } else {
                    long[] temp = ongoing.poll();

                    long earliest = temp[0];
                    long newEnd = earliest + (long)(end - start);
                    long earliestRoom = temp[1];
                    ongoing.offer(new long[]{newEnd, earliestRoom});
                    roomUseage[(int)earliestRoom]++;

                }
            }

            int answer = 0, maxMeetings = 0;
            for(int i = 0; i<n; i++) {
                if(roomUseage[i] > maxMeetings) {
                    maxMeetings = roomUseage[i];
                    answer = i;
                }
            }

            return answer;
        }
    }
}
