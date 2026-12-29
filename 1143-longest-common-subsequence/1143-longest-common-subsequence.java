class Solution {
    public int[][]dp;
    public int solve(String p,int i,String q,int j){
        if(i>=p.length() || j>=q.length()){
            return 0;
        }
        if(dp[i][j]!=-1)return dp[i][j];
        if(p.charAt(i)==q.charAt(j))return dp[i][j]= 1+solve(p,i+1,q,j+1);
        return dp[i][j]=Math.max(solve(p,i+1,q,j),solve(p,i,q,j+1));
    }
    public int longestCommonSubsequence(String text1, String text2) {
        dp=new int[text1.length()+1][text2.length()+1];
        for(int []num :dp)Arrays.fill(num,-1);
        return solve(text1,0,text2,0);
    }
}