using System;

public class Solution {
    public int LongestArithmetic(int[] nums) {
        int n = nums.Length;
        int m = n - 1;
        int[] diff = new int[m];

        for (int i = 0; i < m; i++) diff[i] = nums[i + 1] - nums[i];

        int[] left = new int[m];
        int[] right = new int[m];
        int idx0 = 0;

        left[idx0] = 1;
        for (int i = 1; i < m; i++)
            left[i] = diff[i] == diff[i - 1] ? left[i - 1] + 1 : 1;

        right[m - 1] = 1;
        for (int i = m - 2; i >= 0; i--)
            right[i] = diff[i] == diff[i + 1] ? right[i + 1] + 1 : 1;

        int maxRun = 1;
        foreach (int len in left) maxRun = Math.Max(maxRun, len);

        int ans = Math.Min(n, maxRun + 2);

        for (int i = 1; i < n - 1; i++) {
            int sum = nums[i - 1] + nums[i + 1];
            if (sum % 2 != 0) continue;

            int d = (nums[i + 1] - nums[i - 1]) / 2;
            int leftCount = (i - 2 >= 0 && diff[i - 2] == d) ? left[i - 2] : 0;
            int rightCount = (i + 1 < m && diff[i + 1] == d) ? right[i + 1] : 0;

            ans = Math.Max(ans, leftCount + rightCount + 3);
        }

        return ans;
    }
}
