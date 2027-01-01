class Solution {
    public Boolean [][]dp;
    public boolean solve(String s,int i,String p,int j){
        if(i>=s.length() && j>=p.length())return true;
        if(j>=p.length())return false;
        if(i==s.length()){
            while(j<p.length()){
                if(p.charAt(j)!='*')return false;
                j++;
            }
            return true;
        }
        if(dp[i][j]!=null)return dp[i][j];
        // when char match
        if(s.charAt(i)==p.charAt(j)|| p.charAt(j)=='?')return dp[i][j]= solve(s,i+1,p,j+1);
        // when we found '?'
        // if(p.charAt(j)=='?')return dp[i][j]=solve(s,i+1,p,j+1);
        // now when we found *
        if(p.charAt(j)=='*') return dp[i][j]=(solve(s,i+1,p,j) || solve(s,i,p,j+1));
        return false;

    }
    public boolean isMatch(String s, String p) {
        int n=s.length();
        int m=p.length();
        dp=new Boolean[n+1][m+1];    
        return solve(s,0,p,0);
    }
}