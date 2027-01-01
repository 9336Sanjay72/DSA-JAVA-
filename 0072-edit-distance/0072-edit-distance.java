class Solution {
    public int[][]dp;
    public int solve(String s,int i,String p,int j){
        if(i == s.length()) return p.length() - j;

        if(j == p.length()) return s.length() - i;
        if(dp[i][j]!=-1)return dp[i][j];
        if(s.charAt(i)==p.charAt(j))return solve(s,i+1,p,j+1);
        return dp[i][j]=Math.min(
            // insert 
            1+solve(s,i,p,j+1),Math.min(
                // delete
                1+solve(s,i+1,p,j),
                // replace
                1+solve(s,i+1,p,j+1)
            )
        );
    }
    public int minDistance(String word1, String word2) {
        dp=new int[word1.length()][word2.length()];
        for(int[]num : dp)Arrays.fill(num,-1);
        return solve(word1,0,word2,0);
    }
}