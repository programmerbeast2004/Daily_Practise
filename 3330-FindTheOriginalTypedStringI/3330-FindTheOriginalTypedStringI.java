// Last updated: 12/13/2026, 9:01:26 AM
class Solution {
    public int possibleStringCount(String word) {
        int n=word.length();
        int count=n;
        for(int i=1;i<word.length();i++){
            if(word.charAt(i)!=word.charAt(i-1)) {
                count--;
            }
        }
        return count;
    }
}