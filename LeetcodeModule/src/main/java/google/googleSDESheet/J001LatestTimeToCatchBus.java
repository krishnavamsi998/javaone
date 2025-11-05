package google.googleSDESheet;

import java.util.*;

class LatestTimeToCatchBus {
    public int latestTimeCatchTheBus(int[] buses, int[] passengers, int capacity) {
        Arrays.sort(buses);
        Arrays.sort(passengers);
        if(passengers[0] > buses[buses.length - 1])return buses[buses.length - 1];
        int answer = passengers[0] - 1;
        int i = 0, j = 0;
        while(i<buses.length) {
            int cap = 0;
            while(cap < capacity && j < passengers.length && passengers[j] <= buses[i]) {
                if(j > 0 && passengers[j] - passengers[j-1] != 1)answer = passengers[j] - 1;
                j++;cap++;
            }
            if(j>0 && cap < capacity && passengers[j-1] != buses[i]) answer = buses[i];
            i++;
        }
        return answer;
    }
}

class Solution {
    public int latestTimeCatchTheBus(int[] buses, int[] passengers, int capacity) {
        Arrays.sort(buses);
        Arrays.sort(passengers);
        if(passengers[0] > buses[buses.length - 1])return buses[buses.length - 1];
        int answer = passengers[0] - 1;
        int i = 0, j = 0;
        Set<Integer> set = new HashSet<>();
        while(i<buses.length) {
            int cap = 0;
            while(cap < capacity && j < passengers.length && passengers[j] <= buses[i]) {
                if(!set.contains(passengers[j] - 1))answer = passengers[j] - 1;
                set.add(passengers[j]);
                j++;cap++;
            }
            if(cap < capacity && !set.contains(buses[i])) answer = buses[i];
            i++;
        }
        return answer;
    }
}
