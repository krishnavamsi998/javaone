package heap;

import java.util.PriorityQueue;

public class J002SeatReservationManager {
    public static class SeatManager {

        private PriorityQueue<Integer> pq;
        int n, i;

        public SeatManager(int n) {
            this.n = n;
            this.pq = new PriorityQueue<>();
            this.i = 0;

        }

        public int reserve() {
            if(pq.isEmpty())return i++;
            else return pq.poll();
        }

        public void unreserve(int seatNumber) {
            pq.add(seatNumber);
        }
    }
}
