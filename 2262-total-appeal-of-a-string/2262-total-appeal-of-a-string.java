class Solution {
    public long appealSum(String s) {
        int n = s.length ();

        // store the last occurrence of each character
        int[] last = new int[26];
        Arrays.fill (last, -1);

        long ans = 0;

        // traverse the string
        for (int i = 0; i < n; i++) {
            int index = s.charAt (i) - 'a';

            // previous occurrence of current character
            int prev = last[index];

            // caclulate the contribution of current character
            long contribution = (long) (i - prev) * (n - i);
            ans += contribution;

            // update last occurrence
            last[index] = i;
        }

        return ans;
    }
}