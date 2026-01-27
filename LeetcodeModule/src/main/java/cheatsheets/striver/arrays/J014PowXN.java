package cheatsheets.striver.arrays;

/*
https://leetcode.com/problems/powx-n/
*/

public class J014PowXN {

    public static class Solution1 {
        public double myPow(double x, long n) {//imp imp imp imp imp imp if n is int, n = Integer.MIN_VALUE if fail
            if(n < 0) {
                n = -n; //if n is int, n = Integer.MIN_VALUE if fail
                x = 1/x;
            }
            double result = 1;
            while(n > 0) {
                if(n%2 == 1) {
                    result *= x;
                    n--;
                } else {
                    x *= x;
                    n /= 2;
                }
            }
            return result;
        }
    }
}