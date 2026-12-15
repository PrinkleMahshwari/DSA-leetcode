class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length, n = land[0].length;
        List<int[]> ans = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                // check if this is the top-left corner
                if (land[i][j] == 1 && (i == 0 || land[i - 1][j] == 0) && (j == 0 || land[i][j - 1] == 0)) {
                    int r1 = i, c1 = j;

                    // find bottom row
                    int r2 = i;
                    while (r2 + 1 < m && land[r2 + 1][j] == 1) r2++;

                    // find the right most column
                    int c2 = j;
                    while (c2 + 1 < n && land[i][c2 + 1] == 1) c2++;
                    ans.add (new int[]{r1, c1, r2, c2});
                }
            }
        }

        return ans.toArray (new int[ans.size()][]);
    }
}