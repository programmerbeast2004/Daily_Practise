// Last updated: 12/13/2026, 9:12:03 AM
class Solution {
    public boolean checkAlmostEquivalent(String w1, String w2) {
        int freq[]=new int[26];
        for(char c:w1.toCharArray()){
            freq[c-'a']++;
        }
        for(char c:w2.toCharArray()){
            freq[c-'a']--;
        }
        for(int x:freq){
            if(Math.abs(x)>3){
                return false;
            }
        }
        return true;
    }
}