class Solution {
    public boolean satisfiesConditions(int[][] grid) {
        for (int i = 1; i < grid[0].length; i++)
            if (grid[0][i] == grid[0][i - 1]) return false;
        for (var i = 1; i < grid.length; i++)
            if (!Arrays.equals(grid[0], grid[1]))
                return false;
        return true;
    }
}