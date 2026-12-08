class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long totalSum = 0;

        // calculate total sum
        for (int num : nums) totalSum += num;

        long leftSum = 0, minDifference = Long.MAX_VALUE;
        int answer = 0;

        // traverse from left to right
        for (int i = 0; i < n; i++) {
            leftSum += nums[i];
            long rightSum = totalSum - leftSum;
            long leftAvg = leftSum / (i + 1);
            long rightAvg = 0;

            if (i != n -1) rightAvg = rightSum / (n - i - 1);

            long difference = Math.abs (leftAvg - rightAvg);
            if (difference < minDifference) {
                minDifference = difference;
                answer = i;
            }
        }

        return answer;
    }
}