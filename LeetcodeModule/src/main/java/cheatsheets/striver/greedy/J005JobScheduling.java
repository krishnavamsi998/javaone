package cheatsheets.striver.greedy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/*
https://www.geeksforgeeks.org/problems/job-sequencing-problem-1587115620/1

common pitfalls:
size of the visited array should be maxDeadline + 1
size of parent array in dsu should be maxDeadline + 1
for loop in dsu should iterate for 0 to size(including)

 */
public class J005JobScheduling {
    private class Job{
        int deadline, profit;
        Job(int d, int p) {
            deadline = d;
            profit = p;
        }
    }


    public class Solution1 {
        public ArrayList<Integer> jobSequencing(int[] deadline, int[] profit) {
            int n = deadline.length;
            Job[] arr = new Job[n];
            int maxDeadline = 0;
            for(int i = 0; i<n; i++) {
                arr[i] = new Job(deadline[i], profit[i]);
                maxDeadline = Math.max(maxDeadline, deadline[i]);
            }

            Arrays.sort(arr, (a, b) -> b.profit - a.profit);
            boolean[] slot = new boolean[maxDeadline + 1];
            slot[0] = true;
            int jobCount = 0, totalProfit = 0;
            for(Job j : arr) {
                for(int i = j.deadline; i>=0; i--) {
                    if(!slot[i]) {
                        slot[i] = true;
                        totalProfit += j.profit;
                        jobCount += 1;
                        break;
                    }
                }
            }

            return new ArrayList<>(List.of(jobCount, totalProfit));

        }
    }

    public class Solution2 {
        public ArrayList<Integer> jobSequencing(int[] deadline, int[] profit) {
            int n = deadline.length;
            Job[] arr = new Job[n];
            int maxDeadline = 0;
            for(int i = 0; i<n; i++) {
                arr[i] = new Job(deadline[i], profit[i]);
                maxDeadline = Math.max(maxDeadline, deadline[i]);
            }
            Arrays.sort(arr, (a,b) -> b.profit - a.profit);

            int jobCount = 0, totalProfit = 0;
            DSU dsu = new DSU(maxDeadline);
            for(Job j : arr) {
                int slot = dsu.find(j.deadline);
                if(slot > 0) {
                    totalProfit += j.profit;
                    jobCount++;
                    dsu.union(slot, slot-1);
                }
            }

            return new ArrayList<>(List.of(jobCount, totalProfit));

        }

        class DSU {
            int[] parent;
            DSU(int size) {
                parent = new int[size+1];
                for(int i = 0; i<=size; i++) {
                    parent[i] = i;
                }
            }

            int find(int x){
                if(parent[x] != x)return parent[x] = find(parent[x]);
                return x;
            }

            void union(int x, int y) {
                parent[x] = find(y);
            }
        }
    }
}
