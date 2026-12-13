// Last updated: 12/13/2026, 8:58:01 AM
class Solution {
    public int minLengthAfterRemovals(String s) {
        int c1=0,c2=0;
        for(char c:s.toCharArray()){
            if(c=='a') c1++;
            else c2++;
        }
        return Math.abs(c1-c2);
    }
}