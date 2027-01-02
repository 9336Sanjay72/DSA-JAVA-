class Solution {
    public Boolean[][]dp;
    public boolean solve(String s,int i,String p,int j){
        if(j>=p.length()){
           if(i>=s.length()) return true;
           return false;
           }
        if(dp[i][j]!=null)return dp[i][j];
        boolean firstChar=(i<s.length() && ((s.charAt(i)==p.charAt(j))|| p.charAt(j)=='.'));
        if(j+1<p.length() && p.charAt(j+1)=='*'){
            boolean not_take=solve(s,i,p,j+2);
            boolean take=firstChar && solve(s,i+1,p,j);
            return dp[i][j]=take || not_take;
        }
        else{
            return dp[i][j]=firstChar && solve(s,i+1,p,j+1);
        }
    }
    public boolean isMatch(String s, String p) {
        int n=s.length();
        int m=p.length();
        dp=new Boolean[n+1][m+1];
        return solve(s,0,p,0);
    }
}