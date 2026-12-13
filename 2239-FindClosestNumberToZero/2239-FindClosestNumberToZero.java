// Last updated: 12/13/2026, 9:09:43 AM
class Solution {
    public int findClosestNumber(int[] nums) {
        int ans=nums[0];
        for(int x:nums){
            if(Math.abs(x)<Math.abs(ans) || Math.abs(x)==Math.abs(ans) && x>ans){
                ans=x;
            }
        }
        return ans;
    }
}