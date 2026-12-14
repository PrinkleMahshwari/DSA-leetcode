class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length, n = grid[0].length, ans = 0;
        int[] prev = new int[n], curr = new int[n];

        // count normal pyramids: bottom to top
        for (int i = m - 1; i >= 0; i--) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 0) curr[j] = 0;
                else if (j == 0 || j == n - 1) curr[j] = 1;
                else curr[j] = 1 + Math.min (prev[j - 1], Math.min (prev[j], prev[j + 1]));
                if (grid[i][j] == 1) ans += curr[j] - 1;
            }

            int[] temp = prev;
            prev = curr;
            curr = temp;
        }

        // reset DP arrays
        prev = new int[n];
        curr = new int[n];
        
        // count inverse pyramids: top to bottom
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 0) curr[j] = 0;
                else if (j == 0 || j == n - 1) curr[j] = 1;
                else curr[j] = 1 + Math.min (prev[j - 1], Math.min (prev[j], prev[j + 1]));
                if (grid[i][j] == 1) ans += curr[j] - 1;
            }

            int[] temp = prev;
            prev = curr;
            curr = temp;
        }

        return ans;
    }
}