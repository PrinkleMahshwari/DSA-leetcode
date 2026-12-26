using System.Collections.Generic;

public class Solution {
    public IList<int> ToggleLightBulbs(IList<int> bulbs) {
        bool[] on = new bool[101];
        foreach (int bulb in bulbs) on[bulb] = !on[bulb];

        IList<int> ans = new List<int>();
        for (int i = 1; i <= 100; i++) if (on[i]) ans.Add(i);

        return ans;
    }
}
