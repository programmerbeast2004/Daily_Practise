// Last updated: 12/13/2026, 8:50:58 AM
class Solution {
    public long minCost(int[] nums) {
        int n=nums.length;
        if(n==1) return 0;

        boolean allEqual=true;
        for(int i=1;i<n;i++){
            if(nums[i]!=nums[0]){
                allEqual=false;
                break;
            }
        }

        if(allEqual) return 0;

        long minTotalCost=Long.MAX_VALUE;

        int i=0;
        while(i<n){
            
            int j=i;
            while(j+1<n && nums[j+1]==nums[i]){
                j++;
            }
            int L=i,R=j;
            long val=nums[i];

            if(R>=1 && L<=n-2){
                long leftCost=(L==0)? 0:L*val;
                long rightCost=(R==n-1)?0:(long)(n-1-R)*val;
                minTotalCost=Math.min(minTotalCost,leftCost+rightCost);
            }

            i=j+1;

            
        }
        return minTotalCost;
    }
}