class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        if(s.contains(sub))return true;
        boolean[][]map=new boolean[128][128];
        for(char[] ch:mappings){
            map[ch[0]][ch[1]]=true;
        }
        int n=s.length();
        int m=sub.length();
        for(int i=0;i<=n-m;i++){
            int j=0;
            while(j!=m){
                char old=sub.charAt(j);
                char target=s.charAt(i+j);
                if(old!=target && !map[old][target])break;
                j++;
            }
            if(j==m)return true;
        }
        return false;
    }
}