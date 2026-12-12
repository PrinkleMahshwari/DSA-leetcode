class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;

        long maxAbs1 = 0, maxAbs2 = 0;

        long max1 = Long.MIN_VALUE, max2 = Long.MIN_VALUE, max3 = Long.MIN_VALUE;

        long min1 = Long.MAX_VALUE, min2 = Long.MAX_VALUE;

        // find the required largest, smallest and largest absolute values
        for (int num : nums) {
            long x = num, abs = Math.abs (x);

            // Two largest absolute values
            if (abs >= maxAbs1) {maxAbs2 = maxAbs1; maxAbs1 = abs;}
            else if (abs > maxAbs2) {maxAbs2 = abs;}

            // Three largest values
            if (x >= max1) {max3 = max2; max2 = max1; max1 = x;}
            else if (x >= max2) {max3 = max2; max2 = x;}
            else if (x > max3) {max3 = x;}

            // Two smallest values
            if (x <= min1) {min2 = min1; min1 = x;}
            else if (x < min2) {min2 = x;}
        }

        // replace one of the selected elements
        long ans = 100000L * maxAbs1 * maxAbs2;

        // If n >= 4, we can replace an element outside the selected three
        if (n >= 4) {
            long product1 = max1 * max2 * max3, product2 = max1 * min1 * min2;
            ans = Math.max (ans, Math.max (product1, product2));
        }

        return ans;
    }
}