// Last updated: 12/13/2026, 8:54:13 AM
class Solution {
    public int minimumPrefixLength(int[] nums) {
        int n=nums.length;
        int i=n-1;
        while(i>0 && nums[i]> nums[i-1]){
            i--;
        }
        return i;
    }
}