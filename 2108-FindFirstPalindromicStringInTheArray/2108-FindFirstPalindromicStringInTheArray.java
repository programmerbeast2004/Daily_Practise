// Last updated: 12/13/2026, 9:11:25 AM
class Solution {
    public String firstPalindrome(String[] words) {
        for(String word:words){
            if(Pallin(word)){
                return word;
            }
        }
        return "";
    }
    private boolean Pallin(String word){
        int l=0;
        int r=word.length()-1;

        while(l<r){
            if(word.charAt(l)!=word.charAt(r)){
                return false;
            }
            l++;
            r--;
        }
        return true;
    }
}