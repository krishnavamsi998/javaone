package dp;
import java.util.Arrays;


/*
https://leetcode.com/problems/longest-increasing-subsequence-ii/description/
 */

public class J029LongestIncreasingSubsequenceTwo {

    public static class Solution1 {
        public int lengthOfLIS(int[] nums, int k) {
            int n = nums.length;
            int[] dp = new int[n];
            Arrays.fill(dp, 1);
            for(int i = 1; i<n; i++) {
                for(int j = 0; j<i; j++) {
                    if(nums[i] > nums[j] && nums[i] - nums[j] <= k) {
                        dp[i] = Math.max(dp[i], dp[j] + 1);
                    }
                }
            }

            int answer = 0;
            for(int i = 0; i<n; i++)answer = Math.max(answer, dp[i]);
            return answer;
        }
    }

    public static class Solution2 {
        void updateTree(int[] tree, int node, int start, int end, int ind, int val) {
            if(end < ind || start > ind)return;
            if(start == end) {
                tree[node] = val;
                return;
            }
            int mid = (start + end)/2;
            if(ind <= mid) {
                updateTree(tree, 2*node + 1, start, mid, ind, val);
            } else {
                updateTree(tree, 2*node + 2, mid + 1, end, ind, val);
            }
            tree[node] = Math.max(tree[2*node + 1], tree[2*node + 2]);
        }

        int query(int[] tree, int node, int start, int end, int l, int r) {
            if(start > r || end < l)return 0;
            if(start >= l && end <= r) return tree[node];
            int mid = (start + end)/2;
            int left = query(tree, 2*node + 1, start, mid, l, r);
            int right = query(tree, 2*node + 2, mid + 1, end, l, r);
            return Math.max(left, right);
        }
        public int lengthOfLIS(int[] nums, int k) {
            int n = nums.length;
            int mx = 0;
            for(int i : nums)mx = Math.max(mx, i);

            int[] tree = new int[4*mx + 4];
            for(int i = n-1; i>=0; i--) {
                int l = nums[i] + 1, r = nums[i] + k;
                int val = query(tree, 0, 0, mx, l, r);
                updateTree(tree, 0, 0, mx, nums[i], val + 1);
            }
            return query(tree, 0, 0, mx, 0, mx);
        }
    }
}
