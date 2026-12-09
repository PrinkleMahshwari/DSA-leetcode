class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = s.length (), m = sub.length ();
        // store all allowed replacements
        boolean[][] allowed = new boolean[128][128];
        for (char[] mapping : mappings) allowed[mapping[0]][mapping[1]] = true;

        // check every window of length sub.length()
        for (int start = 0; start <= n - m; start++) {
            boolean matched = true;
            for (int j = 0; j < m; j++) {
                char subChar = sub.charAt (j), targetChar = s.charAt (start + j);

                // exact mtch orvalid replacement
                if (subChar != targetChar && !allowed[subChar][targetChar]) {
                    matched = false;
                    break;
                }
            }

            if (matched) return true;
        }

        return false;
    }
}