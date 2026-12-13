// Last updated: 12/13/2026, 8:51:49 AM
class Solution {
    public boolean isAdjacentDiffAtMostTwo(String s) {
        for(int i=0;i<s.length()-1;i++){
            int a=s.charAt(i)-'0';
            int b=s.charAt(i+1)-'0';
            if(Math.abs(a-b)>2){
                return false;
            }
        }
        return true;
    }
}