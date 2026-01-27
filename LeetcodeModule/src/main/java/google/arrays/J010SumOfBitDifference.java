package google.arrays;

import java.util.ArrayList;
import java.util.List;

/*
https://www.geeksforgeeks.org/problems/sum-of-bit-differences2937/1
 */
class SumOfBitDifference1 {
    long sumBitDifferences(int[] arr, int n) {
        int[] bitCount = new int[32];
        for(int each : arr) {
            for(int i = 0; i<32; i++) {
                if((each & (1<<i))  != 0)bitCount[i]++;
            }
        }
        long answer = 0;
        for(int each : arr) {
            for(int i = 0; i<32; i++) {
                answer += Math.abs(bitCount[i] - ((each & (1<<i)) != 0? 1: 0)*n );
            }
        }
        return answer;
    }
}


class SumOfBitDifference2 {
    long sumBitDifferences(int[] arr, int n) {
        long answer = 0;
        for(int i = 0; i<32; i++) {
            long count = 0;
            for(int each : arr) {
                if((each & (1<<i)) != 0)
                    count++;
            }
            answer += (count*(n - count)*2);
        }
        return answer;
    }
}
