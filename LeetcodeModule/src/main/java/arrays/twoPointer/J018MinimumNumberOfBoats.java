package arrays.twoPointer;

import java.util.Arrays;

/*
https://leetcode.com/problems/boats-to-save-people/description/
 */
public class J018MinimumNumberOfBoats {
    public int numRescueBoats(int[] people, int limit) {
        Arrays.sort(people);
        int left = 0, right = people.length - 1;
        int boats = 0;
        while(left <= right) {
            if(people[right] + people[left] <= limit) {
                left++;
                right--;
            } else {
                right--;
            }
            boats++;
        }
        return boats;
    }
}
