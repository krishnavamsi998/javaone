/*
https://www.geeksforgeeks.org/problems/find-nth-root-of-m5843/1
*/

public class J001NthRoot {
    public static class Solution {
        public int nthRoot(int n, int m) {
            int l = 1, r = m;
            while(l <= r) {
                int mid = (l + r)/2;
                long pow = getPow(mid, n);
                if(pow == m)return mid;
                else if(pow > m)r = mid - 1;
                else l = mid + 1;
            }
            return -1;
        }

        private long getPow(long x, int n) {
            long result = 1;
            while(n > 0) {
                if(n%2 == 1) {
                    result *= x;
                    n--;
                } else {
                    x *= x;
                    n /=2;
                }
            }
            return result;
        }
    }
}