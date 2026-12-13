// Last updated: 12/13/2026, 9:02:39 AM
class Solution {
    public int numberOfSpecialChars(String word) {
        int c=0;
        for(char ch='a';ch<='z';ch++){
            int l=word.lastIndexOf(ch);
            int u=word.indexOf(Character.toUpperCase(ch));
            if(l!=-1 && u!=-1 && l<u){
                c++;
            }
        }
        return c;
    }
}