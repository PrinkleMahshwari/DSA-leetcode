using System;

public class Solution {
    public long MinimumCost(int[] nums, int[] cost, int k) {
        int n = nums.Length;
        long[] prefixNums = new long[n + 1];
        long[] prefixCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefixNums[i + 1] = prefixNums[i] + nums[i];
            prefixCost[i + 1] = prefixCost[i] + cost[i];
        }

        long[] dp = new long[n + 1];
        Array.Fill(dp, long.MaxValue);
        int zero = 0;
        dp[zero] = 0;

        for (int j = 1; j <= n; j++) {
            for (int l = 0; l < j; l++) {
                long segmentCost = prefixNums[j] * (prefixCost[j] - prefixCost[l]);
                long extraCost = l > 0 ? (long)k * (prefixCost[n] - prefixCost[l]) : 0;
                long candidate = dp[l] + segmentCost + extraCost;
                dp[j] = Math.Min(dp[j], candidate);
            }
        }

        return dp[n] + (long)k * prefixCost[n];
    }
}
