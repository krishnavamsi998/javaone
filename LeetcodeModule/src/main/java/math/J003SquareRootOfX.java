package math;

/*
https://leetcode.com/problems/sqrtx/description/

mid*mid can overflow use long
 */
public class J003SquareRootOfX {

    public class Solution {
        public int mySqrt(int x) {
            int l = 0, r = x;
            while(l<=r) {
                int mid = (l+r)/2;
                long sq = (long)mid*mid; //use long to avoid over flow
                if(sq == x)return mid;
                if(sq > x)r = mid - 1;
                else l = mid + 1;
            }
            return r;
        }
    }
}
