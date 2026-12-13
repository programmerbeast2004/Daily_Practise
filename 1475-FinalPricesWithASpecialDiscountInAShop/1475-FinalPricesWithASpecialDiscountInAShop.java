// Last updated: 12/13/2026, 9:16:53 AM
class Solution {
    public int[] finalPrices(int[] prices) {
        int n=prices.length;
        int[] ans=new int[n];

        for(int i=0;i<n;i++){
            ans[i]=prices[i];
            for(int j=i+1;j<n;j++){
                if(prices[j]<=prices[i]){
                    ans[i]=prices[i]-prices[j];
                    break;
                }
            }
        }
        return ans;
    }
}