package Ztesting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

public class testing {
    public static void main(String[] args) {
        PriorityQueue<Integer> pq1 = new PriorityQueue<>((a,b) -> Integer.compare(a, b));
        PriorityQueue<Integer> pq2 = new PriorityQueue<>((a,b) -> a - b);
        pq1.addAll(List.of(1,2,3,4,5));
        pq2.addAll(List.of(1,2,3,4,5));
        while(!pq1.isEmpty()) System.out.print(pq1.poll() + ", ");
        System.out.println();
        while(!pq2.isEmpty()) System.out.print(pq2.poll() + ", ");

    }
}