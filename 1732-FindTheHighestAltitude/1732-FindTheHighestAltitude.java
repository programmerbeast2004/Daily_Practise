// Last updated: 12/13/2026, 9:14:57 AM
class Solution {
    public int largestAltitude(int[] gain) {
        int s=0;
        int max=0;
        for(int i:gain){
            s+=i;
            max=Math.max(s,max);
        }
        return max;
    }
}