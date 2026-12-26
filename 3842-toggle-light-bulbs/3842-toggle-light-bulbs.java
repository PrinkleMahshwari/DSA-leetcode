class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        // Track the state of each bulb
        boolean[] on = new boolean[101];

        // toggle each bulb
        for (int bulb : bulbs) on[bulb] = !on[bulb];

        // store all bulbs that are ON
        List<Integer> ans = new ArrayList<>();
        for (int i = 1; i <= 100; i++)
            if (on[i]) ans.add (i);
        
        return ans;
    }
}