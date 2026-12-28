class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;

        // difference array for existing coverage
        int[] diff = new int[n + 1];
        for (int  i = 0; i < n; i++) {
            if (lights[i] == 0) continue;
            int left = Math.max (0, i - lights[i]);
            int right = Math.min (n - 1, i + lights[i]);
            diff[left]++;
            diff[right + 1]--;
        }

        int active = 0, extraRight = -1, ans = 0;
        // traverse the road from left to right
        for (int i = 0; i < n; i++) {
            // update the existing bulb coverage
            active += diff[i];

            // if current position is not illuminated
            if (active == 0 && i > extraRight) {
                // install an additional bulb
                ans++;

                // place it at the next position if possible
                int position = Math.min (i + 1, n - 1);

                // update its rightmost coverage
                extraRight = Math.min (n - 1, position + 1);
            }
        }

        return ans;
    }
}