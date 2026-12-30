class Solution {
    public String kthDistinct(String[] arr, int k) {
        // store the frequency of each string
        Map<String, Integer> freq = new HashMap<>();

        // first pass: count frequencies
        for (String s : arr) freq.put (s, freq.getOrDefault (s, 0) + 1);

        // second pass: find the kth distinct string
        for (String s : arr) {
            if (freq.get (s) == 1) {
                k--;

                if (k == 0) return s;
            }
        }

        // fewer than k distinct strings
        return "";
    }
}