// Last updated: 12/13/2026, 9:09:00 AM
class Solution {
    public int fillCups(int[] a) {
        int s=a[0]+a[1]+a[2];
        int m=Math.max(a[0],Math.max(a[1],a[2]));
        return Math.max(m,(s+1)/2);
    }
}