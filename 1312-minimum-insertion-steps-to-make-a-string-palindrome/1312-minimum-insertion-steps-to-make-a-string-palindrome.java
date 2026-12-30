class Solution {
    public int[][]dp;
    public int solve(String s,int i,String p,int j){
        if(i>=s.length()|| j>=p.length())return 0;
        if(dp[i][j]!=-1)return dp[i][j];
        if(s.charAt(i)==p.charAt(j))return dp[i][j]=1+solve(s,i+1,p,j+1);
        return dp[i][j]=Math.max(solve(s,i+1,p,j),solve(s,i,p,j+1));
    }
    public int minInsertions(String s) {
        StringBuilder sb=new StringBuilder();
        int n=s.length();
        for(int i=n-1;i>=0;i--){
            sb.append(s.charAt(i));
        }
        dp=new int[s.length()+1][s.length()+1];
        for(int []num: dp)Arrays.fill(num,-1);
        String p=sb.toString();
        int lps=solve(s,0,p,0);
        return s.length()-lps;
    }
}