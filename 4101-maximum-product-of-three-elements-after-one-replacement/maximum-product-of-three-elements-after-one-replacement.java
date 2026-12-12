class Solution {
    public long maxProduct(int[] nums) {
        long mn = -(100000);
        long mx = 100000;
        long mxps = 0;
        long smxps = 0;
        long mnng = 0;
        long smnng = 0;

        for(int x : nums){
            if(x > mxps){
                smxps = mxps;
                mxps = x;
            }else if(x > smxps){
                smxps = x;
            }
            if(x < mnng){
                smnng = mnng;
                mnng = x;
            }else if(x < smnng){
                smnng = x;
            }
        }

        long op1 = mxps * mnng * mn;
        long op2 = mxps * smxps * mx;
        long op3 = mnng * smnng * mx;

        return Math.max(op1, Math.max(op2, op3));
    }
}