using System;
using System.Collections.Generic;
using System.Numerics;

public class Solution {
    public int FlipLights(int n, int presses) {
        n = Math.Min(n, 3);
        HashSet<int> states = new HashSet<int>();

        for (int mask = 0; mask < 16; mask++) {
            int count = BitOperations.PopCount((uint)mask);
            if (count > presses || (presses - count) % 2 != 0) continue;

            int state = 0;
            for (int i = 0; i < n; i++) {
                bool on = true;
                if ((mask & 1) != 0) on = !on;
                if ((mask & 2) != 0 && (i + 1) % 2 == 0) on = !on;
                if ((mask & 4) != 0 && (i + 1) % 2 == 1) on = !on;
                if ((mask & 8) != 0 && (i + 1) % 3 == 1) on = !on;
                if (on) state |= (1 << i);
            }

            states.Add(state);
        }

        return states.Count;
    }
}
