// Last updated: 12/13/2026, 9:00:54 AM
class Solution {
    public int smallestNumber(int n) {
        int x=n;
        while((x&(x+1))!=0){
            x++;
        }
        return x;
    }
}