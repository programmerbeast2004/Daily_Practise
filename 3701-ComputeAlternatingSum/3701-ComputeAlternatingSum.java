// Last updated: 12/13/2026, 8:58:29 AM
class Solution {
    public int alternatingSum(int[] nums) {
        int s=0;
        boolean even=true;

        for(int i=0;i<nums.length;i++){
            if(even){
                s+=nums[i];
            }
            else{
                s-=nums[i];
            }
            even=!even;
        }
        return s;
    }
}