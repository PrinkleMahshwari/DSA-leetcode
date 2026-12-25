class Solution {
    public int flipLights(int n, int presses) {

        // Only the first 3 bulbs are needed
        n = Math.min(n, 3);

        // Store different final configurations
        Set<Integer> states = new HashSet<>();

        // Try all 16 button combinations
        for (int mask = 0; mask < 16; mask++) {

            // Count buttons pressed an odd number of times
            int count = Integer.bitCount(mask);

            // Check whether exactly 'presses' operations are possible
            if (count > presses ||
                (presses - count) % 2 != 0) {
                continue;
            }

            int state = 0;

            // Simulate the first n bulbs
            for (int i = 0; i < n; i++) {

                // All bulbs are initially ON
                boolean on = true;

                // Button 1: Toggle every bulb
                if ((mask & 1) != 0) {
                    on = !on;
                }

                // Button 2: Toggle even-positioned bulbs
                if ((mask & 2) != 0 && (i + 1) % 2 == 0) {
                    on = !on;
                }

                // Button 3: Toggle odd-positioned bulbs
                if ((mask & 4) != 0 && (i + 1) % 2 == 1) {
                    on = !on;
                }

                // Button 4: Toggle positions 1, 4, 7, ...
                if ((mask & 8) != 0 && (i + 1) % 3 == 1) {
                    on = !on;
                }

                // Store bulb status in the bitmask
                if (on) {
                    state |= (1 << i);
                }
            }

            // Add only unique configurations
            states.add(state);
        }

        return states.size();
    }
}
