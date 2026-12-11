class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length (), m = t.length ();
        int[] left = new int[n];
        int[] right = new int[n];

        // fill with impossible-position markers
        // m means prefix cannot be matched
        // -1 means suffix cannot be matched
        java.util.Arrays.fill (left, m);
        java.util.Arrays.fill (right, -1);
        
        // find the earliest matching position from left
        int j = 0;
        for (int i = 0; i < n; i++) {
            while (j < m && s.charAt (i) != t.charAt (j)) j++;
            if (j == m) break;
            left[i] = j++;
        }

        // find latest matching position from right
        j = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && s.charAt (i) != t.charAt (j)) j--;
            if (j < 0) break;
            right[i] = j--;
        }

        // try replacing each character
        for (int i = 0; i < n; i++) {
            // last matched position of the prefix
            int before = (i == 0) ? -1 : left[i - 1];

            // first matched position of the suffix
            int after = (i == n - 1) ? m : right[i + 1];

            // check whether prefix and suffix exist
            boolean prefixOk = (i == 0 || before < m);
            boolean suffixOk = (i == n - 1 || after >= 0);

            // atleast one position must remain for replacement
            if (prefixOk && suffixOk && after > before + 1) return true;
        }

        return false;
    }
}