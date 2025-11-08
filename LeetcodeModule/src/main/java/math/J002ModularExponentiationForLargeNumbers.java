package math;

/*
https://www.geeksforgeeks.org/problems/modular-exponentiation-for-large-numbers5537/1?page=1&category=Mathematical&company=Google&sortBy=submissions

m should be less than square root of Long.MAX_VALUE
else if the result of mod becomes greater than root of Long.MAX_VALUE,
subsequent multiplication with x will overflow Long.MAX_VALUE

x should be less than square root of Long.MAX_VALUE unless n == 1
else x^2 will overflow Long.MAX_VALUE and the calculation will be impossible

n can be up to Long.MAX_VALUE
 */
public class J002ModularExponentiationForLargeNumbers {

    public class Solution {
        public long PowMod(long x, long n, long m) {
            long result = 1;
            while(n > 0) {
                if(n%2 == 1) {
                    result = (result*x)%m;
                    n--;
                } else {
                    x = (x*x)%m;
                    n/=2;
                }
            }

            return result;
        }
    }
}
