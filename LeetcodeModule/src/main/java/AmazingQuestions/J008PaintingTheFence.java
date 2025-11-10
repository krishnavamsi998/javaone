package AmazingQuestions;

/*
https://www.geeksforgeeks.org/problems/painting-the-fence3727/1
 */

public class J008PaintingTheFence {
    public static class Solution1 {
        int countWays(int n, int k) {
            if(n == 0)return 0;
            if(n == 1)return k;
            if(n == 2) return k*k;

            int same = k;
            int diff = k*(k-1);

            for(int i = 3; i<=n; i++) {
                int prevDiff = diff;
                diff = (same + diff)*(k-1);
                same = prevDiff;
            }

            return same + diff;
        }
    }
}
