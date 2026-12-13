// Last updated: 12/13/2026, 8:57:34 AM
class Solution {
    public int minMoves(int[] nums) {
        int max=Integer.MIN_VALUE;
        int c=0;
        for(int i=0;i<nums.length;i++){
            max=Math.max(nums[i],max);
        }
        for(int n:nums){
            c+=max-n;
        }
        return c;
    }
}