class Solution {
    int[] ex;
    Integer[][][] dp;
    public int maximumSaleItems(int[][] items, int budget) {
        int ans = 0;
        int n = items.length;
        ex = new int[n];
        dp = new Integer[n][budget + 1][2];
        for(int i = 0; i < n; i++){
            int f = items[i][0];
            int p = items[i][1];
                for(int j = 0; j < n; j++){
                    if(j == i) continue;
                    int f2 = items[j][0];
                    if(f2 % f == 0) ex[i]++;
                }
        }
        return helper(items, 0, budget, 0);
    }
    private int helper(int[][] items, int i, int b, int bt){
        if(i >= items.length) return 0;
        if(dp[i][b][bt] != null) return dp[i][b][bt];
        int ans = helper(items, i + 1, b, 0);
        int p = items[i][1];
        if(p <= b){
            if(bt == 0) ans = Math.max(ans, 1 + ex[i] + helper(items, i, b - p, 1));
            else ans = Math.max(ans,1 + helper(items, i, b - p, 1));
        }
        return dp[i][b][bt] = ans;
    }
}