// Last updated: 12/13/2026, 9:03:39 AM
class Solution {
    public int minimumCost(int[] nums) {
        Arrays.sort(nums,1,nums.length);
        return nums[0]+nums[1]+nums[2];
    }
}