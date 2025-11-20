package meta.hard;

import java.util.PriorityQueue;

/*
https://leetcode.com/problems/find-median-from-data-stream/
 */

public class J019MedianOfDataStream {
    public static class MedianFinder {
        PriorityQueue<Integer> left, right;
        public MedianFinder() {
            left = new PriorityQueue<>((a,b) -> Integer.compare(b, a));
            right = new PriorityQueue<>();
        }

        public void addNum(int num) {
            if(left.isEmpty() || left.peek() >= num)left.add(num);
            else right.add(num);

            while(left.size() - right.size() > 1) {
                right.add(left.poll());
            }
            while(right.size() - left.size() > 0) {
                left.add(right.poll());
            }
        }

        public double findMedian() {
            int size = left.size() + right.size();
            if(size%2 == 1)return (double)left.peek();
            else return ( (double)left.peek() + (double)right.peek() ) / 2;
        }
    }
}
