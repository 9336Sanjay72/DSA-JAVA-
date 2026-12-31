class Solution {
    public int findCenter(int[][] edges) {
        int n=edges.length;
        int []freq=new int[n+1+1];
        for(int i=0;i<n;i++){
            freq[edges[i][0]]++;
            freq[edges[i][1]]++;
        }
        for(int i=0;i<freq.length;i++){
            if(freq[i]==n)return i;
        }
        return -1;
    }
}