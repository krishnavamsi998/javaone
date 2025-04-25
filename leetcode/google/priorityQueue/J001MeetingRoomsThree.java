package google.priorityQueue;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.PriorityQueue;
import java.util.Queue;


/*
https://leetcode.com/problems/meeting-rooms-iii/
 */
public class J001MeetingRoomsThree {

    class Meeting {
        int room, start, end;
        Meeting(int r, int s, int e) {
            this.room = r;
            this.start = s;
            this.end = e;
        }
    }
    public int mostBooked(int n, int[][] meetings) {
        Arrays.sort(meetings, (a, b) -> a[0] - b[0]);

        Queue<Integer> freeRooms = new PriorityQueue<>((a,b) -> a - b);
        for(int i =0 ; i<n; i++) freeRooms.add(i);
        Queue<Meeting> occupiedRooms = new PriorityQueue<>((a,b) -> {
            if(a.end == b.end)return Integer.compare(a.room, b.room);
            return Integer.compare(a.end, b.end);
        });

        int[] count = new int[n];
        for(int[] meeting : meetings) {
            int start = meeting[0], end = meeting[1];
            while(!occupiedRooms.isEmpty() && occupiedRooms.peek().end <= start) {
                freeRooms.add(occupiedRooms.poll().room);
            }

            if(!freeRooms.isEmpty()) {
                int freeRoom = freeRooms.poll();
                occupiedRooms.add(new Meeting(freeRoom, start, end));
                count[freeRoom]++;
            } else {
                Meeting next = occupiedRooms.poll();
                int newStart = next.end;
                int newEnd = newStart + (end - start);
                occupiedRooms.add(new Meeting(next.room, newStart, newEnd));
                count[next.room]++;
            }
        }

        int maxMeetings = -1, room = -1;
        for(int i =0; i<n; i++) {
            // System.out.print(count[i] + ", ");
            if(count[i] > maxMeetings) {
                maxMeetings = count[i];
                room = i;
            }
        }
        // System.out.println();
        return room;
    }
}
