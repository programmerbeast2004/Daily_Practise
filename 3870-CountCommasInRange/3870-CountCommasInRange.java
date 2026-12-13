// Last updated: 12/13/2026, 8:53:38 AM
class Solution {
    public int countCommas(int n) {
        return n<1000 ? 0 : n-999;
    }
}