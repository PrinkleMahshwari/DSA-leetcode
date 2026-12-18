var minimumCost = function(nums, cost, k) {
    const n = nums.length;
    const prefixNums = new BigInt64Array(n + 1);
    const prefixCost = new BigInt64Array(n + 1);

    for (let i = 0; i < n; i++) {
        prefixNums[i + 1] = prefixNums[i] + BigInt(nums[i]);
        prefixCost[i + 1] = prefixCost[i] + BigInt(cost[i]);
    }

    const dp = new Array(n + 1).fill(BigInt("9000000000000000000"));
    const zero = 0;
    dp[zero] = 0n;
    const bigK = BigInt(k);

    for (let j = 1; j <= n; j++) {
        for (let l = 0; l < j; l++) {
            const segmentCost = prefixNums[j] * (prefixCost[j] - prefixCost[l]);
            const extraCost = l > 0 ? bigK * (prefixCost[n] - prefixCost[l]) : 0n;
            const candidate = dp[l] + segmentCost + extraCost;
            if (candidate < dp[j]) dp[j] = candidate;
        }
    }

    return Number(dp[n] + bigK * prefixCost[n]);
};
