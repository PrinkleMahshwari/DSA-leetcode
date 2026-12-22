class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        // count character frequencies
        for (char ch : s.toCharArray ()) freq[ch - 'a']++;

        // store any non-zeros frequencies only
        int distinct = 0;
        for (int count : freq)
            if (count > 0) distinct++;
        
        // no deletion required
        if (distinct <= k) return 0;

        int[] counts = new int[distinct];
        int idx = 0;

        for (int count : freq)
            if (count > 0) counts[idx++] = count;

        // sort frequencies in ascending order
        Arrays.sort (counts);

        int deletions = 0, remove = distinct - k;

        // remove least frequenct character
        for (int i = 0; i < remove; i++) deletions += counts[i];

        return deletions; 
    }
}