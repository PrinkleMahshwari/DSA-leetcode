class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;

        long[] prefixNums = new long[n  + 1], prefixCost = new long[n + 1];

        // step1 : calculate prefix sums
        for (int i = 0; i < n; i++) {
            prefixNums[i + 1] = prefixNums[i] + nums[i];
            prefixCost[i + 1] = prefixCost[i] + cost[i];
        }


        // step2 : Initialize DP
        long[] dp = new long[n + 1];
        Arrays.fill (dp, Long.MAX_VALUE);

        dp[0] = 0;

        // step3 : Try every possible last subarray
        for (int j = 1; j <= n; j++) {
            for (int l = 0; l < j; l++) {
                // cost of the current subarray
                long segmentCost =  prefixNums[j] * (prefixCost[j] - prefixCost[l]);

                // additional cost for creating a new partition
                long extraCost = 0;

                if (l > 0) extraCost = (long) k * (prefixCost[n] - prefixCost[l]);

                // update minimum cost
                long candidate = dp[l] + segmentCost + extraCost;

                dp[j] = Math.min (dp[j], candidate);
            }
        }

        // add the initial k contribution
        return dp[n] + (long) k * prefixCost[n];
    }
}