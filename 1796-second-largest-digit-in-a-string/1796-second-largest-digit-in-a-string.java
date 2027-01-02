class Solution {
    public int secondHighest(String s) {
        int max=Integer.MIN_VALUE;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch>='0' && ch<='9'){
                max=Math.max(ch-'0',max);
            }
        }
        int secondMax=-1;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(max!=secondMax && ch-'0'!=max && ch>='0' && ch<='9'){
                secondMax=Math.max(secondMax,ch-'0');
            }
        }
        return secondMax;
    }
}