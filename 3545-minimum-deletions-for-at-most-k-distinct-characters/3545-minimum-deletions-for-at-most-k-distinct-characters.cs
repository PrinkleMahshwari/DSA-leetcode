using System;

public class Solution {
    public int MinDeletion(string s, int k) {
        int[] freq = new int[26];
        foreach (char ch in s) freq[ch - 'a']++;

        int distinct = 0;
        foreach (int count in freq) if (count > 0) distinct++;
        if (distinct <= k) return 0;

        int[] counts = new int[distinct];
        int idx = 0;
        foreach (int count in freq) if (count > 0) counts[idx++] = count;

        Array.Sort(counts);

        int deletions = 0, remove = distinct - k;
        for (int i = 0; i < remove; i++) deletions += counts[i];

        return deletions;
    }
}
