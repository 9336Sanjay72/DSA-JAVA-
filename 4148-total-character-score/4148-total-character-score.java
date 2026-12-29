class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int[] arr = new int[26];
        for(int i=0;i<word.length();i++){
            char ch=word.charAt(i);
            arr[ch-'a']++;
        }
        int score=0;
        for(int i=0;i<chars.length();i++){
            char ch=chars.charAt(i);
            if(arr[ch-'a']!=0){
                score+=Math.min(limits[i],arr[ch-'a']);
            }
        }
        return score;
    }
}