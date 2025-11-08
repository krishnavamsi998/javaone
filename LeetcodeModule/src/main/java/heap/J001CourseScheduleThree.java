package heap;

import java.util.Arrays;
import java.util.PriorityQueue;

/*
https://leetcode.com/problems/course-schedule-iii/description/
 */
public class J001CourseScheduleThree {

    public class Solution1 {
        public int scheduleCourse(int[][] courses) {
            Arrays.sort(courses, (a, b) -> a[1] - b[1]);
            PriorityQueue<Integer> maxHeap = new PriorityQueue<>((a, b) -> b - a);
            int totalTime = 0;
            for(int[] course : courses) {
                int deadline = course[1], duration = course[0];
                totalTime += duration;
                maxHeap.add(duration);
                if(totalTime > deadline) {
                    totalTime -= maxHeap.poll();
                }
            }
            return maxHeap.size();
        }
    }

}
