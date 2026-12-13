// Last updated: 12/13/2026, 9:11:43 AM
class Solution {
    public int maxDistance(int[] color) {
        int n=color.length;
        int l=0;
        int r=n-1;
        while(color[r]==color[0]){
            r--;
        }
        while(color[l]==color[n-1]){
            l++;
        }
        return Math.max(r,n-l-1);
    }
}