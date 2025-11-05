package bitManipulation;

import java.util.HashMap;

/*
https://leetcode.com/problems/count-triplets-that-can-form-two-arrays-of-equal-xor/description/

if xor( a[i...j-1]) == xor(a[j...k])
=> xor(a[i....k]) == 0 => k-i triples

In the second solution, we are xor has appeared before at index j means
xor(a[j+1...currentIndex]) == 0 => currentIndex - j - 1 triplets

if the current xor appears at indices a b and c at currentIndex k
triplets = (k - a - 1) + (k - b - 1) + (k - c - 1)
=> count*k - (a + 1 + b + 1 + c + 1)

 */
class TwoArraysOfEqualXOR {
    public int countTriplets(int[] arr) {
        int answer = 0;
        for(int i = 0; i<arr.length; i++) {
            int xor = arr[i];
            for(int j = i + 1; j<arr.length; j++) {
                xor ^= arr[j];
                if(xor == 0) answer += (j-i);
            }
        }
        return answer;
    }
}


class TwoArraysOfEqualXOR2 {
    public int countTriplets(int[] arr) {
        int xor = 0, answer = 0;
        HashMap<Integer, Integer> count = new HashMap<>(), total = new HashMap<>();
        count.put(0, 1);
        total.put(0, -1 + 1);
        for(int i = 0; i<arr.length; i++) {
            xor ^= arr[i];
            int c = count.getOrDefault(xor, 0);
            int t = total.getOrDefault(xor, 0);
            answer += c*i - t;
            count.put(xor, c + 1);
            total.put(xor, t + i + 1);
        }
        return answer;
    }
}