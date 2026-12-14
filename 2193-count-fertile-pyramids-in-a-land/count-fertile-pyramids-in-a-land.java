class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        int[][] dp = new int[m][n];
        int ans = 0;

        // 1st loop: count pyramids (apex on top, widening downwards), going from the bottom row up
        for(int r = m - 2; r >= 0; r--) {
            for(int c = 1; c < n - 1; c++) {
                if(grid[r][c] == 1 && grid[r + 1][c - 1] == 1 && grid[r + 1][c] == 1 && grid[r + 1][c + 1] == 1) {
                    dp[r][c] = 1 + Math.min(dp[r + 1][c - 1], dp[r + 1][c + 1]);
                    ans += dp[r][c];
                }
            }
        }

        // reset row 0, it still holds values from the first loop
        Arrays.fill(dp[0],0);

        // 2nd loop: count inverse pyramids (apex at the bottom, widening upwards), going from the top row down
        for(int r = 1; r < m; r++) {
            for(int c = 1; c < n - 1; c++) {
                if(grid[r][c] == 1 && grid[r - 1][c - 1] == 1 && grid[r - 1][c] == 1 && grid[r - 1][c + 1] == 1) {
                    dp[r][c] = 1 + Math.min(dp[r - 1][c - 1], dp[r - 1][c + 1]);
                    ans += dp[r][c];
                } else dp[r][c] = 0;
            }
        }

        return ans;
    }
}