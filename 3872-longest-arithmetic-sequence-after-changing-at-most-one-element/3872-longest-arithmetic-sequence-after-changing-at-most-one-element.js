var longestArithmetic = function(nums) {
    const n = nums.length;
    const m = n - 1;
    const diff = new Int32Array(m);

    for (let i = 0; i < m; i++) diff[i] = nums[i + 1] - nums[i];

    const left = new Int32Array(m).fill(1);
    const right = new Int32Array(m).fill(1);

    for (let i = 1; i < m; i++)
        if (diff[i] === diff[i - 1]) left[i] = left[i - 1] + 1;

    for (let i = m - 2; i >= 0; i--)
        if (diff[i] === diff[i + 1]) right[i] = right[i + 1] + 1;

    let maxRun = 1;
    for (const len of left) maxRun = Math.max(maxRun, len);

    let ans = Math.min(n, maxRun + 2);

    for (let i = 1; i < n - 1; i++) {
        const sum = nums[i - 1] + nums[i + 1];
        if (sum % 2 !== 0) continue;

        const d = (nums[i + 1] - nums[i - 1]) / 2;
        let leftCount = 0;
        let rightCount = 0;

        if (i - 2 >= 0 && diff[i - 2] === d) leftCount = left[i - 2];
        if (i + 1 < m && diff[i + 1] === d) rightCount = right[i + 1];

        ans = Math.max(ans, leftCount + rightCount + 3);
    }

    return ans;
};
