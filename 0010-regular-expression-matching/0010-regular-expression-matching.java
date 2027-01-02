class Solution {
    public Boolean[][]dp;
    public boolean solve(String s,String p){
        if(p.length()==0){
           if(s.length()==0) return true;
           return false;
           }
        // if(dp[i][j]!=null)return dp[i][j];
        boolean firstChar=(s.length()> 0 && ((s.charAt(0)==p.charAt(0))|| p.charAt(0)=='.'));
        if(p.length()>1 && p.charAt(1)=='*'){
            boolean not_take=solve(s,p.substring(2));
            boolean take=firstChar && solve(s.substring(1),p);
            return take || not_take;
        }
        else{
            return firstChar && solve(s.substring(1),p.substring(1));
        }
    }
    public boolean isMatch(String s, String p) {
        int n=s.length();
        int m=p.length();
        dp=new Boolean[n+1][m+1];
        return solve(s,p);
    }
}