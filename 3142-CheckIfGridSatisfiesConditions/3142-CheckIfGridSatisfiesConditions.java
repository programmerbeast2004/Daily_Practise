// Last updated: 12/13/2026, 9:02:32 AM
class Solution {
    public boolean satisfiesConditions(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                // 1. Check cell below (if not on the bottom row)
                if (i + 1 < m && grid[i][j] != grid[i + 1][j]) {
                    return false;
                }
                // 2. Check cell to the right (if not on the rightmost column)
                if (j + 1 < n && grid[i][j] == grid[i][j + 1]) {
                    return false;
                }
            }
        }

        return true;
    }
}
