class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long[]prefix=new long[n];
        prefix[0]=nums[0];
        for(int i=1;i<n;i++){
            prefix[i]=prefix[i-1]+nums[i];
        }
        long []suffix=new long[n];
        suffix[n-1]=nums[n-1];
        for(int i=n-2;i>=0;i--){
            suffix[i]=suffix[i+1]+nums[i];
        }
        int minIdx=0;
        long minDiff=Integer.MAX_VALUE;
        for(int i=0;i<n;i++){
            long first=(prefix[i])/(i+1);
            long second=0;
            if (n-i-1 > 0) {
                second = suffix[i + 1] / (n-i-1);
            }
            long diff=Math.abs(first-second);
            if(diff<minDiff){
                minDiff=diff;
                minIdx=i;
            }
        }
        return minIdx;
    }
}