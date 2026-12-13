// Last updated: 12/13/2026, 9:08:11 AM
class Solution {
    public int smallestEvenMultiple(int n) {
        if(n%2==0) return n;
        return n*=2;
    }
}