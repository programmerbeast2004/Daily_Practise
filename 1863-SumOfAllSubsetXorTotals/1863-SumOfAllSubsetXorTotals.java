// Last updated: 12/13/2026, 9:13:15 AM
class Solution {
    public int subsetXORSum(int[] nums) {
        return dfs(nums, 0, 0);
    }

    private int dfs(int[] nums, int index, int currXor) {
        if (index == nums.length) {
            return currXor;
        }
        
        // Include nums[index]
        int include = dfs(nums, index + 1, currXor ^ nums[index]);

        // Exclude nums[index]
        int exclude = dfs(nums, index + 1, currXor);

        return include + exclude;
    }
}