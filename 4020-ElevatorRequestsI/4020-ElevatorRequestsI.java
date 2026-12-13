// Last updated: 12/13/2026, 8:51:14 AM
class Solution {
    public int elevatorRequests(int n, int[] requests) {
        int c=0;
        int t=0;
        for(int r:requests){
            t+=Math.abs(c-r);
            c=r;
        }
        return t;
    }
}