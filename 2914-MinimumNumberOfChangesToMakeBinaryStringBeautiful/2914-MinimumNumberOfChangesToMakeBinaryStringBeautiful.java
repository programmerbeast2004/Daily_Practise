// Last updated: 12/13/2026, 9:04:23 AM
class Solution {
    public int minChanges(String s) {
        int c=0;
        for(int i=0;i<s.length();i+=2){
            if(s.charAt(i)!=s.charAt(i+1)){
                c++;
            }
        }
        return c;
    }
}