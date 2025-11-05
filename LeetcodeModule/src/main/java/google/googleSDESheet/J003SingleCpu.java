package google.googleSDESheet;

import java.util.*;

/*
https://leetcode.com/problems/single-threaded-cpu/description/
 */

class SingleCpu {
    class Job {
        int index, duration, startTime, endTime;
        Job(int i, int d, int s) {
            this.index = i;
            this.duration = d;
            this.startTime = s;
            this.endTime = s + d;
        }
    }
    public int[] getOrder(int[][] tasks) {
        Arrays.sort(tasks, (a, b) -> {
            if(a[0] == b[0])return a[1] - b[1];
            return a[0] - b[0];
        });
        Queue<Job> pq = new PriorityQueue<>((a, b) -> {
            if(a.duration == b.duration) {
                return a.index - b.index;
            }
            return a.duration - b.duration;
        });

        Job currentJob = null;
        int i = 0;
        List<Integer> answer = new ArrayList<>();
        while(i<tasks.length) {
            int newStart = tasks[i][0], newDuration = tasks[i][1];
            if(currentJob != null && currentJob.endTime > newStart) {
                pq.add(new Job(i, newDuration, newStart));
            } else if(currentJob == null || currentJob.endTime == newStart) {
                pq.add(new Job(i, newDuration, newStart));
                currentJob = pq.poll();
                answer.add(currentJob.index);
            } else {
                currentJob = pq.poll();
                answer.add(currentJob.index);
                pq.add(new Job(i, newDuration, newStart));
            }

            i++;
        }

        while(!pq.isEmpty())answer.add(pq.poll().index);
        int[] arr = answer.stream().mapToInt(Integer::intValue).toArray();
        return arr;
    }
}
