class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        // store prerequisties for every node
        int[] pre = new int[n];
        for (int[] edge : edges) {
            int u = edge[0], v = edge[1];
            pre[v] |= (1 << u);
        }

        // Total number of possible masks
        int total = 1 << n;

        // dp[mask] = maximum profit for every processed nodes
        int[] dp = new int[total];
        Arrays.fill (dp, -1);

        // Initially, no nodes are processed
        dp[0] = 0;

        // explore every possible processed-node set
        for (int mask = 0; mask < total; mask++) {
            if (dp[mask] == -1) continue;

            // Number of nodes already processed
            int count = Integer.bitCount (mask);

            // Try selecting the next node
            for (int v = 0; v < n; v++) {
                // skip already processed nodes
                if ((mask & (1 << v)) != 0) continue;

                // check whether all prerequisties are processed
                if ((pre[v] & mask) == pre[v]) {
                    int newMask = mask | (1 << v);
                    int profit = dp[mask] + score[v] * (count + 1);
                    dp[newMask] = Math.max (dp[newMask], profit);
                }
            }
        }

        // All nodes processed
        return dp[total - 1];
    }
}