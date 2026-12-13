// Last updated: 12/13/2026, 9:04:18 AM
class Solution {
    public int maximumStrongPairXor(int[] nums) {
        int max=0;
        int l=nums.length;

        for(int i=0;i<l;i++){
            for(int j=i;j<l;j++){
                if(Math.abs(nums[i]-nums[j])<=Math.min(nums[i],nums[j])){
                    max=Math.max(max,nums[i]^nums[j]);
                }
            }
        }
        return max;
    }
}