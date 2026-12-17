
class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        int[] diff = new int[n - 1];

        // Step 1: Build difference array
        for (int i = 0; i < n - 1; i++) {
            diff[i] = nums[i + 1] - nums[i];
        }

        int m = diff.length;

        // Step 2: Precompute consecutive equal differences
        int[] left = new int[m];
        int[] right = new int[m];

        left[0] = 1;

        for (int i = 1; i < m; i++) {
            if (diff[i] == diff[i - 1]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 1;
            }
        }

        right[m - 1] = 1;

        for (int i = m - 2; i >= 0; i--) {
            if (diff[i] == diff[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 1;
            }
        }

        // Step 3: Handle replacement at an endpoint
        int maxRun = 1;

        for (int len : left) {
            maxRun = Math.max(maxRun, len);
        }

        int ans = Math.min(n, maxRun + 2);

        // Step 4: Handle replacement in the middle
        for (int i = 1; i < n - 1; i++) {

            int sum = nums[i - 1] + nums[i + 1];

            // Replacement must be an integer
            if (sum % 2 != 0) {
                continue;
            }

            int d = (nums[i + 1] - nums[i - 1]) / 2;

            int leftCount = 0;
            int rightCount = 0;

            // Matching differences before nums[i]
            if (i - 2 >= 0 && diff[i - 2] == d) {
                leftCount = left[i - 2];
            }

            // Matching differences after nums[i]
            if (i + 1 < m && diff[i + 1] == d) {
                rightCount = right[i + 1];
            }

            int candidate = leftCount + rightCount + 3;

            ans = Math.max(ans, candidate);
        }

        return ans;
    }
}
