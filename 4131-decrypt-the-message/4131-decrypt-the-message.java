class Solution {
    public String decryptMessage(String s) {
        String[] list=s.split(" ");
        int count=0;
        StringBuilder sb=new StringBuilder();
        for(String str:list){
            int idx=str.indexOf('#');
            int n=str.length();
            int number=Integer.parseInt(str.substring(idx+1,n));
            for(int i=0;i<idx;i++){
                int ascii=(int)str.charAt(i);
                sb.append((char)('a'+(ascii-'a'-number%26+26)%26));
               
            }
             count++;
            if(count<list.length){
                sb.append(" ");
            }
        }
        return sb.toString();
    }
}