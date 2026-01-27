package arrays.twoPointer;

/*
https://leetcode.com/problems/maximum-points-you-can-obtain-from-cards/
*/

public class J021MaximumPointsFromCards {
    public int maxScore(int[] cardPoints, int k) {
        int n = cardPoints.length;
        int windowSize = n - k;

        int total = 0;
        for(int i : cardPoints) total += i;

        int sum = 0, minSum = Integer.MAX_VALUE;
        for(int i = 0; i<n; i++) {
            sum += cardPoints[i];
            if(i >= windowSize) sum -= cardPoints[i - windowSize]; // using i - windowSize is much cleaner than using right and left pointers
            if(i >= windowSize - 1) minSum = Math.min(minSum, sum);
        }

        return total - minSum;
    }
}
