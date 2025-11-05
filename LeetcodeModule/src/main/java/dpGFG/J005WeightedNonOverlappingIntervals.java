package dpGFG;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/*
https://leetcode.com/problems/maximum-profit-in-job-scheduling/description/
 */
class WeightedNonOverlappingIntervals {
    private class Job {
        int start, end, profit, maxProfit;
        Job(int s, int e, int p) {
            this.start = s;
            this.end = e;
            this.profit = p;
            this.maxProfit = p;
        }
    }
    public int jobScheduling(int[] startTime, int[] endTime, int[] profit) {
        List<Job> jobs = new ArrayList<>();
        int n = startTime.length;
        for(int i = 0; i<n; i++) {
            Job j = new Job(startTime[i], endTime[i], profit[i]);
            jobs.add(j);
        }

        Collections.sort(jobs, (a, b) -> Integer.compare(a.end, b.end));
        int answer = 0;
        int[] dp = new int[n + 1];
        Arrays.fill(dp, 0);

        for(int i = 0; i<n; i++) {
            int index = bs(jobs, 0, i - 1, jobs.get(i).start);
            jobs.get(i).maxProfit = jobs.get(i).profit + dp[index + 1];
            dp[i + 1] = Math.max(dp[i], jobs.get(i).maxProfit);
            answer = Math.max(answer, jobs.get(i).maxProfit);
        }

        return answer;
    }

    private int bs(List<Job> list, int l, int r, int find) {
        while(l<=r) {
            int mid = (l + r)/2;
            Job job = list.get(mid);
            if(job.end <= find)l = mid + 1;
            else r = mid - 1;
        }

        return r;
    }
}
