
import java.util.*;

class Solution {

    private Set<String> visited;

    public boolean possiblyEquals(String s1, String s2) {
        visited = new HashSet<>();

        return dfs(s1, s2, 0, 0, 0);
    }

    private boolean dfs(String s1, String s2,
                        int i, int j, int diff) {

        // Both strings are completely processed
        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        // Create a unique key for the current state
        String key = i + "," + j + "," + diff;

        // Avoid revisiting the same state
        if (!visited.add(key)) {
            return false;
        }

        // Parse numbers from s1
        int num = 0;

        for (int k = i; k < s1.length()
                && Character.isDigit(s1.charAt(k))
                && k < i + 3; k++) {

            num = num * 10 + (s1.charAt(k) - '0');

            if (dfs(s1, s2, k + 1, j, diff + num)) {
                return true;
            }
        }

        // Parse numbers from s2
        num = 0;

        for (int k = j; k < s2.length()
                && Character.isDigit(s2.charAt(k))
                && k < j + 3; k++) {

            num = num * 10 + (s2.charAt(k) - '0');

            if (dfs(s1, s2, i, k + 1, diff - num)) {
                return true;
            }
        }

        // s1 has extra unmatched characters.
        // Consume a letter from s2.
        if (diff > 0 && j < s2.length()
                && Character.isLetter(s2.charAt(j))) {

            if (dfs(s1, s2, i, j + 1, diff - 1)) {
                return true;
            }
        }

        // s2 has extra unmatched characters.
        // Consume a letter from s1.
        else if (diff < 0 && i < s1.length()
                && Character.isLetter(s1.charAt(i))) {

            if (dfs(s1, s2, i + 1, j, diff + 1)) {
                return true;
            }
        }

        // Both sides are aligned.
        // Their current letters must match.
        else if (diff == 0
                && i < s1.length()
                && j < s2.length()
                && Character.isLetter(s1.charAt(i))
                && Character.isLetter(s2.charAt(j))
                && s1.charAt(i) == s2.charAt(j)) {

            if (dfs(s1, s2, i + 1, j + 1, 0)) {
                return true;
            }
        }

        return false;
    }
}
