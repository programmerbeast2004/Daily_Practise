// Last updated: 12/13/2026, 9:01:20 AM
class Solution {
    public boolean canAliceWin(int n) {
        int t=10;
        boolean a=true;
        while(n>=t){
            n-=t;
            t-=1;
            a=!a;
        }
        return !a;
    }
}