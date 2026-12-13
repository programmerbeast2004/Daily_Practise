// Last updated: 12/13/2026, 8:53:29 AM
class Solution {
    public long countCommas(long n) {
        if(n<=999) return 0;

        long totalCommas=0;
        long st=1000;
        while(st<=n){
            totalCommas+=n-st+1;
            st*=1000;
        }
        return totalCommas;
    }
}