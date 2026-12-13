// Last updated: 12/13/2026, 8:50:29 AM
class Solution {
    public int countDominantElements(int[] nums) {
        int n=nums.length;
        int c=0;
        if(n==1){
            return 1;
        }
        
        if(nums[0]>=nums[1]){
            c++;
        }
        
        for(int i=1;i<n-1;i++){
            if(2L*nums[i]>=(long)nums[i-1]+nums[i+1]){
                c++;
            }
        }

        if(nums[n-1]>=nums[n-2]){
            c++;
        }

        return c;
        
        
    }
}