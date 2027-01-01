class Solution {
    public int lcs(String a,String b){
        int n=a.length();
        int m=b.length();
        int[][]dp=new int[n+1][m+1];
        for(int i=1;i<=n;i++){
            for(int j=1;j<=m;j++){
                if(a.charAt(i-1)==b.charAt(j-1))dp[i][j]=1+dp[i-1][j-1];
                else {
                    dp[i][j]=Math.max(dp[i-1][j],dp[i][j-1]);
                }
            }
        }
        return dp[n][m];
    }
    public boolean predecessor(String a,String b){
        if(b.length() != a.length()+1) return false;
        int lcs=lcs(a,b);
        return b.length()-lcs == 1;
    }
    public int solve(String[] words,int idx,int []dp){
        if(dp[idx]!=-1)return dp[idx];
        int ans=1;
        for(int i=idx+1;i<words.length;i++){
            if(predecessor(words[idx],words[i])){
                ans=Math.max(ans,1+solve(words,i,dp));
            }
        }
        return dp[idx]=ans;
    }
    public int longestStrChain(String[] words) {
        Arrays.sort(words,(a,b)->a.length()-b.length());
         int n = words.length;
         int[] dp = new int[n];
         Arrays.fill(dp, -1);
         int ans=1;
         for(int i=0;i<words.length;i++){
           ans=Math.max(ans, solve(words,i,dp));
         }

         return ans;

    }
}