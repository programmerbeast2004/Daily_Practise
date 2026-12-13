// Last updated: 12/13/2026, 9:10:32 AM
class Solution {
    public int prefixCount(String[] words, String pref) {
        int c=0;
        for(String word:words){
            if(word.startsWith(pref)){
                c++;
            }
        }
        return c;
    }
}