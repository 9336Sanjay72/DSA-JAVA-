class Solution {
    public int minDistance(String s, String p) {
        int n=s.length();
        int m=p.length();
        int[][]dp=new int[n+1][m+1];
        // StringBuilder sb=new StringBuilder();
        // for(int i=n-1;i>=0;i--){
        //     sb.append(s.charAt(i));
        // }
        // String p=sb.toString();
        for(int i=1;i<=n;i++){
            for(int j=1;j<=m;j++){
                if(s.charAt(i-1)==p.charAt(j-1)) dp[i][j]=1+dp[i-1][j-1];
                else dp[i][j]=Math.max(dp[i-1][j],dp[i][j-1]);
            }
        }
        return n-dp[n][m]+m-dp[n][m];
    }
}