// Last updated: 12/13/2026, 8:53:55 AM
class Solution {
    public int dominantIndices(int[] nums) {
        int n=nums.length;
        int c=0;
        for(int i=0;i<n-1;i++){
            double sum=0;
            for(int j=i+1;j<n;j++){
                sum+=nums[j];
            }
            double avg=sum/(n-i-1);
            if(nums[i]>avg){
                c++;
            }
        }
        return c;
    }
}