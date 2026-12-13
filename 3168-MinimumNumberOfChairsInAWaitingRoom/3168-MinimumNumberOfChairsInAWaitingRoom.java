// Last updated: 12/13/2026, 9:02:28 AM
class Solution {
    public int minimumChairs(String s) {
        int c=0;
        int min=0;
        for(char ch:s.toCharArray()){
            if(ch=='E'){
                c++;
                min=Math.max(min,c);
            }
            else{
                c--;
            }
        }
        return min;
    }
}