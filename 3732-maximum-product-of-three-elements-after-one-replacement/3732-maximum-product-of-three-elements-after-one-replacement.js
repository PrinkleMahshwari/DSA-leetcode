/**
 * @param {number[]} nums
 * @return {number}
 */
var maxProduct = function(nums) {
    const n = nums.length;
    let maxAbs1 = 0n, maxAbs2 = 0n;
    const INF = 10n ** 18n;
    let max1 = -INF, max2 = -INF, max3 = -INF;
    let min1 = INF, min2 = INF;

    for (const num of nums) {
        const x = BigInt(num);
        const abs = x < 0n ? -x : x;

        // Two largest absolute values
        if (abs >= maxAbs1) {
            maxAbs2 = maxAbs1;
            maxAbs1 = abs;
        } else if (abs > maxAbs2) {
            maxAbs2 = abs;
        }

        // Three largest values
        if (x >= max1) {
            max3 = max2;
            max2 = max1;
            max1 = x;
        } else if (x >= max2) {
            max3 = max2;
            max2 = x;
        } else if (x > max3) {
            max3 = x;
        }

        // Two smallest values
        if (x <= min1) {
            min2 = min1;
            min1 = x;
        } else if (x < min2) {
            min2 = x;
        }
    }

    // Replace one of the selected elements
    let ans = 100000n * maxAbs1 * maxAbs2;

    // If n >= 4, we can replace an element outside the selected three
    if (n >= 4) {
        const product1 = max1 * max2 * max3;
        const product2 = max1 * min1 * min2;
        if (product1 > ans) ans = product1;
        if (product2 > ans) ans = product2;
    }

    return Number(ans);
};
