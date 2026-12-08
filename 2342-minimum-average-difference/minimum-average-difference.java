class Solution {
    public int minimumAverageDifference(int[] nums) {
        int min = Integer.MAX_VALUE;
        int ans = -1;
        int n = nums.length;
        long[] pref = new long[n + 1];
        for(int i = 1; i <= n; i++) pref[i] = pref[i - 1] + nums[i - 1];

        for(int i = 0; i < n; i++){
            int val = (int)Math.abs((pref[i + 1] / (i + 1)) - (i == n - 1 ? 0 : (pref[n] - pref[i + 1]) / (n - i - 1)));
            if(val < min){
                min = val;
                ans = i;
            }
        }
        return ans;
    }
}