// Last updated: 12/13/2026, 8:51:04 AM
class Solution {
    public int minRotations(String s) {
        int curr=0;
        int ans=0;
        for(int i=0;i<s.length();i++){
            int dt=s.charAt(i)-'0';
            int diff=Math.abs(dt-curr);
            ans+=Math.min(diff,10-diff);
            curr=dt;
        }
        return ans;
    }
}