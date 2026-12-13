// Last updated: 12/13/2026, 9:02:59 AM
class Solution {
    public int scoreOfString(String s) {
        int sum=0;
        for(int i=1;i<s.length();i++){
            sum+=Math.abs(s.charAt(i)-s.charAt(i-1));
        } 
        return sum;       
    }
}