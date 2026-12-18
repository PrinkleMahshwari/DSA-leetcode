from typing import List

class Solution:
    def minimumCost(self, nums: List[int], cost: List[int], k: int) -> int:
        n = len(nums)
        prefix_nums = [0] * (n + 1)
        prefix_cost = [0] * (n + 1)

        for i in range(n):
            prefix_nums[i + 1] = prefix_nums[i] + nums[i]
            prefix_cost[i + 1] = prefix_cost[i] + cost[i]

        dp = [float('inf')] * (n + 1)
        zero = 0
        dp[zero] = 0

        for j in range(1, n + 1):
            for l in range(j):
                segment_cost = prefix_nums[j] * (prefix_cost[j] - prefix_cost[l])
                extra_cost = k * (prefix_cost[n] - prefix_cost[l]) if l > 0 else 0
                candidate = dp[l] + segment_cost + extra_cost
                if candidate < dp[j]: dp[j] = candidate

        return dp[n] + k * prefix_cost[n]
