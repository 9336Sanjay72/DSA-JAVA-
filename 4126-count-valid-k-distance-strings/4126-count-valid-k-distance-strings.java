class Solution {
    public int countValidStrings(int n, int k) {
        long sum=1;
        int x=n-k;
        while(k!=0){
            sum=(sum*26)%1000000007;
            k--;
        }
        
        int num=25;
        while(x!=0){
            sum=(sum*num)%1000000007;           
            x--;
        }
        return (int)sum%1000000007;
    }
}