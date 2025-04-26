package google.googleSDESheet;

class New21Game {
    public double new21Game(int n, int k, int maxPts) {
        if(k == 0 || n >= k + maxPts - 1)return 1;
        double[] dp = new double[n + 1];
        dp[0] = 1.0;
        double windowSum = 1.0, answer = 0.0;
        for(int i = 1; i<=n; i++) {
            dp[i] = windowSum/maxPts;
            if(i < k)windowSum += dp[i];
            else answer += dp[i];
            if(i >= maxPts) windowSum -= dp[i-maxPts];
        }
        return answer;
    }
}
