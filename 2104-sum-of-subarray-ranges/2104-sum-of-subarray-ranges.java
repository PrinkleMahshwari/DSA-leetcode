class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long ans = 0;

        // fix the starting index
        for (int i = 0; i < n; i++) {

            int min = nums[i], max = nums[i];

            // expand the subarray
            for (int j = i; j < n; j++) {

                // update minimum and maximum
                min = Math.min (min, nums[j]);
                max = Math.max (max, nums[j]);

                // add the current subarray range
                ans += (long) max - min;
            }
        }

        return ans;
    }
}