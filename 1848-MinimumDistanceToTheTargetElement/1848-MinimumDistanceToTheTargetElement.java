// Last updated: 12/13/2026, 9:13:28 AM
class Solution {
    public int getMinDistance(int[] nums, int target, int start) {
        int min=Integer.MAX_VALUE;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==target){
                min=Math.min(min, Math.abs(i-start));
            }
        }
        return min;
    }
}