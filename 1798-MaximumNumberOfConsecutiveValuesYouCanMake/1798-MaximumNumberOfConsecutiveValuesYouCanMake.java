// Last updated: 12/13/2026, 9:13:56 AM
class Solution {
    public int getMaximumConsecutive(int[] coins) {
        int n=coins.length;
        Arrays.sort(coins);
        int ans=1;
        for(int i=0;i<n;i++){
            if(coins[i]>ans) break;
            ans+=coins[i];
        }
        return ans;
    }
}