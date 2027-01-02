class Solution {
    public int secondHighest(String s) {
        int max=-1;
        int secondMax=-1;
        for(int i=0;i<s.length();i++){
            int ch=s.charAt(i)-'0';
            if(ch>=0  && ch<=9){
                if(ch>max){
                    secondMax=max;
                    max=ch;
                }
                else if(ch<max && ch>secondMax){
                    secondMax=ch;
                }
            }
        }
        return secondMax;
    }
}