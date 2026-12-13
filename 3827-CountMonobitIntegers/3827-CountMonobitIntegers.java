// Last updated: 12/13/2026, 8:54:14 AM
class Solution {
    public int countMonobit(int n) {
        int c=1;
        if(n>=1)c++;
        long v=3;
        while(v<=n){
            c++;
            v=(v<<1) | 1;
        }
        return c;
    }
}