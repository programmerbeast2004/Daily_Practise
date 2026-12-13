// Last updated: 12/13/2026, 9:11:29 AM
class Solution {
    public int mostWordsFound(String[] sentences) {
        int maxw=0;
        for(String word:sentences){
            int s=0;
            for(int i=0;i<word.length();i++){
                if(word.charAt(i)==' '){
                    s++;
                }
            }
            maxw=Math.max(maxw,s+1);
        }
        return maxw;
    }
}